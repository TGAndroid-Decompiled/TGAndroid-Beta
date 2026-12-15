package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class dd2 extends FrameLayout implements xxb {
    public final n7a a;
    public final RadialProgressView b;
    public final ayb c;
    public final yha d;
    public float e;
    public int f;

    public dd2(Context context, ayb aybVar) {
        super(context);
        int i;
        this.c = aybVar;
        this.d = new yha(aybVar);
        n7a n7aVar = new n7a(this, context);
        this.a = n7aVar;
        n7aVar.setWillNotDraw(false);
        addView(n7aVar, j3f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, aybVar);
        this.b = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        if (eyb.g1(aybVar)) {
            i = eyb.Ea;
        } else {
            i = eyb.Tc;
        }
        radialProgressView.setProgressColor(eyb.u0(i, aybVar));
        n7aVar.addView(radialProgressView, j3f.e(32, 32, 17));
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
        ayb aybVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (eyb.g1(aybVar)) {
                i = eyb.Ea;
            } else {
                i = eyb.Tc;
            }
            radialProgressView.setProgressColor(eyb.u0(i, aybVar));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
