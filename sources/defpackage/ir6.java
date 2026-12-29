package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ir6 implements RequestDelegate {
    public final byte a;
    public final sr6 b;
    public final o2c c;

    public ir6(sr6 sr6Var, o2c o2cVar, byte b) {
        this.a = b;
        this.b = sr6Var;
        this.c = o2cVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final sr6 sr6Var = this.b;
                sr6Var.getClass();
                final o2c o2cVar = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        o2c o2cVar2 = o2cVar;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        sr6 sr6Var2 = sr6Var;
                        switch (b) {
                            case 0:
                                sr6Var2.getClass();
                                if (tL_error2 == null) {
                                    o2c o2cVar3 = (o2c) tLObject2;
                                    sr6Var2.e = o2cVar3;
                                    dxb dxbVar = sr6Var2.d;
                                    if (dxbVar != null) {
                                        dxbVar.exported_invite = o2cVar3;
                                    }
                                    if (sr6Var2.getParentActivity() != null) {
                                        o2cVar2.revoked = true;
                                        mr6 t0 = sr6Var2.t0();
                                        sr6Var2.n0.add(0, o2cVar2);
                                        sr6Var2.v0(t0);
                                        eu2.v(null, 2131748759, v41.b0(sr6Var2), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = sr6Var2.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof med) {
                                        med medVar = (med) tLObject2;
                                        if (!sr6Var2.s0) {
                                            sr6Var2.e = medVar.new_invite;
                                        }
                                        o2cVar2.revoked = true;
                                        mr6 t02 = sr6Var2.t0();
                                        if (sr6Var2.s0 && sr6Var2.f == t9f.h(sr6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(o2cVar2);
                                            arrayList.add(0, medVar.new_invite);
                                        } else if (sr6Var2.e != null) {
                                            sr6Var2.e = medVar.new_invite;
                                        }
                                        sr6Var2.n0.add(0, o2cVar2);
                                        sr6Var2.v0(t02);
                                    } else {
                                        sr6Var2.w0.V(o2cVar2, tLObject2);
                                        dxb dxbVar2 = sr6Var2.d;
                                        if (dxbVar2 != null) {
                                            int i = dxbVar2.invitesCount - 1;
                                            dxbVar2.invitesCount = i;
                                            if (i < 0) {
                                                dxbVar2.invitesCount = 0;
                                            }
                                            sr6Var2.getMessagesStorage().C1(sr6Var2.d.invitesCount, sr6Var2.n);
                                        }
                                    }
                                    if (sr6Var2.getParentActivity() != null) {
                                        eu2.v(null, 2131748759, v41.b0(sr6Var2), 2131624098, 36);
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
                final sr6 sr6Var2 = this.b;
                final o2c o2cVar2 = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        o2c o2cVar22 = o2cVar2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        sr6 sr6Var22 = sr6Var2;
                        switch (b) {
                            case 0:
                                sr6Var22.getClass();
                                if (tL_error2 == null) {
                                    o2c o2cVar3 = (o2c) tLObject2;
                                    sr6Var22.e = o2cVar3;
                                    dxb dxbVar = sr6Var22.d;
                                    if (dxbVar != null) {
                                        dxbVar.exported_invite = o2cVar3;
                                    }
                                    if (sr6Var22.getParentActivity() != null) {
                                        o2cVar22.revoked = true;
                                        mr6 t0 = sr6Var22.t0();
                                        sr6Var22.n0.add(0, o2cVar22);
                                        sr6Var22.v0(t0);
                                        eu2.v(null, 2131748759, v41.b0(sr6Var22), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = sr6Var22.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof med) {
                                        med medVar = (med) tLObject2;
                                        if (!sr6Var22.s0) {
                                            sr6Var22.e = medVar.new_invite;
                                        }
                                        o2cVar22.revoked = true;
                                        mr6 t02 = sr6Var22.t0();
                                        if (sr6Var22.s0 && sr6Var22.f == t9f.h(sr6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(o2cVar22);
                                            arrayList.add(0, medVar.new_invite);
                                        } else if (sr6Var22.e != null) {
                                            sr6Var22.e = medVar.new_invite;
                                        }
                                        sr6Var22.n0.add(0, o2cVar22);
                                        sr6Var22.v0(t02);
                                    } else {
                                        sr6Var22.w0.V(o2cVar22, tLObject2);
                                        dxb dxbVar2 = sr6Var22.d;
                                        if (dxbVar2 != null) {
                                            int i = dxbVar2.invitesCount - 1;
                                            dxbVar2.invitesCount = i;
                                            if (i < 0) {
                                                dxbVar2.invitesCount = 0;
                                            }
                                            sr6Var22.getMessagesStorage().C1(sr6Var22.d.invitesCount, sr6Var22.n);
                                        }
                                    }
                                    if (sr6Var22.getParentActivity() != null) {
                                        eu2.v(null, 2131748759, v41.b0(sr6Var22), 2131624098, 36);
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
                sr6 sr6Var3 = this.b;
                sr6Var3.getClass();
                nm.h3(new un6(sr6Var3, tL_error, this.c, (byte) 8));
                return;
        }
    }
}
