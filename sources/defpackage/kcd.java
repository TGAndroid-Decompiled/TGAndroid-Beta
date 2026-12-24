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
public final class kcd extends FrameLayout {
    public static final int f = 0;
    public final k0c a;
    public final yl9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public kcd(Context context, k0c k0cVar) {
        super(context);
        yl9 yl9Var = new yl9(this);
        this.b = yl9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = k0cVar;
        int u0 = p0c.u0(p0c.Rl, k0cVar);
        yl9Var.B = u0;
        yl9Var.A = u0;
        yl9Var.z = u0;
        yl9Var.x = p0c.p1(0.1f, u0);
        yl9Var.j = false;
        yl9Var.i = false;
        yl9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        yl9 yl9Var = this.b;
        float[] fArr = yl9Var.e;
        float M = bm.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = yl9Var.e;
        float M2 = bm.M(10.0f);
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
        rectF2.set(0.0f, 0.0f, bm.M(3.0f), getHeight());
        yl9Var.f(canvas, rectF2, 1.0f);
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
        k0c k0cVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(bm.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            r1c.X(textView, p0c.Rl, k0cVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, n6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(bm.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            r1c.X(textView2, p0c.d5, k0cVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, n6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            r1c.X(textView3, p0c.d5, k0cVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, n6f.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, n6f.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            mf0 mf0Var = new mf0(getContext());
            mf0Var.setRoundRadius(bm.M(6.0f));
            int M = bm.M(6.0f);
            int i = p0c.d5;
            ShapeDrawable Z = p0c.Z(M, p0c.p1(0.08f, p0c.u0(i, k0cVar)));
            n1c K = r1c.K(0.08f, i);
            mf0Var.setBackground(Z);
            r1c.j(mf0Var, Z, K, null, k0cVar);
            addView(mf0Var, n6f.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize y = uf4.y(webPage.photo.sizes, 40, false, null, false);
            mf0Var.i(1, 0L, gu5.f(uf4.y(webPage.photo.sizes, bm.M(36.0f), false, y, true), webPage.photo), gu5.f(y, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(bm.M(10.0f), bm.M(2.0f), bm.M(7.0f), bm.M(6.0f));
    }
}
