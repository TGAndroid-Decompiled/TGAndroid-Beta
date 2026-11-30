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
public final class n2d extends FrameLayout {
    public static final int f = 0;
    public final trb a;
    public final qe9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public n2d(Context context, trb trbVar) {
        super(context);
        qe9 qe9Var = new qe9(this);
        this.b = qe9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = trbVar;
        int v0 = xrb.v0(xrb.Zl, trbVar);
        qe9Var.B = v0;
        qe9Var.A = v0;
        qe9Var.z = v0;
        qe9Var.x = xrb.p1(0.1f, v0);
        qe9Var.j = false;
        qe9Var.i = false;
        qe9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        qe9 qe9Var = this.b;
        float[] fArr = qe9Var.e;
        float M = hl.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = qe9Var.e;
        float M2 = hl.M(10.0f);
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
        rectF2.set(0.0f, 0.0f, hl.M(3.0f), getHeight());
        qe9Var.f(canvas, rectF2, 1.0f);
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
        trb trbVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(hl.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            vsb.X(textView, xrb.Zl, trbVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(hl.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            vsb.X(textView2, xrb.j5, trbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            vsb.X(textView3, xrb.j5, trbVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, rwe.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, rwe.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            de0 de0Var = new de0(getContext());
            de0Var.setRoundRadius(hl.M(6.0f));
            int M = hl.M(6.0f);
            int i = xrb.j5;
            ShapeDrawable b0 = xrb.b0(M, xrb.p1(0.08f, xrb.v0(i, trbVar)));
            rsb K = vsb.K(0.08f, i);
            de0Var.setBackground(b0);
            vsb.j(de0Var, b0, K, null, trbVar);
            addView(de0Var, rwe.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize x = zc4.x(webPage.photo.sizes, 40, false, null, false);
            de0Var.i(1, 0L, mp5.f(zc4.x(webPage.photo.sizes, hl.M(36.0f), false, x, true), webPage.photo), mp5.f(x, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(hl.M(10.0f), hl.M(2.0f), hl.M(7.0f), hl.M(6.0f));
    }
}
