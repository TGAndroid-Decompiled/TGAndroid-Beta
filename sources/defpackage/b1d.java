package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class b1d extends LinearLayout implements evb {
    public final hvb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public b1d(Context context, hvb hvbVar) {
        super(context);
        setOrientation(0);
        this.a = hvbVar;
        setPadding(pl.M(20.0f), 0, pl.M(13.0f), 0);
        LinearLayout i = io9.i(context, 1);
        i.setPadding(0, pl.M(10.0f), 0, pl.M(10.0f));
        addView(i, j0f.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pl.p1("fonts/rmono.ttf"));
        TextView m = xq8.m(i, textView, j0f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        i.addView(m, j0f.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230878);
        addView(imageView, j0f.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.z6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = lvb.G6;
        hvb hvbVar = this.a;
        this.b.setTextColor(lvb.v0(i, hvbVar));
        int i2 = lvb.z6;
        this.c.setTextColor(lvb.v0(i2, hvbVar));
        this.d.setColorFilter(new PorterDuffColorFilter(lvb.v0(i2, hvbVar), PorterDuff.Mode.SRC_IN));
    }
}
