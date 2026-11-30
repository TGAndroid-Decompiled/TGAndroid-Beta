package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class mxc extends LinearLayout implements qrb {
    public final trb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public mxc(Context context, trb trbVar) {
        super(context);
        setOrientation(0);
        this.a = trbVar;
        setPadding(hl.M(20.0f), 0, hl.M(13.0f), 0);
        LinearLayout i = jl9.i(context, 1);
        i.setPadding(0, hl.M(10.0f), 0, hl.M(10.0f));
        addView(i, rwe.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(hl.o1("fonts/rmono.ttf"));
        TextView m = tn8.m(i, textView, rwe.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        i.addView(m, rwe.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230878);
        addView(imageView, rwe.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.z6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = xrb.G6;
        trb trbVar = this.a;
        this.b.setTextColor(xrb.v0(i, trbVar));
        int i2 = xrb.z6;
        this.c.setTextColor(xrb.v0(i2, trbVar));
        this.d.setColorFilter(new PorterDuffColorFilter(xrb.v0(i2, trbVar), PorterDuff.Mode.SRC_IN));
    }
}
