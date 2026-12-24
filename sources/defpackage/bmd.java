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
public final class bmd extends FrameLayout {
    public static final int f = 0;
    public final h8c a;
    public final ss9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public bmd(Context context, h8c h8cVar) {
        super(context);
        ss9 ss9Var = new ss9(this);
        this.b = ss9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = h8cVar;
        int u0 = l8c.u0(l8c.Rl, h8cVar);
        ss9Var.B = u0;
        ss9Var.A = u0;
        ss9Var.z = u0;
        ss9Var.x = l8c.q1(0.1f, u0);
        ss9Var.j = false;
        ss9Var.i = false;
        ss9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        ss9 ss9Var = this.b;
        float[] fArr = ss9Var.e;
        float M = cn.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = ss9Var.e;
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
        ss9Var.f(canvas, rectF2, 1.0f);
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
        h8c h8cVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(cn.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            n9c.X(textView, l8c.Rl, h8cVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(cn.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            n9c.X(textView2, l8c.d5, h8cVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            n9c.X(textView3, l8c.d5, h8cVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, mgf.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, mgf.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            yg0 yg0Var = new yg0(getContext());
            yg0Var.setRoundRadius(cn.M(6.0f));
            int M = cn.M(6.0f);
            int i = l8c.d5;
            ShapeDrawable Z = l8c.Z(M, l8c.q1(0.08f, l8c.u0(i, h8cVar)));
            j9c K = n9c.K(0.08f, i);
            yg0Var.setBackground(Z);
            n9c.j(yg0Var, Z, K, null, h8cVar);
            addView(yg0Var, mgf.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize y = ok4.y(webPage.photo.sizes, 40, false, null, false);
            yg0Var.h(1, 0L, xz5.f(ok4.y(webPage.photo.sizes, cn.M(36.0f), false, y, true), webPage.photo), xz5.f(y, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(cn.M(10.0f), cn.M(2.0f), cn.M(7.0f), cn.M(6.0f));
    }
}
