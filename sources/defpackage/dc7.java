package defpackage;

import org.telegram.tgnet.TLObject;
public final class dc7 implements yjf {
    public final byte a = 2;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public dc7(int i, String str, boolean[] zArr, t75 t75Var, s8d s8dVar, String str2) {
        this.c = i;
        this.b = str;
        this.d = zArr;
        this.e = t75Var;
        this.f = s8dVar;
        this.g = str2;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                gg7 gg7Var = (gg7) this.b;
                boolean[] zArr = (boolean[]) this.d;
                qlb[] qlbVarArr = (qlb[]) this.e;
                s8d s8dVar = (s8d) this.f;
                int i = this.c;
                cc7 cc7Var = (cc7) this.g;
                qlb qlbVar = (qlb) obj;
                if (!zArr[0]) {
                    qlbVarArr[0] = qlbVar;
                    if (qlbVar == null) {
                        t8d c2 = gg7Var.c2(s8dVar.id);
                        if (c2 == null) {
                            if (!zArr[0]) {
                                gg7Var.i3(s8dVar, i, true, new av6(zArr, qlbVarArr, cc7Var, (byte) 2));
                                return;
                            }
                            return;
                        }
                        qlbVarArr[0] = c2.bot_info;
                        cc7Var.run();
                        return;
                    }
                    cc7Var.run();
                    return;
                }
                return;
            case 1:
                gg7 gg7Var2 = (gg7) this.b;
                lnd lndVar = (lnd) this.d;
                int[] iArr = (int[]) this.e;
                int i2 = this.c;
                iqb iqbVar = (iqb) this.f;
                ky7 ky7Var = (ky7) this.g;
                lnd lndVar2 = (lnd) obj;
                gg7Var2.getClass();
                if (lndVar2 != null) {
                    lndVar.missing_invitees.addAll(lndVar2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 >= i2) {
                    if (!lndVar.missing_invitees.isEmpty()) {
                        pm.h3(new ft6(gg7Var2, iqbVar, lndVar, (byte) 2));
                    }
                    if (ky7Var != null) {
                        ky7Var.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                int i4 = this.c;
                String str = (String) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                t75 t75Var = (t75) this.e;
                s8d s8dVar2 = (s8d) this.f;
                String str2 = (String) this.g;
                if (((Boolean) obj).booleanValue()) {
                    cjf.g().edit().putBoolean(cjf.d(i4, str).concat("_accepted"), true).apply();
                    return;
                } else if (!zArr2[0] && t75Var.m) {
                    cjf.h(i4, str, s8dVar2.id);
                    bjf.j(bjf.k(), "WALLET_SEND_UNCERTAIN");
                    return;
                } else {
                    cjf.a(i4, str);
                    c50.w(rf6.a0(null, null, 2131750425, str2), bjf.k(), 2131624012, 36);
                    return;
                }
        }
    }

    public dc7(gg7 gg7Var, lnd lndVar, int[] iArr, int i, iqb iqbVar, ky7 ky7Var) {
        this.b = gg7Var;
        this.d = lndVar;
        this.e = iArr;
        this.c = i;
        this.f = iqbVar;
        this.g = ky7Var;
    }

    public dc7(gg7 gg7Var, boolean[] zArr, qlb[] qlbVarArr, s8d s8dVar, int i, cc7 cc7Var) {
        this.b = gg7Var;
        this.d = zArr;
        this.e = qlbVarArr;
        this.f = s8dVar;
        this.c = i;
        this.g = cc7Var;
    }
}
