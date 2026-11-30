package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class bwc extends LinearLayout implements hqb {
    public final kqb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public bwc(Context context, kqb kqbVar) {
        super(context);
        setOrientation(0);
        this.a = kqbVar;
        setPadding(gl.M(20.0f), 0, gl.M(13.0f), 0);
        LinearLayout j = ck9.j(context, 1);
        j.setPadding(0, gl.M(10.0f), 0, gl.M(10.0f));
        addView(j, que.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o1("fonts/rmono.ttf"));
        TextView m = km8.m(j, textView, que.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, que.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230878);
        addView(imageView, que.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.z6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = pqb.G6;
        kqb kqbVar = this.a;
        this.b.setTextColor(pqb.v0(i, kqbVar));
        int i2 = pqb.z6;
        this.c.setTextColor(pqb.v0(i2, kqbVar));
        this.d.setColorFilter(new PorterDuffColorFilter(pqb.v0(i2, kqbVar), PorterDuff.Mode.SRC_IN));
    }
}
