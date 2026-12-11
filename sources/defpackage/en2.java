package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;
public final class en2 extends FrameLayout {
    public final dx a;
    public an2 b;
    public xkc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public en2(Activity activity, yn4 yn4Var) {
        super(activity);
        dx dxVar = new dx(this, activity);
        this.a = dxVar;
        dxVar.setAdapter(new cn2(this, activity, yn4Var, (byte) 0));
        dxVar.setLayoutManager(new pa6(0, false));
        dxVar.setClipToPadding(false);
        dxVar.setVisibility(8);
        dxVar.setWillNotDraw(false);
        dxVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(dxVar, b1f.c(56.0f, -1));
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
        dx dxVar = this.a;
        if (z2) {
            dxVar.setVisibility(0);
            float f2 = this.d;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new h02(this, (byte) 15));
            this.f.addListener(new a8((byte) 21, this, z));
            this.f.setInterpolator(r63.h);
            this.f.setDuration(340L);
            this.f.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.d = f;
        dxVar.invalidate();
        if (!z) {
            i = 8;
        }
        dxVar.setVisibility(i);
    }

    public void setOnLayoutClick(xkc xkcVar) {
        this.c = xkcVar;
    }

    public void setSelected(an2 an2Var) {
        this.b = an2Var;
        am.Y3(this.a);
    }
}
