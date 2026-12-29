package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class kz4 extends dz4 {
    public final byte q0 = 0;
    public final Object r0;

    public kz4(int i, Context context, y73 y73Var, float f, String str) {
        super(i, context, y73Var, null, true, f, false, false);
        this.r0 = str;
    }

    @Override
    public final void a() {
        switch (this.q0) {
            case 1:
                rlb rlbVar = (rlb) this.r0;
                rlbVar.Q0.setTranslationY(rlbVar.n.getMeasuredHeight() - rlbVar.Q0.h());
                ekb ekbVar = rlbVar.u2;
                if (ekbVar != null) {
                    ekbVar.run();
                    rlbVar.u2 = null;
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
                if (((rlb) this.r0).j0 == 0 && z) {
                    nm.h3(new vib(this, (byte) 5));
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
                    rlb rlbVar = (rlb) this.r0;
                    rlbVar.P0 = true;
                    rlbVar.d(false);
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
                rlb rlbVar = (rlb) this.r0;
                if (rlbVar.o2) {
                    float i = Utilities.i(1.0f - (f / (rlbVar.n.getMeasuredHeight() - rlbVar.Q0.h())), 1.0f, 0.0f);
                    rlbVar.r.b(nm.M(-32.0f) * i);
                    rlbVar.r.setAlpha(1.0f - (0.6f * i));
                    rlbVar.m0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public kz4(rlb rlbVar, int i, Context context, y73 y73Var, rv6 rv6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, y73Var, rv6Var, z, 1.39f, z2, z3);
        this.r0 = rlbVar;
    }
}
