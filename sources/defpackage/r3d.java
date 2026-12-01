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
public final class r3d extends FrameLayout {
    public static final int f = 0;
    public final atb a;
    public final uf9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public r3d(Context context, atb atbVar) {
        super(context);
        uf9 uf9Var = new uf9(this);
        this.b = uf9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = atbVar;
        int v0 = etb.v0(etb.Zl, atbVar);
        uf9Var.B = v0;
        uf9Var.A = v0;
        uf9Var.z = v0;
        uf9Var.x = etb.p1(0.1f, v0);
        uf9Var.j = false;
        uf9Var.i = false;
        uf9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        uf9 uf9Var = this.b;
        float[] fArr = uf9Var.e;
        float M = gl.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = uf9Var.e;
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
        uf9Var.f(canvas, rectF2, 1.0f);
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
        atb atbVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(gl.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            cub.X(textView, etb.Zl, atbVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(gl.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            cub.X(textView2, etb.j5, atbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            cub.X(textView3, etb.j5, atbVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, vxe.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, vxe.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            ne0 ne0Var = new ne0(getContext());
            ne0Var.setRoundRadius(gl.M(6.0f));
            int M = gl.M(6.0f);
            int i = etb.j5;
            ShapeDrawable b0 = etb.b0(M, etb.p1(0.08f, etb.v0(i, atbVar)));
            ytb K = cub.K(0.08f, i);
            ne0Var.setBackground(b0);
            cub.j(ne0Var, b0, K, null, atbVar);
            addView(ne0Var, vxe.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize x = ud4.x(webPage.photo.sizes, 40, false, null, false);
            ne0Var.i(1, 0L, iq5.f(ud4.x(webPage.photo.sizes, gl.M(36.0f), false, x, true), webPage.photo), iq5.f(x, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(gl.M(10.0f), gl.M(2.0f), gl.M(7.0f), gl.M(6.0f));
    }
}
