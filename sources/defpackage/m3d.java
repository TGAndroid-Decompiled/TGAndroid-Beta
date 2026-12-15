package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class m3d extends LinearLayout implements oxb {
    public final rxb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public m3d(Context context, rxb rxbVar) {
        super(context);
        setOrientation(0);
        this.a = rxbVar;
        setPadding(bm.M(20.0f), 0, bm.M(13.0f), 0);
        LinearLayout i = ms9.i(context, 1);
        i.setPadding(0, bm.M(10.0f), 0, bm.M(10.0f));
        addView(i, x2f.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.q1("fonts/rmono.ttf"));
        TextView m = zs8.m(i, textView, x2f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        i.addView(m, x2f.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230878);
        addView(imageView, x2f.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.t6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = vxb.A6;
        rxb rxbVar = this.a;
        this.b.setTextColor(vxb.u0(i, rxbVar));
        int i2 = vxb.t6;
        this.c.setTextColor(vxb.u0(i2, rxbVar));
        this.d.setColorFilter(new PorterDuffColorFilter(vxb.u0(i2, rxbVar), PorterDuff.Mode.SRC_IN));
    }
}
