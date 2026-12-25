package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;
public final class tp2 extends FrameLayout {
    public final hy a;
    public pp2 b;
    public cxc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public tp2(Activity activity, lt4 lt4Var) {
        super(activity);
        hy hyVar = new hy(this, activity);
        this.a = hyVar;
        hyVar.setAdapter(new rp2(this, activity, lt4Var, (byte) 0));
        hyVar.setLayoutManager(new bi6(0, false));
        hyVar.setClipToPadding(false);
        hyVar.setVisibility(8);
        hyVar.setWillNotDraw(false);
        hyVar.setOnItemClickListener(new t(this, (byte) 15));
        addView(hyVar, eff.c(56.0f, -1));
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
        hy hyVar = this.a;
        if (z2) {
            hyVar.setVisibility(0);
            float f2 = this.d;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new av1(this, (byte) 17));
            this.f.addListener(new a8((byte) 20, this, z));
            this.f.setInterpolator(k93.h);
            this.f.setDuration(340L);
            this.f.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.d = f;
        hyVar.invalidate();
        if (!z) {
            i = 8;
        }
        hyVar.setVisibility(i);
    }

    public void setOnLayoutClick(cxc cxcVar) {
        this.c = cxcVar;
    }

    public void setSelected(pp2 pp2Var) {
        this.b = pp2Var;
        cn.Z3(this.a);
    }
}
