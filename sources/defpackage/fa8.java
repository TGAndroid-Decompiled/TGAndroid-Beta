package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class fa8 extends ce9 {
    public final boolean g3;
    public final pa8 h3;

    public fa8(pa8 pa8Var, Context context, nvb nvbVar, int i) {
        super(context, nvbVar);
        this.h3 = pa8Var;
        this.g3 = i;
    }

    @Override
    public final Integer b1(int i) {
        pa8 pa8Var = this.h3;
        if ((i >= pa8Var.c0 && i < pa8Var.d0) || (i >= pa8Var.e0 && i < pa8Var.f0)) {
            return 0;
        }
        return super.b1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        pa8 pa8Var = this.h3;
        va8 va8Var = pa8Var.F;
        if (pa8Var.H && va8Var != null && pa8Var.G != null) {
            int save = canvas.save();
            canvas.translate(va8Var.getLeft() + pa8Var.G.getLeft(), pa8Var.G.getTop());
            va8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        o4b o4bVar;
        super.onLayout(z, i, i2, i3, i4);
        pa8 pa8Var = this.h3;
        pa8Var.h();
        if (pa8Var.L != null) {
            if (pa8Var.K != null && pa8Var.b()) {
                pa8Var.K.o(false);
                return;
            }
            return;
        }
        wa8 wa8Var = pa8Var.q0;
        if (this.g3) {
            o4bVar = wa8Var.c;
        } else {
            o4bVar = wa8Var.b;
        }
        if (o4bVar != null && pa8Var.b()) {
            o4bVar.a();
        }
    }
}
