package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nq6 implements RequestDelegate {
    public final byte a;
    public final xq6 b;
    public final xzb c;

    public nq6(xq6 xq6Var, xzb xzbVar, byte b) {
        this.a = b;
        this.b = xq6Var;
        this.c = xzbVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final xq6 xq6Var = this.b;
                xq6Var.getClass();
                final xzb xzbVar = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        xzb xzbVar2 = xzbVar;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        xq6 xq6Var2 = xq6Var;
                        switch (b) {
                            case 0:
                                xq6Var2.getClass();
                                if (tL_error2 == null) {
                                    xzb xzbVar3 = (xzb) tLObject2;
                                    xq6Var2.e = xzbVar3;
                                    vub vubVar = xq6Var2.d;
                                    if (vubVar != null) {
                                        vubVar.exported_invite = xzbVar3;
                                    }
                                    if (xq6Var2.getParentActivity() != null) {
                                        xzbVar2.revoked = true;
                                        rq6 t0 = xq6Var2.t0();
                                        xq6Var2.n0.add(0, xzbVar2);
                                        xq6Var2.v0(t0);
                                        du2.v(null, 2131748759, u41.b0(xq6Var2), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = xq6Var2.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof sbd) {
                                        sbd sbdVar = (sbd) tLObject2;
                                        if (!xq6Var2.s0) {
                                            xq6Var2.e = sbdVar.new_invite;
                                        }
                                        xzbVar2.revoked = true;
                                        rq6 t02 = xq6Var2.t0();
                                        if (xq6Var2.s0 && xq6Var2.f == b6f.h(xq6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(xzbVar2);
                                            arrayList.add(0, sbdVar.new_invite);
                                        } else if (xq6Var2.e != null) {
                                            xq6Var2.e = sbdVar.new_invite;
                                        }
                                        xq6Var2.n0.add(0, xzbVar2);
                                        xq6Var2.v0(t02);
                                    } else {
                                        xq6Var2.w0.n0(xzbVar2, tLObject2);
                                        vub vubVar2 = xq6Var2.d;
                                        if (vubVar2 != null) {
                                            int i = vubVar2.invitesCount - 1;
                                            vubVar2.invitesCount = i;
                                            if (i < 0) {
                                                vubVar2.invitesCount = 0;
                                            }
                                            xq6Var2.getMessagesStorage().B1(xq6Var2.d.invitesCount, xq6Var2.n);
                                        }
                                    }
                                    if (xq6Var2.getParentActivity() != null) {
                                        du2.v(null, 2131748759, u41.b0(xq6Var2), 2131624098, 36);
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
                final xq6 xq6Var2 = this.b;
                final xzb xzbVar2 = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        xzb xzbVar22 = xzbVar2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        xq6 xq6Var22 = xq6Var2;
                        switch (b) {
                            case 0:
                                xq6Var22.getClass();
                                if (tL_error2 == null) {
                                    xzb xzbVar3 = (xzb) tLObject2;
                                    xq6Var22.e = xzbVar3;
                                    vub vubVar = xq6Var22.d;
                                    if (vubVar != null) {
                                        vubVar.exported_invite = xzbVar3;
                                    }
                                    if (xq6Var22.getParentActivity() != null) {
                                        xzbVar22.revoked = true;
                                        rq6 t0 = xq6Var22.t0();
                                        xq6Var22.n0.add(0, xzbVar22);
                                        xq6Var22.v0(t0);
                                        du2.v(null, 2131748759, u41.b0(xq6Var22), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = xq6Var22.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof sbd) {
                                        sbd sbdVar = (sbd) tLObject2;
                                        if (!xq6Var22.s0) {
                                            xq6Var22.e = sbdVar.new_invite;
                                        }
                                        xzbVar22.revoked = true;
                                        rq6 t02 = xq6Var22.t0();
                                        if (xq6Var22.s0 && xq6Var22.f == b6f.h(xq6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(xzbVar22);
                                            arrayList.add(0, sbdVar.new_invite);
                                        } else if (xq6Var22.e != null) {
                                            xq6Var22.e = sbdVar.new_invite;
                                        }
                                        xq6Var22.n0.add(0, xzbVar22);
                                        xq6Var22.v0(t02);
                                    } else {
                                        xq6Var22.w0.n0(xzbVar22, tLObject2);
                                        vub vubVar2 = xq6Var22.d;
                                        if (vubVar2 != null) {
                                            int i = vubVar2.invitesCount - 1;
                                            vubVar2.invitesCount = i;
                                            if (i < 0) {
                                                vubVar2.invitesCount = 0;
                                            }
                                            xq6Var22.getMessagesStorage().B1(xq6Var22.d.invitesCount, xq6Var22.n);
                                        }
                                    }
                                    if (xq6Var22.getParentActivity() != null) {
                                        du2.v(null, 2131748759, u41.b0(xq6Var22), 2131624098, 36);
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
                xq6 xq6Var3 = this.b;
                xq6Var3.getClass();
                nm.h3(new in6((Object) xq6Var3, (Object) tL_error, (Object) this.c, (byte) 7));
                return;
        }
    }
}
