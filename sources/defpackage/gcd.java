package defpackage;

import android.view.View;
public final class gcd implements mz3 {
    public final byte a;
    public final mcd b;

    public gcd(mcd mcdVar, byte b) {
        this.a = b;
        this.b = mcdVar;
    }

    @Override
    public final void a(g9b g9bVar, float f, float f2) {
        byte b = this.a;
        mcd mcdVar = this.b;
        switch (b) {
            case 0:
                mcdVar.C = f;
                mcdVar.a.invalidate();
                return;
            case 1:
                mcdVar.c0 = f;
                sk2 sk2Var = mcdVar.a;
                sk2Var.invalidate();
                if (sk2Var.getParent() instanceof View) {
                    ((View) sk2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                mcdVar.a0 = f;
                sk2 sk2Var2 = mcdVar.a;
                sk2Var2.invalidate();
                if (sk2Var2.getParent() instanceof View) {
                    ((View) sk2Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
