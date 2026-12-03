package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class rc2 extends FrameLayout implements ptb {
    public final fu a;
    public final RadialProgressView b;
    public final stb c;
    public float d;
    public int e;

    public rc2(Context context, stb stbVar) {
        super(context);
        int i;
        this.c = stbVar;
        fu fuVar = new fu(this, context);
        this.a = fuVar;
        fuVar.setWillNotDraw(false);
        addView(fuVar, sye.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, stbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(pl.M(28.0f));
        if (wtb.g1(stbVar)) {
            i = wtb.Ka;
        } else {
            i = wtb.Zc;
        }
        radialProgressView.setProgressColor(wtb.v0(i, stbVar));
        fuVar.addView(radialProgressView, sye.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(44.0f), 1073741824));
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
            if (wtb.g1(stbVar)) {
                i = wtb.Ka;
            } else {
                i = wtb.Zc;
            }
            radialProgressView.setProgressColor(wtb.v0(i, stbVar));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
