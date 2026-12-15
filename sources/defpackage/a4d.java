package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class a4d extends LinearLayout implements zxb {
    public final cyb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public a4d(Context context, cyb cybVar) {
        super(context);
        setOrientation(0);
        this.a = cybVar;
        setPadding(bm.M(20.0f), 0, bm.M(13.0f), 0);
        LinearLayout i = ss9.i(context, 1);
        i.setPadding(0, bm.M(10.0f), 0, bm.M(10.0f));
        addView(i, l3f.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.q1("fonts/rmono.ttf"));
        TextView m = ft8.m(i, textView, l3f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        i.addView(m, l3f.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230878);
        addView(imageView, l3f.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.t6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = gyb.A6;
        cyb cybVar = this.a;
        this.b.setTextColor(gyb.u0(i, cybVar));
        int i2 = gyb.t6;
        this.c.setTextColor(gyb.u0(i2, cybVar));
        this.d.setColorFilter(new PorterDuffColorFilter(gyb.u0(i2, cybVar), PorterDuff.Mode.SRC_IN));
    }
}
