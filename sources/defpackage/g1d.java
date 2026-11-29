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
public final class g1d extends FrameLayout {
    public static final int f = 0;
    public final wqb a;
    public final td9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public g1d(Context context, wqb wqbVar) {
        super(context);
        td9 td9Var = new td9(this);
        this.b = td9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = wqbVar;
        int v0 = brb.v0(brb.Zl, wqbVar);
        td9Var.B = v0;
        td9Var.A = v0;
        td9Var.z = v0;
        td9Var.x = brb.p1(0.1f, v0);
        td9Var.j = false;
        td9Var.i = false;
        td9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        td9 td9Var = this.b;
        float[] fArr = td9Var.e;
        float L = hm.L(10.0f);
        fArr[7] = L;
        fArr[6] = L;
        fArr[1] = L;
        fArr[0] = L;
        float[] fArr2 = td9Var.e;
        float L2 = hm.L(10.0f);
        fArr2[5] = L2;
        fArr2[4] = L2;
        fArr2[3] = L2;
        fArr2[2] = L2;
        this.e.rewind();
        this.e.addRoundRect(rectF, fArr2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.e);
        this.b.e(canvas, rectF, 1.0f, false, false);
        RectF rectF2 = this.d;
        rectF2.set(0.0f, 0.0f, hm.L(3.0f), getHeight());
        td9Var.f(canvas, rectF2, 1.0f);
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
        wqb wqbVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(hm.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            asb.X(textView, brb.Zl, wqbVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(hm.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            asb.X(textView2, brb.j5, wqbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            asb.X(textView3, brb.j5, wqbVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, dve.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, dve.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            df0 df0Var = new df0(getContext());
            df0Var.setRoundRadius(hm.L(6.0f));
            int L = hm.L(6.0f);
            int i = brb.j5;
            ShapeDrawable b0 = brb.b0(L, brb.p1(0.08f, brb.v0(i, wqbVar)));
            wrb K = asb.K(0.08f, i);
            df0Var.setBackground(b0);
            asb.j(df0Var, b0, K, null, wqbVar);
            addView(df0Var, dve.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize w = ad4.w(webPage.photo.sizes, 40, false, null, false);
            df0Var.i(1, 0L, ep5.f(ad4.w(webPage.photo.sizes, hm.L(36.0f), false, w, true), webPage.photo), ep5.f(w, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(hm.L(10.0f), hm.L(2.0f), hm.L(7.0f), hm.L(6.0f));
    }
}
