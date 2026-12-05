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
public final class f6d extends FrameLayout {
    public static final int f = 0;
    public final hvb a;
    public final ph9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public f6d(Context context, hvb hvbVar) {
        super(context);
        ph9 ph9Var = new ph9(this);
        this.b = ph9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = hvbVar;
        int v0 = lvb.v0(lvb.Zl, hvbVar);
        ph9Var.B = v0;
        ph9Var.A = v0;
        ph9Var.z = v0;
        ph9Var.x = lvb.p1(0.1f, v0);
        ph9Var.j = false;
        ph9Var.i = false;
        ph9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        ph9 ph9Var = this.b;
        float[] fArr = ph9Var.e;
        float M = pl.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = ph9Var.e;
        float M2 = pl.M(10.0f);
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
        rectF2.set(0.0f, 0.0f, pl.M(3.0f), getHeight());
        ph9Var.f(canvas, rectF2, 1.0f);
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
        hvb hvbVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(pl.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            jwb.X(textView, lvb.Zl, hvbVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(pl.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            jwb.X(textView2, lvb.j5, hvbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            jwb.X(textView3, lvb.j5, hvbVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, j0f.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, j0f.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            bf0 bf0Var = new bf0(getContext());
            bf0Var.setRoundRadius(pl.M(6.0f));
            int M = pl.M(6.0f);
            int i = lvb.j5;
            ShapeDrawable b0 = lvb.b0(M, lvb.p1(0.08f, lvb.v0(i, hvbVar)));
            fwb K = jwb.K(0.08f, i);
            bf0Var.setBackground(b0);
            jwb.j(bf0Var, b0, K, null, hvbVar);
            addView(bf0Var, j0f.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize x = ze4.x(webPage.photo.sizes, 40, false, null, false);
            bf0Var.h(1, 0L, lr5.f(ze4.x(webPage.photo.sizes, pl.M(36.0f), false, x, true), webPage.photo), lr5.f(x, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(pl.M(10.0f), pl.M(2.0f), pl.M(7.0f), pl.M(6.0f));
    }
}
