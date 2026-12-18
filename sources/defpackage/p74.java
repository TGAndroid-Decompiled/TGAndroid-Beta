package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class p74 extends FrameLayout implements c6c {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final i84 e;

    public p74(i84 i84Var, Context context) {
        super(context);
        this.e = i84Var;
        l7c l7cVar = m7c.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231223);
        int i = j6c.xf;
        f6c f6cVar = i84Var.d2;
        m7c.s(imageView, i, f6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, zdf.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        nk4.u(16.0f, 2131747817, 1, textView, null);
        m7c.X(textView, i, f6cVar);
        addView(textView, zdf.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, f6cVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(i84Var.x(j6c.b6));
        addView(radialProgressView, zdf.e(-2, -2, 17));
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
        i84 i84Var = this.e;
        int measuredHeight = i84Var.l0.getMeasuredHeight();
        if (!this.d) {
            M = (int) (wz8.E(8.0f, measuredHeight - i84Var.f1, 3) * 1.7f);
        } else {
            M = measuredHeight - cm.M(80.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.x(j6c.b6));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
