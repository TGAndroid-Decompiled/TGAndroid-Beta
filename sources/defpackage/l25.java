package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class l25 extends e25 {
    public final byte q0 = 0;
    public final Object r0;

    public l25(int i, Context context, y93 y93Var, float f, String str) {
        super(i, context, y93Var, null, true, f, false, false);
        this.r0 = str;
    }

    @Override
    public final void a() {
        switch (this.q0) {
            case 1:
                qtb qtbVar = (qtb) this.r0;
                qtbVar.Q0.setTranslationY(qtbVar.n.getMeasuredHeight() - qtbVar.Q0.h());
                bsb bsbVar = qtbVar.u2;
                if (bsbVar != null) {
                    bsbVar.run();
                    qtbVar.u2 = null;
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
                if (((qtb) this.r0).j0 == 0 && z) {
                    cm.f3(new ibb(this, (byte) 27));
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
                    qtb qtbVar = (qtb) this.r0;
                    qtbVar.P0 = true;
                    qtbVar.d(false);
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
                qtb qtbVar = (qtb) this.r0;
                if (qtbVar.o2) {
                    float i = Utilities.i(1.0f - (f / (qtbVar.n.getMeasuredHeight() - qtbVar.Q0.h())), 1.0f, 0.0f);
                    qtbVar.r.b(cm.M(-32.0f) * i);
                    qtbVar.r.setAlpha(1.0f - (0.6f * i));
                    qtbVar.m0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public l25(qtb qtbVar, int i, Context context, y93 y93Var, f07 f07Var, boolean z, boolean z2, boolean z3) {
        super(i, context, y93Var, f07Var, z, 1.39f, z2, z3);
        this.r0 = qtbVar;
    }
}
