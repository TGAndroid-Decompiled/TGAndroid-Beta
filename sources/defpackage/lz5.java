package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class lz5 extends FrameLayout implements zxb {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final oz5 f;

    public lz5(oz5 oz5Var, Context context) {
        super(context);
        this.f = oz5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(gyb.I(46, gyb.v0(null, gyb.L7, false), gyb.v0(null, gyb.S7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231616);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, l3f.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        zu2.r(textView, 1, 16.0f);
        izb.X(textView, gyb.A6, null);
        addView(textView, l3f.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        izb.X(textView2, gyb.s6, null);
        addView(textView2, l3f.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int v0 = gyb.v0(null, gyb.L7, false);
        int v02 = gyb.v0(null, gyb.S7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (v0 != this.d || v02 != this.e) {
                this.d = v0;
                this.e = v02;
                imageView.setBackground(gyb.I(46, v0, v02));
                invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
