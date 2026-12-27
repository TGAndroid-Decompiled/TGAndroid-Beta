package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;
public final class np2 extends FrameLayout {
    public final fy a;
    public jp2 b;
    public qhe c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public np2(Activity activity, gt4 gt4Var) {
        super(activity);
        fy fyVar = new fy(this, activity);
        this.a = fyVar;
        fyVar.setAdapter(new lp2(this, activity, gt4Var, (byte) 0));
        fyVar.setLayoutManager(new xh6(0, false));
        fyVar.setClipToPadding(false);
        fyVar.setVisibility(8);
        fyVar.setWillNotDraw(false);
        fyVar.setOnItemClickListener(new t(this, (byte) 15));
        addView(fyVar, tzg.c(56.0f, -1));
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
        fy fyVar = this.a;
        if (z2) {
            fyVar.setVisibility(0);
            float f2 = this.d;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new vu1(this, (byte) 17));
            this.f.addListener(new a8((byte) 20, this, z));
            this.f.setInterpolator(d93.h);
            this.f.setDuration(340L);
            this.f.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.d = f;
        fyVar.invalidate();
        if (!z) {
            i = 8;
        }
        fyVar.setVisibility(i);
    }

    public void setOnLayoutClick(qhe qheVar) {
        this.c = qheVar;
    }

    public void setSelected(jp2 jp2Var) {
        this.b = jp2Var;
        an.a4(this.a);
    }
}
