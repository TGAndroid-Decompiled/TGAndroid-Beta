package defpackage;

import org.telegram.tgnet.TLObject;
public final class a7a implements Runnable {
    public final byte a = 1;
    public final a8 b;
    public final a8 c;
    public final a8 d;
    public final a8 e;
    public final a8 f;
    public final boolean h;
    public final a8 n;
    public final a8 r;
    public final Object s;

    public a7a(a8 a8Var, z1b z1bVar, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.b = a8Var;
        this.s = z1bVar;
        this.c = a8Var2;
        this.d = a8Var3;
        this.e = a8Var4;
        this.f = a8Var5;
        this.h = z;
        this.n = a8Var6;
        this.r = a8Var7;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        a8 a8Var = this.r;
        a8 a8Var2 = this.n;
        boolean z = this.h;
        a8 a8Var3 = this.f;
        a8 a8Var4 = this.e;
        a8 a8Var5 = this.d;
        a8 a8Var6 = this.c;
        Object obj = this.s;
        a8 a8Var7 = this.b;
        switch (b) {
            case 0:
                z1b z1bVar = ((b7a) obj).c.P1;
                if (z1bVar.e) {
                    i = 2131750148;
                } else {
                    i = 2131750149;
                }
                String M0 = ve6.M0(i, null);
                if (z1bVar.e) {
                    i2 = 2131231897;
                } else {
                    i2 = 2131231895;
                }
                a8Var7.j(M0, i2, null);
                a8Var6.setChecked(TLObject.hasFlag(z1bVar.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(z1bVar.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(z1bVar.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(z1bVar.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(z1bVar.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(z1bVar.g, 512));
                    return;
                }
                return;
            default:
                z1b z1bVar2 = (z1b) obj;
                if (a8Var7 != null) {
                    if (z1bVar2.e) {
                        i3 = 2131750148;
                    } else {
                        i3 = 2131750149;
                    }
                    String M02 = ve6.M0(i3, null);
                    if (z1bVar2.e) {
                        i4 = 2131231897;
                    } else {
                        i4 = 2131231895;
                    }
                    a8Var7.j(M02, i4, null);
                }
                a8Var6.setChecked(TLObject.hasFlag(z1bVar2.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(z1bVar2.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(z1bVar2.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(z1bVar2.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(z1bVar2.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(z1bVar2.g, 512));
                    return;
                }
                return;
        }
    }

    public a7a(b7a b7aVar, a8 a8Var, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.s = b7aVar;
        this.b = a8Var;
        this.c = a8Var2;
        this.d = a8Var3;
        this.e = a8Var4;
        this.f = a8Var5;
        this.h = z;
        this.n = a8Var6;
        this.r = a8Var7;
    }
}
