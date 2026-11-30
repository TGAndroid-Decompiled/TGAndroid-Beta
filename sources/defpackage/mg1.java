package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class mg1 extends FrameLayout {
    public final int a;
    public final trb b;
    public final de0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public mg1(int i, trb trbVar, Context context) {
        super(context);
        this.a = i;
        this.b = trbVar;
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(hl.M(46.0f));
        addView(de0Var, rwe.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = hl.M(11.0f);
        int i2 = xrb.d6;
        Drawable K = xrb.K(M, xrb.v0(i2, trbVar));
        rsb M2 = vsb.M(i2);
        view.setBackground(K);
        vsb.j(view, K, M2, null, trbVar);
        addView(view, rwe.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = hl.M(9.665f);
        int i3 = xrb.lk;
        Drawable K2 = xrb.K(M3, xrb.v0(i3, trbVar));
        rsb M4 = vsb.M(i3);
        view2.setBackground(K2);
        vsb.j(view2, K2, M4, null, trbVar);
        addView(view2, rwe.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, rwe.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rwe.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 16.0f);
        vsb.X(textView, xrb.G6, trbVar);
        lq7.i(textView);
        TextView m = tn8.m(linearLayout, textView, rwe.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = m;
        m.setMaxLines(1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setTextSize(1, 14.0f);
        vsb.X(m, xrb.z6, trbVar);
        linearLayout.addView(m, rwe.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        vsb.s(imageView2, xrb.M6, trbVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232067);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, rwe.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(hl.M(72.0f), getHeight() - 1, getWidth(), getHeight(), xrb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(58.0f), 1073741824));
    }
}
