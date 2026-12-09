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
public final class vh1 extends FrameLayout {
    public final int a;
    public final iwb b;
    public final lf0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public vh1(int i, iwb iwbVar, Context context) {
        super(context);
        this.a = i;
        this.b = iwbVar;
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(bm.M(46.0f));
        addView(lf0Var, k1f.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = bm.M(11.0f);
        int i2 = nwb.d6;
        Drawable K = nwb.K(M, nwb.w0(i2, iwbVar));
        hxb M2 = lxb.M(i2);
        view.setBackground(K);
        lxb.j(view, K, M2, null, iwbVar);
        addView(view, k1f.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = bm.M(9.665f);
        int i3 = nwb.jk;
        Drawable K2 = nwb.K(M3, nwb.w0(i3, iwbVar));
        hxb M4 = lxb.M(i3);
        view2.setBackground(K2);
        lxb.j(view2, K2, M4, null, iwbVar);
        addView(view2, k1f.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, k1f.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, k1f.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        lxb.X(textView, nwb.G6, iwbVar);
        dv7.i(textView);
        TextView m = js8.m(linearLayout, textView, k1f.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = m;
        m.setMaxLines(1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setTextSize(1, 14.0f);
        lxb.X(m, nwb.z6, iwbVar);
        linearLayout.addView(m, k1f.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        lxb.s(imageView2, nwb.M6, iwbVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(2131232069);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, k1f.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(bm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), nwb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
    }
}
