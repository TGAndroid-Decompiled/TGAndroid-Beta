package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class kb2 extends FrameLayout implements qrb {
    public final st a;
    public final RadialProgressView b;
    public final trb c;
    public float d;
    public int e;

    public kb2(Context context, trb trbVar) {
        super(context);
        int i;
        this.c = trbVar;
        st stVar = new st(this, context);
        this.a = stVar;
        stVar.setWillNotDraw(false);
        addView(stVar, rwe.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, trbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(hl.M(28.0f));
        if (xrb.g1(trbVar)) {
            i = xrb.Ka;
        } else {
            i = xrb.Zc;
        }
        radialProgressView.setProgressColor(xrb.v0(i, trbVar));
        stVar.addView(radialProgressView, rwe.e(32, 32, 17));
    }

    public final void a(float f, int i) {
        if (this.d != f) {
            invalidate();
        }
        this.d = f;
        this.e = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(44.0f), 1073741824));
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
        trb trbVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (xrb.g1(trbVar)) {
                i = xrb.Ka;
            } else {
                i = xrb.Zc;
            }
            radialProgressView.setProgressColor(xrb.v0(i, trbVar));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
