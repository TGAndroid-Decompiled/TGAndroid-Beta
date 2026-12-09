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
public final class g7d extends FrameLayout {
    public static final int f = 0;
    public final iwb a;
    public final dj9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public g7d(Context context, iwb iwbVar) {
        super(context);
        dj9 dj9Var = new dj9(this);
        this.b = dj9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = iwbVar;
        int w0 = nwb.w0(nwb.Xl, iwbVar);
        dj9Var.B = w0;
        dj9Var.A = w0;
        dj9Var.z = w0;
        dj9Var.x = nwb.r1(0.1f, w0);
        dj9Var.j = false;
        dj9Var.i = false;
        dj9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        dj9 dj9Var = this.b;
        float[] fArr = dj9Var.e;
        float M = bm.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = dj9Var.e;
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
        dj9Var.f(canvas, rectF2, 1.0f);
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
        iwb iwbVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(bm.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            lxb.X(textView, nwb.Xl, iwbVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(bm.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            lxb.X(textView2, nwb.j5, iwbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            lxb.X(textView3, nwb.j5, iwbVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, k1f.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, k1f.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            lf0 lf0Var = new lf0(getContext());
            lf0Var.setRoundRadius(bm.M(6.0f));
            int M = bm.M(6.0f);
            int i = nwb.j5;
            ShapeDrawable b0 = nwb.b0(M, nwb.r1(0.08f, nwb.w0(i, iwbVar)));
            hxb K = lxb.K(0.08f, i);
            lf0Var.setBackground(b0);
            lxb.j(lf0Var, b0, K, null, iwbVar);
            addView(lf0Var, k1f.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize x = hf4.x(webPage.photo.sizes, 40, false, null, false);
            lf0Var.i(1, 0L, ws5.f(hf4.x(webPage.photo.sizes, bm.M(36.0f), false, x, true), webPage.photo), ws5.f(x, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(bm.M(10.0f), bm.M(2.0f), bm.M(7.0f), bm.M(6.0f));
    }
}
