package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;
public final class en2 extends FrameLayout {
    public final ex a;
    public an2 b;
    public glc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public en2(Activity activity, zn4 zn4Var) {
        super(activity);
        ex exVar = new ex(this, activity);
        this.a = exVar;
        exVar.setAdapter(new cn2(this, activity, zn4Var, (byte) 0));
        exVar.setLayoutManager(new ra6(0, false));
        exVar.setClipToPadding(false);
        exVar.setVisibility(8);
        exVar.setWillNotDraw(false);
        exVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(exVar, k1f.c(56.0f, -1));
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
            ofFloat.addUpdateListener(new eq1(this, (byte) 17));
            this.f.addListener(new a8((byte) 21, this, z));
            this.f.setInterpolator(t63.h);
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

    public void setOnLayoutClick(glc glcVar) {
        this.c = glcVar;
    }

    public void setSelected(an2 an2Var) {
        this.b = an2Var;
        bm.Y3(this.a);
    }
}
