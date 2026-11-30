package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;
public final class ol2 extends FrameLayout {
    public final hw a;
    public kl2 b;
    public ngc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public ol2(Activity activity, sl4 sl4Var) {
        super(activity);
        hw hwVar = new hw(this, activity);
        this.a = hwVar;
        hwVar.setAdapter(new ml2(this, activity, sl4Var, (byte) 0));
        hwVar.setLayoutManager(new e76(0, false));
        hwVar.setClipToPadding(false);
        hwVar.setVisibility(8);
        hwVar.setWillNotDraw(false);
        hwVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(hwVar, rwe.c(56.0f, -1));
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
        hw hwVar = this.a;
        if (z2) {
            hwVar.setVisibility(0);
            float f2 = this.d;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new dz1(this, (byte) 13));
            this.f.addListener(new y7((byte) 21, this, z));
            this.f.setInterpolator(v43.h);
            this.f.setDuration(340L);
            this.f.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.d = f;
        hwVar.invalidate();
        if (!z) {
            i = 8;
        }
        hwVar.setVisibility(i);
    }

    public void setOnLayoutClick(ngc ngcVar) {
        this.c = ngcVar;
    }

    public void setSelected(kl2 kl2Var) {
        this.b = kl2Var;
        hl.W3(this.a);
    }
}
