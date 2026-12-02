package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class ax4 extends sw4 {
    public final byte n0 = 0;
    public final Object o0;

    public ax4(int i, Context context, w73 w73Var, float f, String str) {
        super(i, context, w73Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override
    public final void a() {
        switch (this.n0) {
            case 1:
                ohb ohbVar = (ohb) this.o0;
                ohbVar.N0.setTranslationY(ohbVar.n.getMeasuredHeight() - ohbVar.N0.h());
                agb agbVar = ohbVar.r2;
                if (agbVar != null) {
                    agbVar.run();
                    ohbVar.r2 = null;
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
                if (((ohb) this.o0).g0 == 0 && z) {
                    ol.d3(new ocb(this, (byte) 8));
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
                    ohb ohbVar = (ohb) this.o0;
                    ohbVar.M0 = true;
                    ohbVar.d(false);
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
                ohb ohbVar = (ohb) this.o0;
                if (ohbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (ohbVar.n.getMeasuredHeight() - ohbVar.N0.h())), 1.0f, 0.0f);
                    ohbVar.r.b(ol.M(-32.0f) * i);
                    ohbVar.r.setAlpha(1.0f - (0.6f * i));
                    ohbVar.j0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public ax4(ohb ohbVar, int i, Context context, w73 w73Var, bs6 bs6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, w73Var, bs6Var, z, 1.39f, z2, z3);
        this.o0 = ohbVar;
    }
}
