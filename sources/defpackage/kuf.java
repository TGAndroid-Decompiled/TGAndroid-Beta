package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class kuf extends LinearLayout implements rle {
    public final ule a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public kuf(Context context, ule uleVar) {
        super(context);
        setOrientation(0);
        this.a = uleVar;
        setPadding(nm.M(20.0f), 0, nm.M(13.0f), 0);
        LinearLayout j = y69.j(context, 1);
        j.setPadding(0, nm.M(10.0f), 0, nm.M(10.0f));
        addView(j, euh.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(nm.r1("fonts/rmono.ttf"));
        TextView l = y69.l(j, textView, euh.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        j.addView(l, euh.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230879);
        addView(imageView, euh.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.t6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = yle.A6;
        ule uleVar = this.a;
        this.b.setTextColor(yle.u0(i, uleVar));
        int i2 = yle.t6;
        this.c.setTextColor(yle.u0(i2, uleVar));
        this.d.setColorFilter(new PorterDuffColorFilter(yle.u0(i2, uleVar), PorterDuff.Mode.SRC_IN));
    }
}
