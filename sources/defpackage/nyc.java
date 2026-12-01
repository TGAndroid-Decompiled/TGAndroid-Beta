package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class nyc extends LinearLayout implements ssb {
    public final vsb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public nyc(Context context, vsb vsbVar) {
        super(context);
        setOrientation(0);
        this.a = vsbVar;
        setPadding(gl.M(20.0f), 0, gl.M(13.0f), 0);
        LinearLayout i = jm9.i(context, 1);
        i.setPadding(0, gl.M(10.0f), 0, gl.M(10.0f));
        addView(i, rxe.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o1("fonts/rmono.ttf"));
        TextView m = vo8.m(i, textView, rxe.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        i.addView(m, rxe.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230878);
        addView(imageView, rxe.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.z6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = zsb.G6;
        vsb vsbVar = this.a;
        this.b.setTextColor(zsb.v0(i, vsbVar));
        int i2 = zsb.z6;
        this.c.setTextColor(zsb.v0(i2, vsbVar));
        this.d.setColorFilter(new PorterDuffColorFilter(zsb.v0(i2, vsbVar), PorterDuff.Mode.SRC_IN));
    }
}
