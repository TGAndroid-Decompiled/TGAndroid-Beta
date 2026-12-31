package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class kb2 extends FrameLayout implements tue {
    public final o2a a;
    public final RadialProgressView b;
    public final wue c;
    public final qca d;
    public float e;
    public int f;

    public kb2(Context context, wue wueVar) {
        super(context);
        int i;
        this.c = wueVar;
        this.d = new qca(wueVar);
        o2a o2aVar = new o2a(this, context);
        this.a = o2aVar;
        o2aVar.setWillNotDraw(false);
        addView(o2aVar, g2i.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, wueVar);
        this.b = radialProgressView;
        radialProgressView.setSize(pm.M(28.0f));
        if (ave.h1(wueVar)) {
            i = ave.Ea;
        } else {
            i = ave.Tc;
        }
        radialProgressView.setProgressColor(ave.u0(i, wueVar));
        o2aVar.addView(radialProgressView, g2i.e(32, 32, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(44.0f), 1073741824));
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
        wue wueVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (ave.h1(wueVar)) {
                i = ave.Ea;
            } else {
                i = ave.Tc;
            }
            radialProgressView.setProgressColor(ave.u0(i, wueVar));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
