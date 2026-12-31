package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class uw4 extends nw4 {
    public final byte q0 = 0;
    public final Object r0;

    public uw4(int i, Context context, j63 j63Var, float f, String str) {
        super(i, context, j63Var, null, true, f, false, false);
        this.r0 = str;
    }

    @Override
    public final void a() {
        switch (this.q0) {
            case 1:
                neb nebVar = (neb) this.r0;
                nebVar.Q0.setTranslationY(nebVar.n.getMeasuredHeight() - nebVar.Q0.h());
                zcb zcbVar = nebVar.u2;
                if (zcbVar != null) {
                    zcbVar.run();
                    nebVar.u2 = null;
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
                if (((neb) this.r0).j0 == 0 && z) {
                    pm.h3(new ocb(this, (byte) 2));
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
                    neb nebVar = (neb) this.r0;
                    nebVar.P0 = true;
                    nebVar.d(false);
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
                neb nebVar = (neb) this.r0;
                if (nebVar.o2) {
                    float i = Utilities.i(1.0f - (f / (nebVar.n.getMeasuredHeight() - nebVar.Q0.h())), 1.0f, 0.0f);
                    nebVar.r.b(pm.M(-32.0f) * i);
                    nebVar.r.setAlpha(1.0f - (0.6f * i));
                    nebVar.m0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public uw4(neb nebVar, int i, Context context, j63 j63Var, ur6 ur6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, j63Var, ur6Var, z, 1.39f, z2, z3);
        this.r0 = nebVar;
    }
}
