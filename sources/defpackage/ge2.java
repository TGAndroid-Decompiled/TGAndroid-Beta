package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class ge2 extends FrameLayout implements c6c {
    public final gfa a;
    public final RadialProgressView b;
    public final f6c c;
    public final xpa d;
    public float e;
    public int f;

    public ge2(Context context, f6c f6cVar) {
        super(context);
        int i;
        this.c = f6cVar;
        this.d = new xpa(f6cVar);
        gfa gfaVar = new gfa(this, context);
        this.a = gfaVar;
        gfaVar.setWillNotDraw(false);
        addView(gfaVar, zdf.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, f6cVar);
        this.b = radialProgressView;
        radialProgressView.setSize(cm.M(28.0f));
        if (j6c.g1(f6cVar)) {
            i = j6c.Ea;
        } else {
            i = j6c.Tc;
        }
        radialProgressView.setProgressColor(j6c.u0(i, f6cVar));
        gfaVar.addView(radialProgressView, zdf.e(32, 32, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(44.0f), 1073741824));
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
        f6c f6cVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (j6c.g1(f6cVar)) {
                i = j6c.Ea;
            } else {
                i = j6c.Tc;
            }
            radialProgressView.setProgressColor(j6c.u0(i, f6cVar));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
