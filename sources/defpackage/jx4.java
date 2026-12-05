package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class jx4 extends cx4 {
    public final byte n0 = 0;
    public final Object o0;

    public jx4(int i, Context context, w73 w73Var, float f, String str) {
        super(i, context, w73Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override
    public final void a() {
        switch (this.n0) {
            case 1:
                bjb bjbVar = (bjb) this.o0;
                bjbVar.N0.setTranslationY(bjbVar.n.getMeasuredHeight() - bjbVar.N0.h());
                mhb mhbVar = bjbVar.r2;
                if (mhbVar != null) {
                    mhbVar.run();
                    bjbVar.r2 = null;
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
                if (((bjb) this.o0).g0 == 0 && z) {
                    pl.e3(new icb(this, (byte) 14));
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
                    bjb bjbVar = (bjb) this.o0;
                    bjbVar.M0 = true;
                    bjbVar.d(false);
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
                bjb bjbVar = (bjb) this.o0;
                if (bjbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (bjbVar.n.getMeasuredHeight() - bjbVar.N0.h())), 1.0f, 0.0f);
                    bjbVar.r.b(pl.M(-32.0f) * i);
                    bjbVar.r.setAlpha(1.0f - (0.6f * i));
                    bjbVar.j0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public jx4(bjb bjbVar, int i, Context context, w73 w73Var, ms6 ms6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, w73Var, ms6Var, z, 1.39f, z2, z3);
        this.o0 = bjbVar;
    }
}
