package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class dd2 extends FrameLayout implements oxb {
    public final j7a a;
    public final RadialProgressView b;
    public final rxb c;
    public final uha d;
    public float e;
    public int f;

    public dd2(Context context, rxb rxbVar) {
        super(context);
        int i;
        this.c = rxbVar;
        this.d = new uha(rxbVar);
        j7a j7aVar = new j7a(this, context);
        this.a = j7aVar;
        j7aVar.setWillNotDraw(false);
        addView(j7aVar, x2f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, rxbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        if (vxb.g1(rxbVar)) {
            i = vxb.Ea;
        } else {
            i = vxb.Tc;
        }
        radialProgressView.setProgressColor(vxb.u0(i, rxbVar));
        j7aVar.addView(radialProgressView, x2f.e(32, 32, 17));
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
        rxb rxbVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (vxb.g1(rxbVar)) {
                i = vxb.Ea;
            } else {
                i = vxb.Tc;
            }
            radialProgressView.setProgressColor(vxb.u0(i, rxbVar));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
