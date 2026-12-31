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
public final class jh1 extends FrameLayout {
    public final int a;
    public final wue b;
    public final wf0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public jh1(int i, wue wueVar, Context context) {
        super(context);
        this.a = i;
        this.b = wueVar;
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(46.0f));
        addView(wf0Var, g2i.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = pm.M(11.0f);
        int i2 = ave.X5;
        Drawable I = ave.I(M, ave.u0(i2, wueVar));
        xve M2 = bwe.M(i2);
        view.setBackground(I);
        bwe.j(view, I, M2, null, wueVar);
        addView(view, g2i.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = pm.M(9.665f);
        int i3 = ave.dk;
        Drawable I2 = ave.I(M3, ave.u0(i3, wueVar));
        xve M4 = bwe.M(i3);
        view2.setBackground(I2);
        bwe.j(view2, I2, M4, null, wueVar);
        addView(view2, g2i.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, g2i.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 16.0f);
        bwe.X(textView, ave.A6, wueVar);
        ws7.i(textView);
        TextView l = dd8.l(linearLayout, textView, g2i.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = l;
        l.setMaxLines(1);
        l.setSingleLine(true);
        l.setEllipsize(truncateAt);
        l.setTextSize(1, 14.0f);
        bwe.X(l, ave.t6, wueVar);
        linearLayout.addView(l, g2i.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        bwe.s(imageView2, ave.G6, wueVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232074);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, g2i.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(pm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), ave.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(58.0f), 1073741824));
    }
}
