package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class gc2 extends FrameLayout implements tqb {
    public final su a;
    public final RadialProgressView b;
    public final wqb c;
    public float d;
    public int e;

    public gc2(Context context, wqb wqbVar) {
        super(context);
        int i;
        this.c = wqbVar;
        su suVar = new su(this, context);
        this.a = suVar;
        suVar.setWillNotDraw(false);
        addView(suVar, dve.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, wqbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(hm.L(28.0f));
        if (brb.g1(wqbVar)) {
            i = brb.Ka;
        } else {
            i = brb.Zc;
        }
        radialProgressView.setProgressColor(brb.v0(i, wqbVar));
        suVar.addView(radialProgressView, dve.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(44.0f), 1073741824));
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
        wqb wqbVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (brb.g1(wqbVar)) {
                i = brb.Ka;
            } else {
                i = brb.Zc;
            }
            radialProgressView.setProgressColor(brb.v0(i, wqbVar));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
