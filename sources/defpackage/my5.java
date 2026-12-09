package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class my5 extends FrameLayout implements fwb {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final py5 f;

    public my5(py5 py5Var, Context context) {
        super(context);
        this.f = py5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(nwb.L(46, nwb.x0(null, nwb.R7, false), nwb.x0(null, nwb.Y7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231616);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, k1f.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        lu2.s(textView, 1, 16.0f);
        lxb.X(textView, nwb.G6, null);
        addView(textView, k1f.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        lxb.X(textView2, nwb.y6, null);
        addView(textView2, k1f.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int x0 = nwb.x0(null, nwb.R7, false);
        int x02 = nwb.x0(null, nwb.Y7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (x0 != this.d || x02 != this.e) {
                this.d = x0;
                this.e = x02;
                imageView.setBackground(nwb.L(46, x0, x02));
                invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
