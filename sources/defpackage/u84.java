package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class u84 extends FrameLayout implements w6c {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final n94 e;

    public u84(n94 n94Var, Context context) {
        super(context);
        this.e = n94Var;
        e8c e8cVar = f8c.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231224);
        int i = d7c.xf;
        z6c z6cVar = n94Var.d2;
        f8c.s(imageView, i, z6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, eff.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        pl4.u(16.0f, 2131747776, 1, textView, null);
        f8c.X(textView, i, z6cVar);
        addView(textView, eff.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, z6cVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(n94Var.y(d7c.b6));
        addView(radialProgressView, eff.e(-2, -2, 17));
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
        n94 n94Var = this.e;
        int measuredHeight = n94Var.l0.getMeasuredHeight();
        if (!this.d) {
            M = (int) (k09.E(8.0f, measuredHeight - n94Var.f1, 3) * 1.7f);
        } else {
            M = measuredHeight - cn.M(80.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.y(d7c.b6));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
