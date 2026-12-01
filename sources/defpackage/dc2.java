package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class dc2 extends FrameLayout implements vsb {
    public final rt a;
    public final RadialProgressView b;
    public final ysb c;
    public float d;
    public int e;

    public dc2(Context context, ysb ysbVar) {
        super(context);
        int i;
        this.c = ysbVar;
        rt rtVar = new rt(this, context);
        this.a = rtVar;
        rtVar.setWillNotDraw(false);
        addView(rtVar, uxe.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, ysbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(gl.M(28.0f));
        if (ctb.g1(ysbVar)) {
            i = ctb.Ka;
        } else {
            i = ctb.Zc;
        }
        radialProgressView.setProgressColor(ctb.v0(i, ysbVar));
        rtVar.addView(radialProgressView, uxe.e(32, 32, 17));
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
        ysb ysbVar = this.c;
        try {
            RadialProgressView radialProgressView = this.b;
            if (ctb.g1(ysbVar)) {
                i = ctb.Ka;
            } else {
                i = ctb.Zc;
            }
            radialProgressView.setProgressColor(ctb.v0(i, ysbVar));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
