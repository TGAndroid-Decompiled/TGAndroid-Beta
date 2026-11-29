package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class tu5 extends FrameLayout implements tqb {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final wu5 f;

    public tu5(wu5 wu5Var, Context context) {
        super(context);
        this.f = wu5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(brb.L(46, brb.w0(null, brb.R7, false), brb.w0(null, brb.Y7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231614);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, dve.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        ht2.t(textView, 1, 16.0f);
        asb.X(textView, brb.G6, null);
        addView(textView, dve.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, brb.y6, null);
        addView(textView2, dve.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(58.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int w0 = brb.w0(null, brb.R7, false);
        int w02 = brb.w0(null, brb.Y7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (w0 != this.d || w02 != this.e) {
                this.d = w0;
                this.e = w02;
                imageView.setBackground(brb.L(46, w0, w02));
                invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
