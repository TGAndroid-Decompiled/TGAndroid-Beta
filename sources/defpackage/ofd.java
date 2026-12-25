package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ofd extends LinearLayout implements w6c {
    public final z6c a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public ofd(Context context, z6c z6cVar) {
        super(context);
        setOrientation(0);
        this.a = z6cVar;
        setPadding(cn.M(20.0f), 0, cn.M(13.0f), 0);
        LinearLayout j = hd9.j(context, 1);
        j.setPadding(0, cn.M(10.0f), 0, cn.M(10.0f));
        addView(j, eff.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cn.r1("fonts/rmono.ttf"));
        TextView l = hd9.l(j, textView, eff.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        j.addView(l, eff.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230879);
        addView(imageView, eff.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.t6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = d7c.A6;
        z6c z6cVar = this.a;
        this.b.setTextColor(d7c.u0(i, z6cVar));
        int i2 = d7c.t6;
        this.c.setTextColor(d7c.u0(i2, z6cVar));
        this.d.setColorFilter(new PorterDuffColorFilter(d7c.u0(i2, z6cVar), PorterDuff.Mode.SRC_IN));
    }
}
