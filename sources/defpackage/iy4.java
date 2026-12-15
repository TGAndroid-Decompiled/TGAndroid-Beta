package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class iy4 extends by4 {
    public final byte n0 = 0;
    public final Object o0;

    public iy4(int i, Context context, s83 s83Var, float f, String str) {
        super(i, context, s83Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override
    public final void a() {
        switch (this.n0) {
            case 1:
                xlb xlbVar = (xlb) this.o0;
                xlbVar.N0.setTranslationY(xlbVar.n.getMeasuredHeight() - xlbVar.N0.h());
                ikb ikbVar = xlbVar.r2;
                if (ikbVar != null) {
                    ikbVar.run();
                    xlbVar.r2 = null;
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
                if (((xlb) this.o0).g0 == 0 && z) {
                    bm.f3(new y8b(this, (byte) 21));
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
                    xlb xlbVar = (xlb) this.o0;
                    xlbVar.M0 = true;
                    xlbVar.d(false);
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
                xlb xlbVar = (xlb) this.o0;
                if (xlbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (xlbVar.n.getMeasuredHeight() - xlbVar.N0.h())), 1.0f, 0.0f);
                    xlbVar.r.b(bm.M(-32.0f) * i);
                    xlbVar.r.setAlpha(1.0f - (0.6f * i));
                    xlbVar.j0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public iy4(xlb xlbVar, int i, Context context, s83 s83Var, ju6 ju6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, s83Var, ju6Var, z, 1.39f, z2, z3);
        this.o0 = xlbVar;
    }
}
