package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class tx4 extends mx4 {
    public final byte n0 = 0;
    public final Object o0;

    public tx4(int i, Context context, g83 g83Var, float f, String str) {
        super(i, context, g83Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override
    public final void a() {
        switch (this.n0) {
            case 1:
                gkb gkbVar = (gkb) this.o0;
                gkbVar.N0.setTranslationY(gkbVar.n.getMeasuredHeight() - gkbVar.N0.h());
                sib sibVar = gkbVar.r2;
                if (sibVar != null) {
                    sibVar.run();
                    gkbVar.r2 = null;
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
                if (((gkb) this.o0).g0 == 0 && z) {
                    bm.f3(new n7b(this, (byte) 20));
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
                    gkb gkbVar = (gkb) this.o0;
                    gkbVar.M0 = true;
                    gkbVar.d(false);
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
                gkb gkbVar = (gkb) this.o0;
                if (gkbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (gkbVar.n.getMeasuredHeight() - gkbVar.N0.h())), 1.0f, 0.0f);
                    gkbVar.r.b(bm.M(-32.0f) * i);
                    gkbVar.r.setAlpha(1.0f - (0.6f * i));
                    gkbVar.j0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public tx4(gkb gkbVar, int i, Context context, g83 g83Var, xt6 xt6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, g83Var, xt6Var, z, 1.39f, z2, z3);
        this.o0 = gkbVar;
    }
}
