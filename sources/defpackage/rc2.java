package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class rc2 extends FrameLayout implements tie {
    public final u6a a;
    public final RadialProgressView b;
    public final wie c;
    public final dha d;
    public float e;
    public int f;

    public rc2(Context context, wie wieVar) {
        super(context);
        int i;
        this.c = wieVar;
        this.d = new dha(wieVar);
        u6a u6aVar = new u6a(this, context);
        this.a = u6aVar;
        u6aVar.setWillNotDraw(false);
        addView(u6aVar, nqh.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, wieVar);
        this.b = radialProgressView;
        radialProgressView.setSize(nm.M(28.0f));
        if (aje.h1(wieVar)) {
            i = aje.Ea;
        } else {
            i = aje.Tc;
        }
        radialProgressView.setProgressColor(aje.u0(i, wieVar));
        u6aVar.addView(radialProgressView, nqh.e(32, 32, 17));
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
        wie wieVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (aje.h1(wieVar)) {
                i = aje.Ea;
            } else {
                i = aje.Tc;
            }
            radialProgressView.setProgressColor(aje.u0(i, wieVar));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
