package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class d44 extends FrameLayout implements kvb {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final w44 e;

    public d44(w44 w44Var, Context context) {
        super(context);
        this.e = w44Var;
        pwb pwbVar = qwb.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231221);
        int i = svb.Df;
        nvb nvbVar = w44Var.a2;
        qwb.s(imageView, i, nvbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, n0f.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        xg4.u(16.0f, 2131747886, 1, textView, null);
        qwb.X(textView, i, nvbVar);
        addView(textView, n0f.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, nvbVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(w44Var.y(svb.h6));
        addView(radialProgressView, n0f.e(-2, -2, 17));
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
        w44 w44Var = this.e;
        int measuredHeight = w44Var.i0.getMeasuredHeight();
        if (!this.d) {
            M = (int) (er8.E(8.0f, measuredHeight - w44Var.c1, 3) * 1.7f);
        } else {
            M = measuredHeight - ul.M(80.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.y(svb.h6));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
