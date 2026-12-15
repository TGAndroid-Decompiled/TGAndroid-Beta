package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class fy4 extends yx4 {
    public final byte n0 = 0;
    public final Object o0;

    public fy4(int i, Context context, s83 s83Var, float f, String str) {
        super(i, context, s83Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override
    public final void a() {
        switch (this.n0) {
            case 1:
                nlb nlbVar = (nlb) this.o0;
                nlbVar.N0.setTranslationY(nlbVar.n.getMeasuredHeight() - nlbVar.N0.h());
                yjb yjbVar = nlbVar.r2;
                if (yjbVar != null) {
                    yjbVar.run();
                    nlbVar.r2 = null;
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
                if (((nlb) this.o0).g0 == 0 && z) {
                    bm.f3(new u8b(this, (byte) 21));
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
                    nlb nlbVar = (nlb) this.o0;
                    nlbVar.M0 = true;
                    nlbVar.d(false);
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
                nlb nlbVar = (nlb) this.o0;
                if (nlbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (nlbVar.n.getMeasuredHeight() - nlbVar.N0.h())), 1.0f, 0.0f);
                    nlbVar.r.b(bm.M(-32.0f) * i);
                    nlbVar.r.setAlpha(1.0f - (0.6f * i));
                    nlbVar.j0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public fy4(nlb nlbVar, int i, Context context, s83 s83Var, gu6 gu6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, s83Var, gu6Var, z, 1.39f, z2, z3);
        this.o0 = nlbVar;
    }
}
