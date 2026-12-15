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
public final class f9d extends FrameLayout {
    public static final int f = 0;
    public final cyb a;
    public final ck9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public f9d(Context context, cyb cybVar) {
        super(context);
        ck9 ck9Var = new ck9(this);
        this.b = ck9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = cybVar;
        int u0 = gyb.u0(gyb.Rl, cybVar);
        ck9Var.B = u0;
        ck9Var.A = u0;
        ck9Var.z = u0;
        ck9Var.x = gyb.p1(0.1f, u0);
        ck9Var.j = false;
        ck9Var.i = false;
        ck9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        ck9 ck9Var = this.b;
        float[] fArr = ck9Var.e;
        float M = bm.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = ck9Var.e;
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
        ck9Var.f(canvas, rectF2, 1.0f);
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
        cyb cybVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(bm.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            izb.X(textView, gyb.Rl, cybVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(bm.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            izb.X(textView2, gyb.d5, cybVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            izb.X(textView3, gyb.d5, cybVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, l3f.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, l3f.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            mf0 mf0Var = new mf0(getContext());
            mf0Var.setRoundRadius(bm.M(6.0f));
            int M = bm.M(6.0f);
            int i = gyb.d5;
            ShapeDrawable Y = gyb.Y(M, gyb.p1(0.08f, gyb.u0(i, cybVar)));
            ezb K = izb.K(0.08f, i);
            mf0Var.setBackground(Y);
            izb.j(mf0Var, Y, K, null, cybVar);
            addView(mf0Var, l3f.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize x = xf4.x(webPage.photo.sizes, 40, false, null, false);
            mf0Var.h(1, 0L, vt5.f(xf4.x(webPage.photo.sizes, bm.M(36.0f), false, x, true), webPage.photo), vt5.f(x, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(bm.M(10.0f), bm.M(2.0f), bm.M(7.0f), bm.M(6.0f));
    }
}
