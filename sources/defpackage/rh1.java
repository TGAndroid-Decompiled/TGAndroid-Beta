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
public final class rh1 extends FrameLayout {
    public final int a;
    public final nvb b;
    public final gf0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public rh1(int i, nvb nvbVar, Context context) {
        super(context);
        this.a = i;
        this.b = nvbVar;
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(46.0f));
        addView(gf0Var, n0f.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = ul.M(11.0f);
        int i2 = svb.d6;
        Drawable K = svb.K(M, svb.w0(i2, nvbVar));
        mwb M2 = qwb.M(i2);
        view.setBackground(K);
        qwb.j(view, K, M2, null, nvbVar);
        addView(view, n0f.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = ul.M(9.665f);
        int i3 = svb.jk;
        Drawable K2 = svb.K(M3, svb.w0(i3, nvbVar));
        mwb M4 = qwb.M(i3);
        view2.setBackground(K2);
        qwb.j(view2, K2, M4, null, nvbVar);
        addView(view2, n0f.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, n0f.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n0f.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 16.0f);
        qwb.X(textView, svb.G6, nvbVar);
        yt7.i(textView);
        TextView m = er8.m(linearLayout, textView, n0f.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = m;
        m.setMaxLines(1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setTextSize(1, 14.0f);
        qwb.X(m, svb.z6, nvbVar);
        linearLayout.addView(m, n0f.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        qwb.s(imageView2, svb.M6, nvbVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232067);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, n0f.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(ul.M(72.0f), getHeight() - 1, getWidth(), getHeight(), svb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(58.0f), 1073741824));
    }
}
