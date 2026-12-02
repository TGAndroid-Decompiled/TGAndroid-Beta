package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ehc extends LinearLayout implements ptb {
    public final stb a;
    public final ImageView b;
    public final LinearLayout c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public int r;

    public ehc(Context context, stb stbVar) {
        super(context);
        setOrientation(0);
        this.a = stbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, tye.t(40, 40, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, ol.M(10.0f), 0, ol.M(10.0f));
        addView(linearLayout, tye.q(0, -2, 1.0f, 23, 0, 0, 32, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = op8.m(linearLayout, textView, tye.t(-1, -2, 7, 0, 0, 0, 0), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        linearLayout.addView(m, tye.s(-1, -2, 7, 0.0f, 4.33f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2, tye.t(40, 40, 21, 12, 0, 12, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i;
        int i2;
        int i3;
        if (this.n) {
            i = xtb.q7;
        } else if (this.h) {
            i = xtb.n6;
        } else {
            i = xtb.G6;
        }
        stb stbVar = this.a;
        int v0 = xtb.v0(i, stbVar);
        int i4 = this.r;
        ImageView imageView = this.f;
        ImageView imageView2 = this.b;
        if (v0 != i4 || imageView2.getColorFilter() == null || imageView.getColorFilter() == null) {
            this.r = v0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView2.setColorFilter(new PorterDuffColorFilter(v0, mode));
            imageView.setColorFilter(new PorterDuffColorFilter(v0, mode));
        }
        if (this.n) {
            i2 = xtb.p7;
        } else if (this.h) {
            i2 = xtb.n6;
        } else {
            i2 = xtb.G6;
        }
        this.d.setTextColor(xtb.v0(i2, stbVar));
        if (this.n) {
            i3 = xtb.p7;
        } else if (this.h) {
            i3 = xtb.n6;
        } else {
            i3 = xtb.y6;
        }
        this.e.setTextColor(xtb.v0(i3, stbVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
