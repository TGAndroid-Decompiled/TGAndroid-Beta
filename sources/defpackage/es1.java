package defpackage;

import android.text.style.CharacterStyle;
public final class es1 extends k21 {
    public final byte d;
    public final int e;
    public final bf2 f;
    public final zw1 g;
    public final Object h;

    public es1(zw1 zw1Var, int i, Object obj, bf2 bf2Var, byte b) {
        this.d = b;
        this.g = zw1Var;
        this.e = i;
        this.h = obj;
        this.f = bf2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    cm.g3(new ce(this, this.e, (byte) 15), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    cm.g3(new ce(this, this.e, (byte) 17), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        bf2 bf2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        zw1 zw1Var = this.g;
        switch (b) {
            case 0:
                zw1Var.Bc = i;
                zw1Var.Cc = 1;
                zw1Var.Dc = (CharacterStyle) obj;
                bf2Var.invalidate();
                return;
            default:
                zw1Var.Bc = i;
                zw1Var.Cc = 3;
                zw1Var.Ec = (String) obj;
                bf2Var.invalidate();
                return;
        }
    }
}
