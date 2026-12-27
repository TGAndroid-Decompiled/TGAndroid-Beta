package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class k35 extends c35 {
    public final byte q0 = 0;
    public final Object r0;

    public k35(int i, Context context, ua3 ua3Var, float f, String str) {
        super(i, context, ua3Var, null, true, f, false, false);
        this.r0 = str;
    }

    @Override
    public final void a() {
        switch (this.q0) {
            case 1:
                lvb lvbVar = (lvb) this.r0;
                lvbVar.Q0.setTranslationY(lvbVar.n.getMeasuredHeight() - lvbVar.Q0.h());
                wtb wtbVar = lvbVar.u2;
                if (wtbVar != null) {
                    wtbVar.run();
                    lvbVar.u2 = null;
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
                if (((lvb) this.r0).j0 == 0 && z) {
                    an.h3(new oub(this, (byte) 0));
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
                    lvb lvbVar = (lvb) this.r0;
                    lvbVar.P0 = true;
                    lvbVar.d(false);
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
                lvb lvbVar = (lvb) this.r0;
                if (lvbVar.o2) {
                    float i = Utilities.i(1.0f - (f / (lvbVar.n.getMeasuredHeight() - lvbVar.Q0.h())), 1.0f, 0.0f);
                    lvbVar.r.b(an.M(-32.0f) * i);
                    lvbVar.r.setAlpha(1.0f - (0.6f * i));
                    lvbVar.m0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public k35(lvb lvbVar, int i, Context context, ua3 ua3Var, j17 j17Var, boolean z, boolean z2, boolean z3) {
        super(i, context, ua3Var, j17Var, z, 1.39f, z2, z3);
        this.r0 = lvbVar;
    }
}
