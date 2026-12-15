package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class iz5 extends FrameLayout implements vxb {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final lz5 f;

    public iz5(lz5 lz5Var, Context context) {
        super(context);
        this.f = lz5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(cyb.I(46, cyb.v0(null, cyb.L7, false), cyb.v0(null, cyb.S7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231616);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, h3f.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        zu2.r(textView, 1, 16.0f);
        ezb.X(textView, cyb.A6, null);
        addView(textView, h3f.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        ezb.X(textView2, cyb.s6, null);
        addView(textView2, h3f.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int v0 = cyb.v0(null, cyb.L7, false);
        int v02 = cyb.v0(null, cyb.S7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (v0 != this.d || v02 != this.e) {
                this.d = v0;
                this.e = v02;
                imageView.setBackground(cyb.I(46, v0, v02));
                invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
