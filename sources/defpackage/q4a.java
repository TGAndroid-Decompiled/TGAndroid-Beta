package defpackage;

import org.telegram.tgnet.TLObject;
public final class q4a implements Runnable {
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

    public q4a(a8 a8Var, nza nzaVar, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.b = a8Var;
        this.s = nzaVar;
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
                nza nzaVar = ((r4a) obj).c.T1;
                if (nzaVar.e) {
                    i = 2131750148;
                } else {
                    i = 2131750149;
                }
                String M0 = sc6.M0(i, null);
                if (nzaVar.e) {
                    i2 = 2131231897;
                } else {
                    i2 = 2131231895;
                }
                a8Var7.j(M0, i2, null);
                a8Var6.setChecked(TLObject.hasFlag(nzaVar.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(nzaVar.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(nzaVar.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(nzaVar.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(nzaVar.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(nzaVar.g, 512));
                    return;
                }
                return;
            default:
                nza nzaVar2 = (nza) obj;
                if (a8Var7 != null) {
                    if (nzaVar2.e) {
                        i3 = 2131750148;
                    } else {
                        i3 = 2131750149;
                    }
                    String M02 = sc6.M0(i3, null);
                    if (nzaVar2.e) {
                        i4 = 2131231897;
                    } else {
                        i4 = 2131231895;
                    }
                    a8Var7.j(M02, i4, null);
                }
                a8Var6.setChecked(TLObject.hasFlag(nzaVar2.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(nzaVar2.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(nzaVar2.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(nzaVar2.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(nzaVar2.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(nzaVar2.g, 512));
                    return;
                }
                return;
        }
    }

    public q4a(r4a r4aVar, a8 a8Var, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.s = r4aVar;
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
