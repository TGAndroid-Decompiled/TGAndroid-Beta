package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class g7d extends LinearLayout implements h0c {
    public final k0c a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public g7d(Context context, k0c k0cVar) {
        super(context);
        setOrientation(0);
        this.a = k0cVar;
        setPadding(bm.M(20.0f), 0, bm.M(13.0f), 0);
        LinearLayout i = nu9.i(context, 1);
        i.setPadding(0, bm.M(10.0f), 0, bm.M(10.0f));
        addView(i, o6f.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.r1("fonts/rmono.ttf"));
        TextView j = nu9.j(i, textView, o6f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = j;
        j.setTextSize(1, 14.0f);
        i.addView(j, o6f.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230878);
        addView(imageView, o6f.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.t6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = p0c.A6;
        k0c k0cVar = this.a;
        this.b.setTextColor(p0c.u0(i, k0cVar));
        int i2 = p0c.t6;
        this.c.setTextColor(p0c.u0(i2, k0cVar));
        this.d.setColorFilter(new PorterDuffColorFilter(p0c.u0(i2, k0cVar), PorterDuff.Mode.SRC_IN));
    }
}
