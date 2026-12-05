package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class qc2 extends FrameLayout implements evb {
    public final fu a;
    public final RadialProgressView b;
    public final hvb c;
    public float d;
    public int e;

    public qc2(Context context, hvb hvbVar) {
        super(context);
        int i;
        this.c = hvbVar;
        fu fuVar = new fu(this, context);
        this.a = fuVar;
        fuVar.setWillNotDraw(false);
        addView(fuVar, j0f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, hvbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(pl.M(28.0f));
        if (lvb.g1(hvbVar)) {
            i = lvb.Ka;
        } else {
            i = lvb.Zc;
        }
        radialProgressView.setProgressColor(lvb.v0(i, hvbVar));
        fuVar.addView(radialProgressView, j0f.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(44.0f), 1073741824));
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
        hvb hvbVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (lvb.g1(hvbVar)) {
                i = lvb.Ka;
            } else {
                i = lvb.Zc;
            }
            radialProgressView.setProgressColor(lvb.v0(i, hvbVar));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
