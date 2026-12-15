package defpackage;

import org.telegram.tgnet.TLObject;
public final class aba implements Runnable {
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

    public aba(c8 c8Var, r6b r6bVar, c8 c8Var2, c8 c8Var3, c8 c8Var4, c8 c8Var5, boolean z, c8 c8Var6, c8 c8Var7) {
        this.b = c8Var;
        this.s = r6bVar;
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
                r6b r6bVar = ((bba) obj).c.P1;
                if (r6bVar.e) {
                    i = 2131750146;
                } else {
                    i = 2131750147;
                }
                String M0 = fi6.M0(i, null);
                if (r6bVar.e) {
                    i2 = 2131231898;
                } else {
                    i2 = 2131231896;
                }
                c8Var7.k(M0, i2, null);
                c8Var6.setChecked(TLObject.hasFlag(r6bVar.g, 1));
                c8Var5.setChecked(TLObject.hasFlag(r6bVar.g, 2));
                c8Var4.setChecked(TLObject.hasFlag(r6bVar.g, 4));
                c8Var3.setChecked(TLObject.hasFlag(r6bVar.g, 8));
                if (z) {
                    c8Var2.setChecked(TLObject.hasFlag(r6bVar.g, 256));
                    c8Var.setChecked(TLObject.hasFlag(r6bVar.g, 512));
                    return;
                }
                return;
            default:
                r6b r6bVar2 = (r6b) obj;
                if (c8Var7 != null) {
                    if (r6bVar2.e) {
                        i3 = 2131750146;
                    } else {
                        i3 = 2131750147;
                    }
                    String M02 = fi6.M0(i3, null);
                    if (r6bVar2.e) {
                        i4 = 2131231898;
                    } else {
                        i4 = 2131231896;
                    }
                    c8Var7.k(M02, i4, null);
                }
                c8Var6.setChecked(TLObject.hasFlag(r6bVar2.g, 1));
                c8Var5.setChecked(TLObject.hasFlag(r6bVar2.g, 2));
                c8Var4.setChecked(TLObject.hasFlag(r6bVar2.g, 4));
                c8Var3.setChecked(TLObject.hasFlag(r6bVar2.g, 8));
                if (z) {
                    c8Var2.setChecked(TLObject.hasFlag(r6bVar2.g, 256));
                    c8Var.setChecked(TLObject.hasFlag(r6bVar2.g, 512));
                    return;
                }
                return;
        }
    }

    public aba(bba bbaVar, c8 c8Var, c8 c8Var2, c8 c8Var3, c8 c8Var4, c8 c8Var5, boolean z, c8 c8Var6, c8 c8Var7) {
        this.s = bbaVar;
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
