package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class skd extends FrameLayout {
    public static final int f = 0;
    public final z6c a;
    public final sr9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public skd(Context context, z6c z6cVar) {
        super(context);
        sr9 sr9Var = new sr9(this);
        this.b = sr9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = z6cVar;
        int u0 = d7c.u0(d7c.Rl, z6cVar);
        sr9Var.B = u0;
        sr9Var.A = u0;
        sr9Var.z = u0;
        sr9Var.x = d7c.q1(0.1f, u0);
        sr9Var.j = false;
        sr9Var.i = false;
        sr9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        sr9 sr9Var = this.b;
        float[] fArr = sr9Var.e;
        float M = cn.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = sr9Var.e;
        float M2 = cn.M(10.0f);
        fArr2[5] = M2;
        fArr2[4] = M2;
        fArr2[3] = M2;
        fArr2[2] = M2;
        this.e.rewind();
        this.e.addRoundRect(rectF, fArr2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.e);
        this.b.e(canvas, rectF, 1.0f, false, false);
        RectF rectF2 = this.d;
        rectF2.set(0.0f, 0.0f, cn.M(3.0f), getHeight());
        sr9Var.f(canvas, rectF2, 1.0f);
        canvas.restore();
    }

    public void setWebPage(TLRPC.WebPage webPage) {
        boolean z;
        float f2;
        removeAllViews();
        if (webPage.photo != null) {
            z = true;
        } else {
            z = false;
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        String str = webPage.site_name;
        z6c z6cVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(cn.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            f8c.X(textView, d7c.Rl, z6cVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(cn.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            f8c.X(textView2, d7c.d5, z6cVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            f8c.X(textView3, d7c.d5, z6cVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, eff.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, eff.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            yg0 yg0Var = new yg0(getContext());
            yg0Var.setRoundRadius(cn.M(6.0f));
            int M = cn.M(6.0f);
            int i = d7c.d5;
            ShapeDrawable Z = d7c.Z(M, d7c.q1(0.08f, d7c.u0(i, z6cVar)));
            b8c K = f8c.K(0.08f, i);
            yg0Var.setBackground(Z);
            f8c.j(yg0Var, Z, K, null, z6cVar);
            addView(yg0Var, eff.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize y = mk4.y(webPage.photo.sizes, 40, false, null, false);
            yg0Var.h(1, 0L, tz5.f(mk4.y(webPage.photo.sizes, cn.M(36.0f), false, y, true), webPage.photo), tz5.f(y, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(cn.M(10.0f), cn.M(2.0f), cn.M(7.0f), cn.M(6.0f));
    }
}
