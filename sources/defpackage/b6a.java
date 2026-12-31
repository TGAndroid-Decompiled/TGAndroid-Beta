package defpackage;

import org.telegram.tgnet.TLObject;
public final class b6a implements Runnable {
    public final byte a = 0;
    public final c8 b;
    public final c8 c;
    public final c8 d;
    public final c8 e;
    public final c8 f;
    public final boolean h;
    public final c8 n;
    public final c8 r;
    public final Object s;

    public b6a(c8 c8Var, c0b c0bVar, c8 c8Var2, c8 c8Var3, c8 c8Var4, c8 c8Var5, boolean z, c8 c8Var6, c8 c8Var7) {
        this.b = c8Var;
        this.s = c0bVar;
        this.c = c8Var2;
        this.d = c8Var3;
        this.e = c8Var4;
        this.f = c8Var5;
        this.h = z;
        this.n = c8Var6;
        this.r = c8Var7;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        c8 c8Var = this.r;
        c8 c8Var2 = this.n;
        boolean z = this.h;
        c8 c8Var3 = this.f;
        c8 c8Var4 = this.e;
        c8 c8Var5 = this.d;
        c8 c8Var6 = this.c;
        Object obj = this.s;
        c8 c8Var7 = this.b;
        switch (b) {
            case 0:
                c0b c0bVar = ((c6a) obj).c.S1;
                if (c0bVar.e) {
                    i = 2131750075;
                } else {
                    i = 2131750076;
                }
                String M0 = rf6.M0(i, null);
                if (c0bVar.e) {
                    i2 = 2131231903;
                } else {
                    i2 = 2131231901;
                }
                c8Var7.k(M0, i2, null);
                c8Var6.setChecked(TLObject.hasFlag(c0bVar.g, 1));
                c8Var5.setChecked(TLObject.hasFlag(c0bVar.g, 2));
                c8Var4.setChecked(TLObject.hasFlag(c0bVar.g, 4));
                c8Var3.setChecked(TLObject.hasFlag(c0bVar.g, 8));
                if (z) {
                    c8Var2.setChecked(TLObject.hasFlag(c0bVar.g, 256));
                    c8Var.setChecked(TLObject.hasFlag(c0bVar.g, 512));
                    return;
                }
                return;
            default:
                c0b c0bVar2 = (c0b) obj;
                if (c8Var7 != null) {
                    if (c0bVar2.e) {
                        i3 = 2131750075;
                    } else {
                        i3 = 2131750076;
                    }
                    String M02 = rf6.M0(i3, null);
                    if (c0bVar2.e) {
                        i4 = 2131231903;
                    } else {
                        i4 = 2131231901;
                    }
                    c8Var7.k(M02, i4, null);
                }
                c8Var6.setChecked(TLObject.hasFlag(c0bVar2.g, 1));
                c8Var5.setChecked(TLObject.hasFlag(c0bVar2.g, 2));
                c8Var4.setChecked(TLObject.hasFlag(c0bVar2.g, 4));
                c8Var3.setChecked(TLObject.hasFlag(c0bVar2.g, 8));
                if (z) {
                    c8Var2.setChecked(TLObject.hasFlag(c0bVar2.g, 256));
                    c8Var.setChecked(TLObject.hasFlag(c0bVar2.g, 512));
                    return;
                }
                return;
        }
    }

    public b6a(c6a c6aVar, c8 c8Var, c8 c8Var2, c8 c8Var3, c8 c8Var4, c8 c8Var5, boolean z, c8 c8Var6, c8 c8Var7) {
        this.s = c6aVar;
        this.b = c8Var;
        this.c = c8Var2;
        this.d = c8Var3;
        this.e = c8Var4;
        this.f = c8Var5;
        this.h = z;
        this.n = c8Var6;
        this.r = c8Var7;
    }
}
