package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class cd2 extends FrameLayout implements h0c {
    public final k9a a;
    public final RadialProgressView b;
    public final k0c c;
    public final wja d;
    public float e;
    public int f;

    public cd2(Context context, k0c k0cVar) {
        super(context);
        int i;
        this.c = k0cVar;
        this.d = new wja(k0cVar);
        k9a k9aVar = new k9a(this, context);
        this.a = k9aVar;
        k9aVar.setWillNotDraw(false);
        addView(k9aVar, n6f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, k0cVar);
        this.b = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        if (p0c.g1(k0cVar)) {
            i = p0c.Ea;
        } else {
            i = p0c.Tc;
        }
        radialProgressView.setProgressColor(p0c.u0(i, k0cVar));
        k9aVar.addView(radialProgressView, n6f.e(32, 32, 17));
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
        k0c k0cVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (p0c.g1(k0cVar)) {
                i = p0c.Ea;
            } else {
                i = p0c.Tc;
            }
            radialProgressView.setProgressColor(p0c.u0(i, k0cVar));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
