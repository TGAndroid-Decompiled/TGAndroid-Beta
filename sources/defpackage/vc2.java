package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class vc2 extends FrameLayout implements kvb {
    public final ku a;
    public final RadialProgressView b;
    public final nvb c;
    public float d;
    public int e;

    public vc2(Context context, nvb nvbVar) {
        super(context);
        int i;
        this.c = nvbVar;
        ku kuVar = new ku(this, context);
        this.a = kuVar;
        kuVar.setWillNotDraw(false);
        addView(kuVar, n0f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, nvbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(ul.M(28.0f));
        if (svb.i1(nvbVar)) {
            i = svb.Ka;
        } else {
            i = svb.Zc;
        }
        radialProgressView.setProgressColor(svb.w0(i, nvbVar));
        kuVar.addView(radialProgressView, n0f.e(32, 32, 17));
    }

    public final void a(float f, int i) {
        if (this.d != f) {
            invalidate();
        }
        this.d = f;
        this.e = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(44.0f), 1073741824));
    }

    public void setProgressVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        this.a.setVisibility(i);
    }

    @Override
    public final void updateColors() {
        int i;
        nvb nvbVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (svb.i1(nvbVar)) {
                i = svb.Ka;
            } else {
                i = svb.Zc;
            }
            radialProgressView.setProgressColor(svb.w0(i, nvbVar));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
