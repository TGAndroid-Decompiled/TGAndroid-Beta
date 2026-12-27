package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class q84 extends FrameLayout implements hrd {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final j94 e;

    public q84(j94 j94Var, Context context) {
        super(context);
        this.e = j94Var;
        psd psdVar = qsd.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231224);
        int i = ord.xf;
        krd krdVar = j94Var.d2;
        qsd.s(imageView, i, krdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tzg.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        kl4.u(16.0f, 2131747776, 1, textView, null);
        qsd.X(textView, i, krdVar);
        addView(textView, tzg.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, krdVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(j94Var.x(ord.b6));
        addView(radialProgressView, tzg.e(-2, -2, 17));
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
        j94 j94Var = this.e;
        int measuredHeight = j94Var.l0.getMeasuredHeight();
        if (!this.d) {
            M = (int) (g19.E(8.0f, measuredHeight - j94Var.f1, 3) * 1.7f);
        } else {
            M = measuredHeight - an.M(80.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.x(ord.b6));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
