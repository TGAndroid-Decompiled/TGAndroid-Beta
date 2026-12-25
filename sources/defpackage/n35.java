package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class n35 extends g35 {
    public final byte q0 = 0;
    public final Object r0;

    public n35(int i, Context context, ab3 ab3Var, float f, String str) {
        super(i, context, ab3Var, null, true, f, false, false);
        this.r0 = str;
    }

    @Override
    public final void a() {
        switch (this.q0) {
            case 1:
                uub uubVar = (uub) this.r0;
                uubVar.Q0.setTranslationY(uubVar.n.getMeasuredHeight() - uubVar.Q0.h());
                gtb gtbVar = uubVar.u2;
                if (gtbVar != null) {
                    gtbVar.run();
                    uubVar.u2 = null;
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void c(boolean z) {
        switch (this.q0) {
            case 1:
                if (((uub) this.r0).j0 == 0 && z) {
                    cn.g3(new tsb(this, (byte) 2));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.q0) {
            case 1:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < h()) {
                    uub uubVar = (uub) this.r0;
                    uubVar.P0 = true;
                    uubVar.d(false);
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final String getTitle() {
        switch (this.q0) {
            case 0:
                return (String) this.r0;
            default:
                return super.getTitle();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.q0) {
            case 1:
                super.setTranslationY(f);
                uub uubVar = (uub) this.r0;
                if (uubVar.o2) {
                    float i = Utilities.i(1.0f - (f / (uubVar.n.getMeasuredHeight() - uubVar.Q0.h())), 1.0f, 0.0f);
                    uubVar.r.b(cn.M(-32.0f) * i);
                    uubVar.r.setAlpha(1.0f - (0.6f * i));
                    uubVar.m0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public n35(uub uubVar, int i, Context context, ab3 ab3Var, b17 b17Var, boolean z, boolean z2, boolean z3) {
        super(i, context, ab3Var, b17Var, z, 1.39f, z2, z3);
        this.r0 = uubVar;
    }
}
