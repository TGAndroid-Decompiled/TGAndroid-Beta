package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class sfe extends LinearLayout implements hrd {
    public final krd a;
    public final ImageView b;
    public final LinearLayout c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public int r;

    public sfe(Context context, krd krdVar) {
        super(context);
        setOrientation(0);
        this.a = krdVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, tzg.t(40, 40, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, an.M(10.0f), 0, an.M(10.0f));
        addView(linearLayout, tzg.q(0, -2, 1.0f, 23, 0, 0, 32, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = de9.l(linearLayout, textView, tzg.t(-1, -2, 7, 0, 0, 0, 0), context);
        this.e = l;
        l.setTextSize(1, 13.0f);
        linearLayout.addView(l, tzg.s(-1, -2, 7, 0.0f, 4.33f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2, tzg.t(40, 40, 21, 12, 0, 12, 0));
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
            i = ord.k7;
        } else if (this.h) {
            i = ord.h6;
        } else {
            i = ord.A6;
        }
        krd krdVar = this.a;
        int u0 = ord.u0(i, krdVar);
        int i4 = this.r;
        ImageView imageView = this.f;
        ImageView imageView2 = this.b;
        if (u0 != i4 || imageView2.getColorFilter() == null || imageView.getColorFilter() == null) {
            this.r = u0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView2.setColorFilter(new PorterDuffColorFilter(u0, mode));
            imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        }
        if (this.n) {
            i2 = ord.j7;
        } else if (this.h) {
            i2 = ord.h6;
        } else {
            i2 = ord.A6;
        }
        this.d.setTextColor(ord.u0(i2, krdVar));
        if (this.n) {
            i3 = ord.j7;
        } else if (this.h) {
            i3 = ord.h6;
        } else {
            i3 = ord.s6;
        }
        this.e.setTextColor(ord.u0(i3, krdVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
