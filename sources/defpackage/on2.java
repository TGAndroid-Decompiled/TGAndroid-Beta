package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;
public final class on2 extends FrameLayout {
    public final ex a;
    public kn2 b;
    public cqc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public on2(Activity activity, no4 no4Var) {
        super(activity);
        ex exVar = new ex(this, activity);
        this.a = exVar;
        exVar.setAdapter(new mn2(this, activity, no4Var, (byte) 0));
        exVar.setLayoutManager(new cc6(0, false));
        exVar.setClipToPadding(false);
        exVar.setVisibility(8);
        exVar.setWillNotDraw(false);
        exVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(exVar, n6f.c(56.0f, -1));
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
        ex exVar = this.a;
        if (z2) {
            exVar.setVisibility(0);
            float f2 = this.d;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new a02(this, (byte) 15));
            this.f.addListener(new a8((byte) 20, this, z));
            this.f.setInterpolator(a73.h);
            this.f.setDuration(340L);
            this.f.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.d = f;
        exVar.invalidate();
        if (!z) {
            i = 8;
        }
        exVar.setVisibility(i);
    }

    public void setOnLayoutClick(cqc cqcVar) {
        this.c = cqcVar;
    }

    public void setSelected(kn2 kn2Var) {
        this.b = kn2Var;
        bm.Z3(this.a);
    }
}
