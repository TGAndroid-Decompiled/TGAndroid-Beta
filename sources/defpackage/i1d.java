package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class i1d extends LinearLayout implements kvb {
    public final nvb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public i1d(Context context, nvb nvbVar) {
        super(context);
        setOrientation(0);
        this.a = nvbVar;
        setPadding(ul.M(20.0f), 0, ul.M(13.0f), 0);
        LinearLayout j = to9.j(context, 1);
        j.setPadding(0, ul.M(10.0f), 0, ul.M(10.0f));
        addView(j, n0f.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ul.p1("fonts/rmono.ttf"));
        TextView m = er8.m(j, textView, n0f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, n0f.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230878);
        addView(imageView, n0f.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.z6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = svb.G6;
        nvb nvbVar = this.a;
        this.b.setTextColor(svb.w0(i, nvbVar));
        int i2 = svb.z6;
        this.c.setTextColor(svb.w0(i2, nvbVar));
        this.d.setColorFilter(new PorterDuffColorFilter(svb.w0(i2, nvbVar), PorterDuff.Mode.SRC_IN));
    }
}
