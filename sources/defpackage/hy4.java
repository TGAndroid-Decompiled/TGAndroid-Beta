package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class hy4 extends ay4 {
    public final byte n0 = 0;
    public final Object o0;

    public hy4(int i, Context context, s83 s83Var, float f, String str) {
        super(i, context, s83Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override
    public final void a() {
        switch (this.n0) {
            case 1:
                ulb ulbVar = (ulb) this.o0;
                ulbVar.N0.setTranslationY(ulbVar.n.getMeasuredHeight() - ulbVar.N0.h());
                fkb fkbVar = ulbVar.r2;
                if (fkbVar != null) {
                    fkbVar.run();
                    ulbVar.r2 = null;
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void c(boolean z) {
        switch (this.n0) {
            case 1:
                if (((ulb) this.o0).g0 == 0 && z) {
                    bm.f3(new x8b(this, (byte) 21));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.n0) {
            case 1:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < h()) {
                    ulb ulbVar = (ulb) this.o0;
                    ulbVar.M0 = true;
                    ulbVar.d(false);
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final String getTitle() {
        switch (this.n0) {
            case 0:
                return (String) this.o0;
            default:
                return super.getTitle();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.n0) {
            case 1:
                super.setTranslationY(f);
                ulb ulbVar = (ulb) this.o0;
                if (ulbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (ulbVar.n.getMeasuredHeight() - ulbVar.N0.h())), 1.0f, 0.0f);
                    ulbVar.r.b(bm.M(-32.0f) * i);
                    ulbVar.r.setAlpha(1.0f - (0.6f * i));
                    ulbVar.j0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public hy4(ulb ulbVar, int i, Context context, s83 s83Var, iu6 iu6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, s83Var, iu6Var, z, 1.39f, z2, z3);
        this.o0 = ulbVar;
    }
}
