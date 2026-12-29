package defpackage;

import org.telegram.tgnet.TLObject;
public final class dg7 implements ubf {
    public final byte a = 2;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public dg7(int i, String str, boolean[] zArr, na5 na5Var, k2d k2dVar, String str2) {
        this.c = i;
        this.b = str;
        this.d = zArr;
        this.e = na5Var;
        this.f = k2dVar;
        this.g = str2;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                mk7 mk7Var = (mk7) this.b;
                boolean[] zArr = (boolean[]) this.d;
                wsb[] wsbVarArr = (wsb[]) this.e;
                k2d k2dVar = (k2d) this.f;
                int i = this.c;
                cg7 cg7Var = (cg7) this.g;
                wsb wsbVar = (wsb) obj;
                if (!zArr[0]) {
                    wsbVarArr[0] = wsbVar;
                    if (wsbVar == null) {
                        l2d c2 = mk7Var.c2(k2dVar.id);
                        if (c2 == null) {
                            if (!zArr[0]) {
                                mk7Var.i3(k2dVar, i, true, new wy6(zArr, wsbVarArr, cg7Var, (byte) 2));
                                return;
                            }
                            return;
                        }
                        wsbVarArr[0] = c2.bot_info;
                        cg7Var.run();
                        return;
                    }
                    cg7Var.run();
                    return;
                }
                return;
            case 1:
                mk7 mk7Var2 = (mk7) this.b;
                efd efdVar = (efd) this.d;
                int[] iArr = (int[]) this.e;
                int i2 = this.c;
                bxb bxbVar = (bxb) this.f;
                s28 s28Var = (s28) this.g;
                efd efdVar2 = (efd) obj;
                mk7Var2.getClass();
                if (efdVar2 != null) {
                    efdVar.missing_invitees.addAll(efdVar2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 >= i2) {
                    if (!efdVar.missing_invitees.isEmpty()) {
                        nm.h3(new qz6(mk7Var2, bxbVar, efdVar, (byte) 2));
                    }
                    if (s28Var != null) {
                        s28Var.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                int i4 = this.c;
                String str = (String) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                na5 na5Var = (na5) this.e;
                k2d k2dVar2 = (k2d) this.f;
                String str2 = (String) this.g;
                if (((Boolean) obj).booleanValue()) {
                    zaf.g().edit().putBoolean(zaf.d(i4, str).concat("_accepted"), true).apply();
                    return;
                } else if (!zArr2[0] && na5Var.m) {
                    zaf.h(i4, str, k2dVar2.id);
                    yaf.j(yaf.k(), "WALLET_SEND_UNCERTAIN");
                    return;
                } else {
                    zaf.a(i4, str);
                    h50.w(fj6.a0(null, null, 2131750425, str2), yaf.k(), 2131624012, 36);
                    return;
                }
        }
    }

    public dg7(mk7 mk7Var, efd efdVar, int[] iArr, int i, bxb bxbVar, s28 s28Var) {
        this.b = mk7Var;
        this.d = efdVar;
        this.e = iArr;
        this.c = i;
        this.f = bxbVar;
        this.g = s28Var;
    }

    public dg7(mk7 mk7Var, boolean[] zArr, wsb[] wsbVarArr, k2d k2dVar, int i, cg7 cg7Var) {
        this.b = mk7Var;
        this.d = zArr;
        this.e = wsbVarArr;
        this.f = k2dVar;
        this.c = i;
        this.g = cg7Var;
    }
}
