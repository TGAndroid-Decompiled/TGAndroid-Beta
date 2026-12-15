package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class dd2 extends FrameLayout implements vxb {
    public final m7a a;
    public final RadialProgressView b;
    public final yxb c;
    public final xha d;
    public float e;
    public int f;

    public dd2(Context context, yxb yxbVar) {
        super(context);
        int i;
        this.c = yxbVar;
        this.d = new xha(yxbVar);
        m7a m7aVar = new m7a(this, context);
        this.a = m7aVar;
        m7aVar.setWillNotDraw(false);
        addView(m7aVar, h3f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, yxbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        if (cyb.g1(yxbVar)) {
            i = cyb.Ea;
        } else {
            i = cyb.Tc;
        }
        radialProgressView.setProgressColor(cyb.u0(i, yxbVar));
        m7aVar.addView(radialProgressView, h3f.e(32, 32, 17));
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
        yxb yxbVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (cyb.g1(yxbVar)) {
                i = cyb.Ea;
            } else {
                i = cyb.Tc;
            }
            radialProgressView.setProgressColor(cyb.u0(i, yxbVar));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
