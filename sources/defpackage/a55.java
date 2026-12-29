package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class a55 extends q9f {
    public final zz2 f0;
    public ymc g0;

    public a55(Context context) {
        super(context, 0, 0, false);
        this.f0 = new zz2(context);
    }

    public ymc getPrepaidGiveaway() {
        return this.g0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.W) {
            if (fj6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                i = nm.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, yle.h0);
        }
    }

    public void setImage(ymc ymcVar) {
        this.g0 = ymcVar;
        boolean z = ymcVar instanceof anc;
        zz2 zz2Var = this.f0;
        sd0 sd0Var = this.I;
        if (z) {
            sd0Var.f(26);
            String valueOf = String.valueOf(((anc) ymcVar).stars / 500);
            zz2Var.c = valueOf;
            zz2Var.e = zz2Var.b.measureText(valueOf);
            zz2Var.invalidateSelf();
        } else if (ymcVar instanceof zmc) {
            sd0Var.f(16);
            int i = ((zmc) ymcVar).months;
            if (i == 12) {
                sd0Var.h(-31392, -2796986);
            } else if (i == 6) {
                sd0Var.h(-10703110, -12481584);
            } else {
                sd0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(mp0.h() * ymcVar.quantity);
            zz2Var.c = valueOf2;
            zz2Var.e = zz2Var.b.measureText(valueOf2);
            zz2Var.invalidateSelf();
        }
        this.b.i(zz2Var);
    }
}
