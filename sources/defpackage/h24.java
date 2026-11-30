package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class h24 extends FrameLayout implements qrb {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final a34 e;

    public h24(a34 a34Var, Context context) {
        super(context);
        this.e = a34Var;
        usb usbVar = vsb.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231221);
        int i = xrb.Df;
        trb trbVar = a34Var.a2;
        vsb.s(imageView, i, trbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, rwe.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        se4.v(16.0f, 2131747930, 1, textView, null);
        vsb.X(textView, i, trbVar);
        addView(textView, rwe.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, trbVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(a34Var.x(xrb.h6));
        addView(radialProgressView, rwe.e(-2, -2, 17));
    }

    public final void a(boolean z) {
        int i;
        int i2;
        if (this.d != z) {
            this.d = z;
            int i3 = 0;
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            this.a.setVisibility(i);
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            this.b.setVisibility(i2);
            if (!z) {
                i3 = 8;
            }
            this.c.setVisibility(i3);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        a34 a34Var = this.e;
        int measuredHeight = a34Var.i0.getMeasuredHeight();
        if (!this.d) {
            M = (int) (tn8.D(8.0f, measuredHeight - a34Var.c1, 3) * 1.7f);
        } else {
            M = measuredHeight - hl.M(80.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.x(xrb.h6));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
