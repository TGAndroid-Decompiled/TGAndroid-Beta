package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class gf2 extends FrameLayout implements w6c {
    public final xfa a;
    public final RadialProgressView b;
    public final z6c c;
    public final oqa d;
    public float e;
    public int f;

    public gf2(Context context, z6c z6cVar) {
        super(context);
        int i;
        this.c = z6cVar;
        this.d = new oqa(z6cVar);
        xfa xfaVar = new xfa(this, context);
        this.a = xfaVar;
        xfaVar.setWillNotDraw(false);
        addView(xfaVar, eff.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, z6cVar);
        this.b = radialProgressView;
        radialProgressView.setSize(cn.M(28.0f));
        if (d7c.h1(z6cVar)) {
            i = d7c.Ea;
        } else {
            i = d7c.Tc;
        }
        radialProgressView.setProgressColor(d7c.u0(i, z6cVar));
        xfaVar.addView(radialProgressView, eff.e(32, 32, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(44.0f), 1073741824));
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
        z6c z6cVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (d7c.h1(z6cVar)) {
                i = d7c.Ea;
            } else {
                i = d7c.Tc;
            }
            radialProgressView.setProgressColor(d7c.u0(i, z6cVar));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
