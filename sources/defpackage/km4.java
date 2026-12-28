package defpackage;

import org.telegram.tgnet.TLObject;
public final class km4 {
    public final int a;
    public final int b;
    public final String c;
    public final byte d;
    public final agc e;
    public TLObject f;
    public im4 g;
    public boolean h;

    public km4(int i, int i2, String str) {
        this.h = true;
        this.a = i;
        this.c = str;
        this.e = null;
        this.d = i2;
    }

    public final boolean a() {
        byte b = this.d;
        if (b == 0 || b == 1 || b == 2 || b == 3 || b == 5) {
            return true;
        }
        return false;
    }

    public final boolean b(km4 km4Var) {
        if (this.d != km4Var.d) {
            if (a() && km4Var.a()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public km4(int i, int i2, agc agcVar, int i3) {
        this.h = true;
        this.a = i;
        this.b = i2;
        this.e = agcVar;
        this.d = i3;
    }
}
