package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class rx4 extends kx4 {
    public final byte n0 = 0;
    public final Object o0;

    public rx4(int i, Context context, e83 e83Var, float f, String str) {
        super(i, context, e83Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override
    public final void a() {
        switch (this.n0) {
            case 1:
                bkb bkbVar = (bkb) this.o0;
                bkbVar.N0.setTranslationY(bkbVar.n.getMeasuredHeight() - bkbVar.N0.h());
                lib libVar = bkbVar.r2;
                if (libVar != null) {
                    libVar.run();
                    bkbVar.r2 = null;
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
                if (((bkb) this.o0).g0 == 0 && z) {
                    am.f3(new lab(this, (byte) 18));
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
                    bkb bkbVar = (bkb) this.o0;
                    bkbVar.M0 = true;
                    bkbVar.d(false);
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
                bkb bkbVar = (bkb) this.o0;
                if (bkbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (bkbVar.n.getMeasuredHeight() - bkbVar.N0.h())), 1.0f, 0.0f);
                    bkbVar.r.b(am.M(-32.0f) * i);
                    bkbVar.r.setAlpha(1.0f - (0.6f * i));
                    bkbVar.j0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public rx4(bkb bkbVar, int i, Context context, e83 e83Var, lt6 lt6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, e83Var, lt6Var, z, 1.39f, z2, z3);
        this.o0 = bkbVar;
    }
}
