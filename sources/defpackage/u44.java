package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class u44 extends FrameLayout implements h0c {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final n54 e;

    public u44(n54 n54Var, Context context) {
        super(context);
        this.e = n54Var;
        q1c q1cVar = r1c.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231223);
        int i = p0c.xf;
        k0c k0cVar = n54Var.a2;
        r1c.s(imageView, i, k0cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, n6f.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        ho4.u(16.0f, 2131747804, 1, textView, null);
        r1c.X(textView, i, k0cVar);
        addView(textView, n6f.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, k0cVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(n54Var.x(p0c.b6));
        addView(radialProgressView, n6f.e(-2, -2, 17));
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
        n54 n54Var = this.e;
        int measuredHeight = n54Var.i0.getMeasuredHeight();
        if (!this.d) {
            M = (int) (vu8.E(8.0f, measuredHeight - n54Var.c1, 3) * 1.7f);
        } else {
            M = measuredHeight - bm.M(80.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.x(p0c.b6));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
