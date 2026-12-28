package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class rqf extends LinearLayout implements tie {
    public final wie a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public rqf(Context context, wie wieVar) {
        super(context);
        setOrientation(0);
        this.a = wieVar;
        setPadding(nm.M(20.0f), 0, nm.M(13.0f), 0);
        LinearLayout j = g59.j(context, 1);
        j.setPadding(0, nm.M(10.0f), 0, nm.M(10.0f));
        addView(j, nqh.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(nm.r1("fonts/rmono.ttf"));
        TextView l = g59.l(j, textView, nqh.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        j.addView(l, nqh.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230879);
        addView(imageView, nqh.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.t6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = aje.A6;
        wie wieVar = this.a;
        this.b.setTextColor(aje.u0(i, wieVar));
        int i2 = aje.t6;
        this.c.setTextColor(aje.u0(i2, wieVar));
        this.d.setColorFilter(new PorterDuffColorFilter(aje.u0(i2, wieVar), PorterDuff.Mode.SRC_IN));
    }
}
