package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;
public final class hm2 extends FrameLayout {
    public final gw a;
    public dm2 b;
    public phc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public hm2(Activity activity, pm4 pm4Var) {
        super(activity);
        gw gwVar = new gw(this, activity);
        this.a = gwVar;
        gwVar.setAdapter(new fm2(this, activity, pm4Var, (byte) 0));
        gwVar.setLayoutManager(new a86(0, false));
        gwVar.setClipToPadding(false);
        gwVar.setVisibility(8);
        gwVar.setWillNotDraw(false);
        gwVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(gwVar, rxe.c(56.0f, -1));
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
        gw gwVar = this.a;
        if (z2) {
            gwVar.setVisibility(0);
            float f2 = this.d;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new ts1(this, (byte) 16));
            this.f.addListener(new y7((byte) 21, this, z));
            this.f.setInterpolator(q53.h);
            this.f.setDuration(340L);
            this.f.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.d = f;
        gwVar.invalidate();
        if (!z) {
            i = 8;
        }
        gwVar.setVisibility(i);
    }

    public void setOnLayoutClick(phc phcVar) {
        this.c = phcVar;
    }

    public void setSelected(dm2 dm2Var) {
        this.b = dm2Var;
        gl.W3(this.a);
    }
}
