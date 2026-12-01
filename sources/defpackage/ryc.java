package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ryc extends LinearLayout implements xsb {
    public final atb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public ryc(Context context, atb atbVar) {
        super(context);
        setOrientation(0);
        this.a = atbVar;
        setPadding(gl.M(20.0f), 0, gl.M(13.0f), 0);
        LinearLayout i = nm9.i(context, 1);
        i.setPadding(0, gl.M(10.0f), 0, gl.M(10.0f));
        addView(i, vxe.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o1("fonts/rmono.ttf"));
        TextView m = zo8.m(i, textView, vxe.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        i.addView(m, vxe.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230878);
        addView(imageView, vxe.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.z6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = etb.G6;
        atb atbVar = this.a;
        this.b.setTextColor(etb.v0(i, atbVar));
        int i2 = etb.z6;
        this.c.setTextColor(etb.v0(i2, atbVar));
        this.d.setColorFilter(new PorterDuffColorFilter(etb.v0(i2, atbVar), PorterDuff.Mode.SRC_IN));
    }
}
