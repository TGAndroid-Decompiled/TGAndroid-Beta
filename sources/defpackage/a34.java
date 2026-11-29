package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class a34 extends FrameLayout implements tqb {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final t34 e;

    public a34(t34 t34Var, Context context) {
        super(context);
        this.e = t34Var;
        zrb zrbVar = asb.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231219);
        int i = brb.Df;
        wqb wqbVar = t34Var.a2;
        asb.s(imageView, i, wqbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, dve.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        te4.u(16.0f, 2131747906, 1, textView, null);
        asb.X(textView, i, wqbVar);
        addView(textView, dve.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, wqbVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(t34Var.x(brb.h6));
        addView(radialProgressView, dve.e(-2, -2, 17));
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
        int L;
        t34 t34Var = this.e;
        int measuredHeight = t34Var.i0.getMeasuredHeight();
        if (!this.d) {
            L = (int) (um8.D(8.0f, measuredHeight - t34Var.c1, 3) * 1.7f);
        } else {
            L = measuredHeight - hm.L(80.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(L, 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.x(brb.h6));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
