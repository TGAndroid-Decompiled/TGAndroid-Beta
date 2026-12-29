package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class sc2 extends FrameLayout implements rle {
    public final p8a a;
    public final RadialProgressView b;
    public final ule c;
    public final xia d;
    public float e;
    public int f;

    public sc2(Context context, ule uleVar) {
        super(context);
        int i;
        this.c = uleVar;
        this.d = new xia(uleVar);
        p8a p8aVar = new p8a(this, context);
        this.a = p8aVar;
        p8aVar.setWillNotDraw(false);
        addView(p8aVar, euh.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, uleVar);
        this.b = radialProgressView;
        radialProgressView.setSize(nm.M(28.0f));
        if (yle.h1(uleVar)) {
            i = yle.Ea;
        } else {
            i = yle.Tc;
        }
        radialProgressView.setProgressColor(yle.u0(i, uleVar));
        p8aVar.addView(radialProgressView, euh.e(32, 32, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(44.0f), 1073741824));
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
        ule uleVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (yle.h1(uleVar)) {
                i = yle.Ea;
            } else {
                i = yle.Tc;
            }
            radialProgressView.setProgressColor(yle.u0(i, uleVar));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
