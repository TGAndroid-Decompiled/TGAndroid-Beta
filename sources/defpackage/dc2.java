package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class dc2 extends FrameLayout implements xsb {
    public final rt a;
    public final RadialProgressView b;
    public final atb c;
    public float d;
    public int e;

    public dc2(Context context, atb atbVar) {
        super(context);
        int i;
        this.c = atbVar;
        rt rtVar = new rt(this, context);
        this.a = rtVar;
        rtVar.setWillNotDraw(false);
        addView(rtVar, vxe.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, atbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(gl.M(28.0f));
        if (etb.g1(atbVar)) {
            i = etb.Ka;
        } else {
            i = etb.Zc;
        }
        radialProgressView.setProgressColor(etb.v0(i, atbVar));
        rtVar.addView(radialProgressView, vxe.e(32, 32, 17));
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
        atb atbVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (etb.g1(atbVar)) {
                i = etb.Ka;
            } else {
                i = etb.Zc;
            }
            radialProgressView.setProgressColor(etb.v0(i, atbVar));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
