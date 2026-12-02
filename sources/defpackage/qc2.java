package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class qc2 extends FrameLayout implements ptb {
    public final eu a;
    public final RadialProgressView b;
    public final stb c;
    public float d;
    public int e;

    public qc2(Context context, stb stbVar) {
        super(context);
        int i;
        this.c = stbVar;
        eu euVar = new eu(this, context);
        this.a = euVar;
        euVar.setWillNotDraw(false);
        addView(euVar, tye.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, stbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(ol.M(28.0f));
        if (xtb.g1(stbVar)) {
            i = xtb.Ka;
        } else {
            i = xtb.Zc;
        }
        radialProgressView.setProgressColor(xtb.v0(i, stbVar));
        euVar.addView(radialProgressView, tye.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(44.0f), 1073741824));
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
        stb stbVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (xtb.g1(stbVar)) {
                i = xtb.Ka;
            } else {
                i = xtb.Zc;
            }
            radialProgressView.setProgressColor(xtb.v0(i, stbVar));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
