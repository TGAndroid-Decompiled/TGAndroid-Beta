package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class vgd extends LinearLayout implements e8c {
    public final h8c a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public vgd(Context context, h8c h8cVar) {
        super(context);
        setOrientation(0);
        this.a = h8cVar;
        setPadding(cn.M(20.0f), 0, cn.M(13.0f), 0);
        LinearLayout j = dg9.j(context, 1);
        j.setPadding(0, cn.M(10.0f), 0, cn.M(10.0f));
        addView(j, mgf.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cn.r1("fonts/rmono.ttf"));
        TextView l = dg9.l(j, textView, mgf.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        j.addView(l, mgf.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230879);
        addView(imageView, mgf.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.t6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = l8c.A6;
        h8c h8cVar = this.a;
        this.b.setTextColor(l8c.u0(i, h8cVar));
        int i2 = l8c.t6;
        this.c.setTextColor(l8c.u0(i2, h8cVar));
        this.d.setColorFilter(new PorterDuffColorFilter(l8c.u0(i2, h8cVar), PorterDuff.Mode.SRC_IN));
    }
}
