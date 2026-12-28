package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class jz4 extends cz4 {
    public final byte q0 = 0;
    public final Object r0;

    public jz4(int i, Context context, x73 x73Var, float f, String str) {
        super(i, context, x73Var, null, true, f, false, false);
        this.r0 = str;
    }

    @Override
    public final void a() {
        switch (this.q0) {
            case 1:
                xjb xjbVar = (xjb) this.r0;
                xjbVar.Q0.setTranslationY(xjbVar.n.getMeasuredHeight() - xjbVar.Q0.h());
                jib jibVar = xjbVar.u2;
                if (jibVar != null) {
                    jibVar.run();
                    xjbVar.u2 = null;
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
                if (((xjb) this.r0).j0 == 0 && z) {
                    nm.h3(new ghb(this, (byte) 3));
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
                    xjb xjbVar = (xjb) this.r0;
                    xjbVar.P0 = true;
                    xjbVar.d(false);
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
                xjb xjbVar = (xjb) this.r0;
                if (xjbVar.o2) {
                    float i = Utilities.i(1.0f - (f / (xjbVar.n.getMeasuredHeight() - xjbVar.Q0.h())), 1.0f, 0.0f);
                    xjbVar.r.b(nm.M(-32.0f) * i);
                    xjbVar.r.setAlpha(1.0f - (0.6f * i));
                    xjbVar.m0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public jz4(xjb xjbVar, int i, Context context, x73 x73Var, lu6 lu6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, x73Var, lu6Var, z, 1.39f, z2, z3);
        this.r0 = xjbVar;
    }
}
