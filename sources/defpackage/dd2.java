package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class dd2 extends FrameLayout implements zxb {
    public final p7a a;
    public final RadialProgressView b;
    public final cyb c;
    public final aia d;
    public float e;
    public int f;

    public dd2(Context context, cyb cybVar) {
        super(context);
        int i;
        this.c = cybVar;
        this.d = new aia(cybVar);
        p7a p7aVar = new p7a(this, context);
        this.a = p7aVar;
        p7aVar.setWillNotDraw(false);
        addView(p7aVar, l3f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, cybVar);
        this.b = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        if (gyb.g1(cybVar)) {
            i = gyb.Ea;
        } else {
            i = gyb.Tc;
        }
        radialProgressView.setProgressColor(gyb.u0(i, cybVar));
        p7aVar.addView(radialProgressView, l3f.e(32, 32, 17));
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
        cyb cybVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (gyb.g1(cybVar)) {
                i = gyb.Ea;
            } else {
                i = gyb.Tc;
            }
            radialProgressView.setProgressColor(gyb.u0(i, cybVar));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
