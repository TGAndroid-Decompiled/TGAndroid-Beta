package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class jb2 extends FrameLayout implements hqb {
    public final st a;
    public final RadialProgressView b;
    public final kqb c;
    public float d;
    public int e;

    public jb2(Context context, kqb kqbVar) {
        super(context);
        int i;
        this.c = kqbVar;
        st stVar = new st(this, context);
        this.a = stVar;
        stVar.setWillNotDraw(false);
        addView(stVar, que.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, kqbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(gl.M(28.0f));
        if (pqb.g1(kqbVar)) {
            i = pqb.Ka;
        } else {
            i = pqb.Zc;
        }
        radialProgressView.setProgressColor(pqb.v0(i, kqbVar));
        stVar.addView(radialProgressView, que.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), 1073741824));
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
        kqb kqbVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (pqb.g1(kqbVar)) {
                i = pqb.Ka;
            } else {
                i = pqb.Zc;
            }
            radialProgressView.setProgressColor(pqb.v0(i, kqbVar));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
