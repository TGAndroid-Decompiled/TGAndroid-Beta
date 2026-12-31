package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class qn6 implements RequestDelegate {
    public final byte a;
    public final zn6 b;
    public final kxb c;

    public qn6(zn6 zn6Var, kxb kxbVar, byte b) {
        this.a = b;
        this.b = zn6Var;
        this.c = kxbVar;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        switch (this.a) {
            case 0:
                final zn6 zn6Var = this.b;
                zn6Var.getClass();
                final kxb kxbVar = this.c;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        kxb kxbVar2 = kxbVar;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        zn6 zn6Var2 = zn6Var;
                        switch (b) {
                            case 0:
                                zn6Var2.getClass();
                                if (jxbVar2 == null) {
                                    kxb kxbVar3 = (kxb) tLObject2;
                                    zn6Var2.e = kxbVar3;
                                    lqb lqbVar = zn6Var2.d;
                                    if (lqbVar != null) {
                                        lqbVar.exported_invite = kxbVar3;
                                    }
                                    if (zn6Var2.getParentActivity() != null) {
                                        kxbVar2.revoked = true;
                                        un6 s0 = zn6Var2.s0();
                                        zn6Var2.n0.add(0, kxbVar2);
                                        zn6Var2.u0(s0);
                                        os2.v(null, 2131748759, j41.b0(zn6Var2), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = zn6Var2.m0;
                                if (jxbVar2 == null) {
                                    if (tLObject2 instanceof tmd) {
                                        tmd tmdVar = (tmd) tLObject2;
                                        if (!zn6Var2.s0) {
                                            zn6Var2.e = tmdVar.new_invite;
                                        }
                                        kxbVar2.revoked = true;
                                        un6 s02 = zn6Var2.s0();
                                        if (zn6Var2.s0 && zn6Var2.f == zhf.h(zn6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(kxbVar2);
                                            arrayList.add(0, tmdVar.new_invite);
                                        } else if (zn6Var2.e != null) {
                                            zn6Var2.e = tmdVar.new_invite;
                                        }
                                        zn6Var2.n0.add(0, kxbVar2);
                                        zn6Var2.u0(s02);
                                    } else {
                                        zn6Var2.w0.e2(kxbVar2, tLObject2);
                                        lqb lqbVar2 = zn6Var2.d;
                                        if (lqbVar2 != null) {
                                            int i = lqbVar2.invitesCount - 1;
                                            lqbVar2.invitesCount = i;
                                            if (i < 0) {
                                                lqbVar2.invitesCount = 0;
                                            }
                                            zn6Var2.getMessagesStorage().C1(zn6Var2.d.invitesCount, zn6Var2.n);
                                        }
                                    }
                                    if (zn6Var2.getParentActivity() != null) {
                                        os2.v(null, 2131748759, j41.b0(zn6Var2), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                final zn6 zn6Var2 = this.b;
                final kxb kxbVar2 = this.c;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        kxb kxbVar22 = kxbVar2;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        zn6 zn6Var22 = zn6Var2;
                        switch (b) {
                            case 0:
                                zn6Var22.getClass();
                                if (jxbVar2 == null) {
                                    kxb kxbVar3 = (kxb) tLObject2;
                                    zn6Var22.e = kxbVar3;
                                    lqb lqbVar = zn6Var22.d;
                                    if (lqbVar != null) {
                                        lqbVar.exported_invite = kxbVar3;
                                    }
                                    if (zn6Var22.getParentActivity() != null) {
                                        kxbVar22.revoked = true;
                                        un6 s0 = zn6Var22.s0();
                                        zn6Var22.n0.add(0, kxbVar22);
                                        zn6Var22.u0(s0);
                                        os2.v(null, 2131748759, j41.b0(zn6Var22), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = zn6Var22.m0;
                                if (jxbVar2 == null) {
                                    if (tLObject2 instanceof tmd) {
                                        tmd tmdVar = (tmd) tLObject2;
                                        if (!zn6Var22.s0) {
                                            zn6Var22.e = tmdVar.new_invite;
                                        }
                                        kxbVar22.revoked = true;
                                        un6 s02 = zn6Var22.s0();
                                        if (zn6Var22.s0 && zn6Var22.f == zhf.h(zn6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(kxbVar22);
                                            arrayList.add(0, tmdVar.new_invite);
                                        } else if (zn6Var22.e != null) {
                                            zn6Var22.e = tmdVar.new_invite;
                                        }
                                        zn6Var22.n0.add(0, kxbVar22);
                                        zn6Var22.u0(s02);
                                    } else {
                                        zn6Var22.w0.e2(kxbVar22, tLObject2);
                                        lqb lqbVar2 = zn6Var22.d;
                                        if (lqbVar2 != null) {
                                            int i = lqbVar2.invitesCount - 1;
                                            lqbVar2.invitesCount = i;
                                            if (i < 0) {
                                                lqbVar2.invitesCount = 0;
                                            }
                                            zn6Var22.getMessagesStorage().C1(zn6Var22.d.invitesCount, zn6Var22.n);
                                        }
                                    }
                                    if (zn6Var22.getParentActivity() != null) {
                                        os2.v(null, 2131748759, j41.b0(zn6Var22), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                zn6 zn6Var3 = this.b;
                zn6Var3.getClass();
                pm.h3(new dk6(zn6Var3, jxbVar, this.c, (byte) 8));
                return;
        }
    }
}
