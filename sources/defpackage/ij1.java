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
public final class ij1 extends FrameLayout {
    public final int a;
    public final krd b;
    public final vg0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public ij1(int i, krd krdVar, Context context) {
        super(context);
        this.a = i;
        this.b = krdVar;
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(46.0f));
        addView(vg0Var, tzg.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = an.M(11.0f);
        int i2 = ord.X5;
        Drawable I = ord.I(M, ord.u0(i2, krdVar));
        msd M2 = qsd.M(i2);
        view.setBackground(I);
        qsd.j(view, I, M2, null, krdVar);
        addView(view, tzg.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = an.M(9.665f);
        int i3 = ord.dk;
        Drawable I2 = ord.I(M3, ord.u0(i3, krdVar));
        msd M4 = qsd.M(i3);
        view2.setBackground(I2);
        qsd.j(view2, I2, M4, null, krdVar);
        addView(view2, tzg.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, tzg.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tzg.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 16.0f);
        qsd.X(textView, ord.A6, krdVar);
        e38.i(textView);
        TextView l = de9.l(linearLayout, textView, tzg.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = l;
        l.setMaxLines(1);
        l.setSingleLine(true);
        l.setEllipsize(truncateAt);
        l.setTextSize(1, 14.0f);
        qsd.X(l, ord.t6, krdVar);
        linearLayout.addView(l, tzg.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        qsd.s(imageView2, ord.G6, krdVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232074);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, tzg.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(an.M(72.0f), getHeight() - 1, getWidth(), getHeight(), ord.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(58.0f), 1073741824));
    }
}
