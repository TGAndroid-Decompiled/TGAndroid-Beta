package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ajc extends LinearLayout implements kvb {
    public final nvb a;
    public final ImageView b;
    public final LinearLayout c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public int r;

    public ajc(Context context, nvb nvbVar) {
        super(context);
        setOrientation(0);
        this.a = nvbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, n0f.t(40, 40, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, ul.M(10.0f), 0, ul.M(10.0f));
        addView(linearLayout, n0f.q(0, -2, 1.0f, 23, 0, 0, 32, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = er8.m(linearLayout, textView, n0f.t(-1, -2, 7, 0, 0, 0, 0), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        linearLayout.addView(m, n0f.s(-1, -2, 7, 0.0f, 4.33f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2, n0f.t(40, 40, 21, 12, 0, 12, 0));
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
            i = svb.q7;
        } else if (this.h) {
            i = svb.n6;
        } else {
            i = svb.G6;
        }
        nvb nvbVar = this.a;
        int w0 = svb.w0(i, nvbVar);
        int i4 = this.r;
        ImageView imageView = this.f;
        ImageView imageView2 = this.b;
        if (w0 != i4 || imageView2.getColorFilter() == null || imageView.getColorFilter() == null) {
            this.r = w0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView2.setColorFilter(new PorterDuffColorFilter(w0, mode));
            imageView.setColorFilter(new PorterDuffColorFilter(w0, mode));
        }
        if (this.n) {
            i2 = svb.p7;
        } else if (this.h) {
            i2 = svb.n6;
        } else {
            i2 = svb.G6;
        }
        this.d.setTextColor(svb.w0(i2, nvbVar));
        if (this.n) {
            i3 = svb.p7;
        } else if (this.h) {
            i3 = svb.n6;
        } else {
            i3 = svb.y6;
        }
        this.e.setTextColor(svb.w0(i3, nvbVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
