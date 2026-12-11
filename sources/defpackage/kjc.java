package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class kjc extends LinearLayout implements bwb {
    public final ewb a;
    public final ImageView b;
    public final LinearLayout c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public int r;

    public kjc(Context context, ewb ewbVar) {
        super(context);
        setOrientation(0);
        this.a = ewbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, b1f.t(40, 40, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, am.M(10.0f), 0, am.M(10.0f));
        addView(linearLayout, b1f.q(0, -2, 1.0f, 23, 0, 0, 32, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = zr8.m(linearLayout, textView, b1f.t(-1, -2, 7, 0, 0, 0, 0), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        linearLayout.addView(m, b1f.s(-1, -2, 7, 0.0f, 4.33f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2, b1f.t(40, 40, 21, 12, 0, 12, 0));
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
            i = jwb.q7;
        } else if (this.h) {
            i = jwb.n6;
        } else {
            i = jwb.G6;
        }
        ewb ewbVar = this.a;
        int w0 = jwb.w0(i, ewbVar);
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
            i2 = jwb.p7;
        } else if (this.h) {
            i2 = jwb.n6;
        } else {
            i2 = jwb.G6;
        }
        this.d.setTextColor(jwb.w0(i2, ewbVar));
        if (this.n) {
            i3 = jwb.p7;
        } else if (this.h) {
            i3 = jwb.n6;
        } else {
            i3 = jwb.y6;
        }
        this.e.setTextColor(jwb.w0(i3, ewbVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
