package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class ky5 extends FrameLayout implements bwb {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final ny5 f;

    public ky5(ny5 ny5Var, Context context) {
        super(context);
        this.f = ny5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(jwb.L(46, jwb.x0(null, jwb.R7, false), jwb.x0(null, jwb.Y7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231616);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, b1f.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        ku2.s(textView, 1, 16.0f);
        hxb.X(textView, jwb.G6, null);
        addView(textView, b1f.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        hxb.X(textView2, jwb.y6, null);
        addView(textView2, b1f.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(58.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int x0 = jwb.x0(null, jwb.R7, false);
        int x02 = jwb.x0(null, jwb.Y7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (x0 != this.d || x02 != this.e) {
                this.d = x0;
                this.e = x02;
                imageView.setBackground(jwb.L(46, x0, x02));
                invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
