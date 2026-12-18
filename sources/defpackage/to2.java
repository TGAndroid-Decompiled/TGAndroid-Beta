package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;
public final class to2 extends FrameLayout {
    public final gx a;
    public po2 b;
    public yvc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public to2(Activity activity, hs4 hs4Var) {
        super(activity);
        gx gxVar = new gx(this, activity);
        this.a = gxVar;
        gxVar.setAdapter(new ro2(this, activity, hs4Var, (byte) 0));
        gxVar.setLayoutManager(new ug6(0, false));
        gxVar.setClipToPadding(false);
        gxVar.setVisibility(8);
        gxVar.setWillNotDraw(false);
        gxVar.setOnItemClickListener(new t(this, (byte) 14));
        addView(gxVar, zdf.c(56.0f, -1));
    }

    public final void a(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.e == z) {
            return;
        }
        this.e = z;
        float f = 0.0f;
        int i = 0;
        gx gxVar = this.a;
        if (z2) {
            gxVar.setVisibility(0);
            float f2 = this.d;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new h12(this, (byte) 16));
            this.f.addListener(new a8((byte) 20, this, z));
            this.f.setInterpolator(i83.h);
            this.f.setDuration(340L);
            this.f.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.d = f;
        gxVar.invalidate();
        if (!z) {
            i = 8;
        }
        gxVar.setVisibility(i);
    }

    public void setOnLayoutClick(yvc yvcVar) {
        this.c = yvcVar;
    }

    public void setSelected(po2 po2Var) {
        this.b = po2Var;
        cm.Y3(this.a);
    }
}
