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
public final class p4d extends FrameLayout {
    public static final int f = 0;
    public final rtb a;
    public final jg9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public p4d(Context context, rtb rtbVar) {
        super(context);
        jg9 jg9Var = new jg9(this);
        this.b = jg9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = rtbVar;
        int v0 = wtb.v0(wtb.Zl, rtbVar);
        jg9Var.B = v0;
        jg9Var.A = v0;
        jg9Var.z = v0;
        jg9Var.x = wtb.p1(0.1f, v0);
        jg9Var.j = false;
        jg9Var.i = false;
        jg9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        jg9 jg9Var = this.b;
        float[] fArr = jg9Var.e;
        float M = ol.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = jg9Var.e;
        float M2 = ol.M(10.0f);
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
        rectF2.set(0.0f, 0.0f, ol.M(3.0f), getHeight());
        jg9Var.f(canvas, rectF2, 1.0f);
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
        rtb rtbVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(ol.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            uub.X(textView, wtb.Zl, rtbVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(ol.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            uub.X(textView2, wtb.j5, rtbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            uub.X(textView3, wtb.j5, rtbVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, sye.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, sye.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            af0 af0Var = new af0(getContext());
            af0Var.setRoundRadius(ol.M(6.0f));
            int M = ol.M(6.0f);
            int i = wtb.j5;
            ShapeDrawable b0 = wtb.b0(M, wtb.p1(0.08f, wtb.v0(i, rtbVar)));
            qub K = uub.K(0.08f, i);
            af0Var.setBackground(b0);
            uub.j(af0Var, b0, K, null, rtbVar);
            addView(af0Var, sye.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize x = pe4.x(webPage.photo.sizes, 40, false, null, false);
            af0Var.i(1, 0L, cr5.f(pe4.x(webPage.photo.sizes, ol.M(36.0f), false, x, true), webPage.photo), cr5.f(x, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(ol.M(10.0f), ol.M(2.0f), ol.M(7.0f), ol.M(6.0f));
    }
}
