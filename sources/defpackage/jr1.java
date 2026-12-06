package defpackage;

import android.text.style.CharacterStyle;
public final class jr1 extends p11 {
    public final byte d;
    public final int e;
    public final qd2 f;
    public final gw1 g;
    public final Object h;

    public jr1(gw1 gw1Var, int i, Object obj, qd2 qd2Var, byte b) {
        this.d = b;
        this.g = gw1Var;
        this.e = i;
        this.h = obj;
        this.f = qd2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    ul.f3(new ne(this, this.e, (byte) 14), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    ul.f3(new ne(this, this.e, (byte) 17), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        qd2 qd2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        gw1 gw1Var = this.g;
        switch (b) {
            case 0:
                gw1Var.uc = i;
                gw1Var.vc = 1;
                gw1Var.wc = (CharacterStyle) obj;
                qd2Var.invalidate();
                return;
            default:
                gw1Var.uc = i;
                gw1Var.vc = 3;
                gw1Var.xc = (String) obj;
                qd2Var.invalidate();
                return;
        }
    }
}
