package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class hf2 extends FrameLayout implements e8c {
    public final wga a;
    public final RadialProgressView b;
    public final h8c c;
    public final ora d;
    public float e;
    public int f;

    public hf2(Context context, h8c h8cVar) {
        super(context);
        int i;
        this.c = h8cVar;
        this.d = new ora(h8cVar);
        wga wgaVar = new wga(this, context);
        this.a = wgaVar;
        wgaVar.setWillNotDraw(false);
        addView(wgaVar, mgf.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, h8cVar);
        this.b = radialProgressView;
        radialProgressView.setSize(cn.M(28.0f));
        if (l8c.h1(h8cVar)) {
            i = l8c.Ea;
        } else {
            i = l8c.Tc;
        }
        radialProgressView.setProgressColor(l8c.u0(i, h8cVar));
        wgaVar.addView(radialProgressView, mgf.e(32, 32, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(44.0f), 1073741824));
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
        h8c h8cVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (l8c.h1(h8cVar)) {
                i = l8c.Ea;
            } else {
                i = l8c.Tc;
            }
            radialProgressView.setProgressColor(l8c.u0(i, h8cVar));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
