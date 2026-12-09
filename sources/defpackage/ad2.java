package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class ad2 extends FrameLayout implements fwb {
    public final pu a;
    public final RadialProgressView b;
    public final iwb c;
    public float d;
    public int e;

    public ad2(Context context, iwb iwbVar) {
        super(context);
        int i;
        this.c = iwbVar;
        pu puVar = new pu(this, context);
        this.a = puVar;
        puVar.setWillNotDraw(false);
        addView(puVar, k1f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, iwbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        if (nwb.i1(iwbVar)) {
            i = nwb.Ka;
        } else {
            i = nwb.Zc;
        }
        radialProgressView.setProgressColor(nwb.w0(i, iwbVar));
        puVar.addView(radialProgressView, k1f.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), 1073741824));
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
        iwb iwbVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (nwb.i1(iwbVar)) {
                i = nwb.Ka;
            } else {
                i = nwb.Zc;
            }
            radialProgressView.setProgressColor(nwb.w0(i, iwbVar));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
