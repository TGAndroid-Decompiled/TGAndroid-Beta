package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ll3 implements fj5 {
    public final de a;
    public final om3 b;

    public ll3(om3 om3Var, de deVar) {
        this.b = om3Var;
        this.a = deVar;
    }

    @Override
    public final void a(gj5 gj5Var, final long j) {
        final e[] eVarArr = {gj5Var, null};
        xmc xmcVar = new xmc(this) {
            public final ll3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                ll3 ll3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        om3 om3Var = ll3Var.b;
                        Boolean bool = om3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", om3Var.H.has_username.booleanValue());
                            sj1 sj1Var = new sj1(bundle);
                            sj1Var.u0 = new la2(runnable, (byte) 18);
                            om3Var.presentFragment(sj1Var);
                            eVarArr2[1] = sj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        om3 om3Var2 = ll3Var.b;
                        om3Var2.n5(om3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new vj3(ll3Var, eVarArr2, (byte) 3));
                        return;
                }
            }
        };
        xmc xmcVar2 = new xmc(this) {
            public final ll3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                ll3 ll3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        om3 om3Var = ll3Var.b;
                        Boolean bool = om3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", om3Var.H.has_username.booleanValue());
                            sj1 sj1Var = new sj1(bundle);
                            sj1Var.u0 = new la2(runnable, (byte) 18);
                            om3Var.presentFragment(sj1Var);
                            eVarArr2[1] = sj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        om3 om3Var2 = ll3Var.b;
                        om3Var2.n5(om3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new vj3(ll3Var, eVarArr2, (byte) 3));
                        return;
                }
            }
        };
        de deVar = this.a;
        Utilities.u(0, xmcVar, xmcVar2, new vec(this, deVar, j, (byte) 2), new xmc(this) {
            public final ll3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                ll3 ll3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        om3 om3Var = ll3Var.b;
                        if (om3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = om3Var.getMessagesController().X1(Long.valueOf(om3Var.I));
                            lj7 messagesController = om3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = om3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, om3Var, z2, true, null, runnable, new oe(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        om3 om3Var2 = ll3Var.b;
                        if (om3Var2.H.user_admin_rights != null) {
                            lj7 messagesController2 = om3Var2.getMessagesController();
                            long j2 = j;
                            om3Var2.getMessagesController().e5(j2, dlc.h(om3Var2.getAccountInstance().a).f(), xf2.q0(messagesController2.M0(Long.valueOf(j2)).admin_rights, om3Var2.H.user_admin_rights), null, false, om3Var2, false, true, null, runnable2, new oe(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new xmc(this) {
            public final ll3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                ll3 ll3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        om3 om3Var = ll3Var.b;
                        if (om3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = om3Var.getMessagesController().X1(Long.valueOf(om3Var.I));
                            lj7 messagesController = om3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = om3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, om3Var, z2, true, null, runnable, new oe(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        om3 om3Var2 = ll3Var.b;
                        if (om3Var2.H.user_admin_rights != null) {
                            lj7 messagesController2 = om3Var2.getMessagesController();
                            long j2 = j;
                            om3Var2.getMessagesController().e5(j2, dlc.h(om3Var2.getAccountInstance().a).f(), xf2.q0(messagesController2.M0(Long.valueOf(j2)).admin_rights, om3Var2.H.user_admin_rights), null, false, om3Var2, false, true, null, runnable2, new oe(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new xec(this, deVar, j, eVarArr, (byte) 3));
    }
}
