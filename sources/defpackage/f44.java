package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class f44 extends FrameLayout implements bwb {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final y44 e;

    public f44(y44 y44Var, Context context) {
        super(context);
        this.e = y44Var;
        gxb gxbVar = hxb.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231221);
        int i = jwb.Df;
        ewb ewbVar = y44Var.a2;
        hxb.s(imageView, i, ewbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, b1f.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        ah4.u(16.0f, 2131747869, 1, textView, null);
        hxb.X(textView, i, ewbVar);
        addView(textView, b1f.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, ewbVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(y44Var.y(jwb.h6));
        addView(radialProgressView, b1f.e(-2, -2, 17));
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
        y44 y44Var = this.e;
        int measuredHeight = y44Var.i0.getMeasuredHeight();
        if (!this.d) {
            M = (int) (zr8.E(8.0f, measuredHeight - y44Var.c1, 3) * 1.7f);
        } else {
            M = measuredHeight - am.M(80.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.y(jwb.h6));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
