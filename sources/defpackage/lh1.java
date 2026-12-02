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
public final class lh1 extends FrameLayout {
    public final int a;
    public final stb b;
    public final af0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public lh1(int i, stb stbVar, Context context) {
        super(context);
        this.a = i;
        this.b = stbVar;
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(46.0f));
        addView(af0Var, tye.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = ol.M(11.0f);
        int i2 = xtb.d6;
        Drawable K = xtb.K(M, xtb.v0(i2, stbVar));
        rub M2 = vub.M(i2);
        view.setBackground(K);
        vub.j(view, K, M2, null, stbVar);
        addView(view, tye.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = ol.M(9.665f);
        int i3 = xtb.lk;
        Drawable K2 = xtb.K(M3, xtb.v0(i3, stbVar));
        rub M4 = vub.M(i3);
        view2.setBackground(K2);
        vub.j(view2, K2, M4, null, stbVar);
        addView(view2, tye.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, tye.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tye.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 16.0f);
        vub.X(textView, xtb.G6, stbVar);
        es7.i(textView);
        TextView m = op8.m(linearLayout, textView, tye.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = m;
        m.setMaxLines(1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setTextSize(1, 14.0f);
        vub.X(m, xtb.z6, stbVar);
        linearLayout.addView(m, tye.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        vub.s(imageView2, xtb.M6, stbVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232067);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, tye.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(ol.M(72.0f), getHeight() - 1, getWidth(), getHeight(), xtb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(58.0f), 1073741824));
    }
}
