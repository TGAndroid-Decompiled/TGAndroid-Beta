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
public final class q3d extends FrameLayout {
    public static final int f = 0;
    public final ysb a;
    public final tf9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public q3d(Context context, ysb ysbVar) {
        super(context);
        tf9 tf9Var = new tf9(this);
        this.b = tf9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = ysbVar;
        int v0 = ctb.v0(ctb.Zl, ysbVar);
        tf9Var.B = v0;
        tf9Var.A = v0;
        tf9Var.z = v0;
        tf9Var.x = ctb.p1(0.1f, v0);
        tf9Var.j = false;
        tf9Var.i = false;
        tf9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        tf9 tf9Var = this.b;
        float[] fArr = tf9Var.e;
        float M = gl.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = tf9Var.e;
        float M2 = gl.M(10.0f);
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
        rectF2.set(0.0f, 0.0f, gl.M(3.0f), getHeight());
        tf9Var.f(canvas, rectF2, 1.0f);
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
        ysb ysbVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(gl.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            aub.X(textView, ctb.Zl, ysbVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(gl.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            aub.X(textView2, ctb.j5, ysbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            aub.X(textView3, ctb.j5, ysbVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, uxe.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, uxe.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            ne0 ne0Var = new ne0(getContext());
            ne0Var.setRoundRadius(gl.M(6.0f));
            int M = gl.M(6.0f);
            int i = ctb.j5;
            ShapeDrawable b0 = ctb.b0(M, ctb.p1(0.08f, ctb.v0(i, ysbVar)));
            wtb K = aub.K(0.08f, i);
            ne0Var.setBackground(b0);
            aub.j(ne0Var, b0, K, null, ysbVar);
            addView(ne0Var, uxe.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize x = vd4.x(webPage.photo.sizes, 40, false, null, false);
            ne0Var.i(1, 0L, jq5.f(vd4.x(webPage.photo.sizes, gl.M(36.0f), false, x, true), webPage.photo), jq5.f(x, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(gl.M(10.0f), gl.M(2.0f), gl.M(7.0f), gl.M(6.0f));
    }
}
