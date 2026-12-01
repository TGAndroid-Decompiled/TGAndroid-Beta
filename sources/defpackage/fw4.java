package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class fw4 extends yv4 {
    public final byte n0 = 0;
    public final Object o0;

    public fw4(int i, Context context, d73 d73Var, float f, String str) {
        super(i, context, d73Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override
    public final void a() {
        switch (this.n0) {
            case 1:
                rgb rgbVar = (rgb) this.o0;
                rgbVar.N0.setTranslationY(rgbVar.n.getMeasuredHeight() - rgbVar.N0.h());
                dfb dfbVar = rgbVar.r2;
                if (dfbVar != null) {
                    dfbVar.run();
                    rgbVar.r2 = null;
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
                if (((rgb) this.o0).g0 == 0 && z) {
                    gl.d3(new lbb(this, (byte) 10));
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
                    rgb rgbVar = (rgb) this.o0;
                    rgbVar.M0 = true;
                    rgbVar.d(false);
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
                rgb rgbVar = (rgb) this.o0;
                if (rgbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (rgbVar.n.getMeasuredHeight() - rgbVar.N0.h())), 1.0f, 0.0f);
                    rgbVar.r.b(gl.M(-32.0f) * i);
                    rgbVar.r.setAlpha(1.0f - (0.6f * i));
                    rgbVar.j0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public fw4(rgb rgbVar, int i, Context context, d73 d73Var, hr6 hr6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, d73Var, hr6Var, z, 1.39f, z2, z3);
        this.o0 = rgbVar;
    }
}
