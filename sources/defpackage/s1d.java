package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class s1d extends LinearLayout implements bwb {
    public final ewb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public s1d(Context context, ewb ewbVar) {
        super(context);
        setOrientation(0);
        this.a = ewbVar;
        setPadding(am.M(20.0f), 0, am.M(13.0f), 0);
        LinearLayout j = gp9.j(context, 1);
        j.setPadding(0, am.M(10.0f), 0, am.M(10.0f));
        addView(j, b1f.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(am.q1("fonts/rmono.ttf"));
        TextView m = zr8.m(j, textView, b1f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, b1f.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230878);
        addView(imageView, b1f.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.z6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = jwb.G6;
        ewb ewbVar = this.a;
        this.b.setTextColor(jwb.w0(i, ewbVar));
        int i2 = jwb.z6;
        this.c.setTextColor(jwb.w0(i2, ewbVar));
        this.d.setColorFilter(new PorterDuffColorFilter(jwb.w0(i2, ewbVar), PorterDuff.Mode.SRC_IN));
    }
}
