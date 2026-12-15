package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kl3 implements dj5 {
    public final de a;
    public final nm3 b;

    public kl3(nm3 nm3Var, de deVar) {
        this.b = nm3Var;
        this.a = deVar;
    }

    @Override
    public final void a(ej5 ej5Var, final long j) {
        final e[] eVarArr = {ej5Var, null};
        qmc qmcVar = new qmc(this) {
            public final kl3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                kl3 kl3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        nm3 nm3Var = kl3Var.b;
                        Boolean bool = nm3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", nm3Var.H.has_username.booleanValue());
                            sj1 sj1Var = new sj1(bundle);
                            sj1Var.u0 = new la2(runnable, (byte) 18);
                            nm3Var.presentFragment(sj1Var);
                            eVarArr2[1] = sj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        nm3 nm3Var2 = kl3Var.b;
                        nm3Var2.n5(nm3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new uj3(kl3Var, eVarArr2, (byte) 3));
                        return;
                }
            }
        };
        qmc qmcVar2 = new qmc(this) {
            public final kl3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                kl3 kl3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        nm3 nm3Var = kl3Var.b;
                        Boolean bool = nm3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", nm3Var.H.has_username.booleanValue());
                            sj1 sj1Var = new sj1(bundle);
                            sj1Var.u0 = new la2(runnable, (byte) 18);
                            nm3Var.presentFragment(sj1Var);
                            eVarArr2[1] = sj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        nm3 nm3Var2 = kl3Var.b;
                        nm3Var2.n5(nm3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new uj3(kl3Var, eVarArr2, (byte) 3));
                        return;
                }
            }
        };
        de deVar = this.a;
        Utilities.u(0, qmcVar, qmcVar2, new oec(this, deVar, j, (byte) 2), new qmc(this) {
            public final kl3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                kl3 kl3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        nm3 nm3Var = kl3Var.b;
                        if (nm3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = nm3Var.getMessagesController().X1(Long.valueOf(nm3Var.I));
                            ij7 messagesController = nm3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = nm3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, nm3Var, z2, true, null, runnable, new oe(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        nm3 nm3Var2 = kl3Var.b;
                        if (nm3Var2.H.user_admin_rights != null) {
                            ij7 messagesController2 = nm3Var2.getMessagesController();
                            long j2 = j;
                            nm3Var2.getMessagesController().e5(j2, wkc.h(nm3Var2.getAccountInstance().a).f(), xf2.q0(messagesController2.M0(Long.valueOf(j2)).admin_rights, nm3Var2.H.user_admin_rights), null, false, nm3Var2, false, true, null, runnable2, new oe(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new qmc(this) {
            public final kl3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                kl3 kl3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        nm3 nm3Var = kl3Var.b;
                        if (nm3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = nm3Var.getMessagesController().X1(Long.valueOf(nm3Var.I));
                            ij7 messagesController = nm3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = nm3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, nm3Var, z2, true, null, runnable, new oe(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        nm3 nm3Var2 = kl3Var.b;
                        if (nm3Var2.H.user_admin_rights != null) {
                            ij7 messagesController2 = nm3Var2.getMessagesController();
                            long j2 = j;
                            nm3Var2.getMessagesController().e5(j2, wkc.h(nm3Var2.getAccountInstance().a).f(), xf2.q0(messagesController2.M0(Long.valueOf(j2)).admin_rights, nm3Var2.H.user_admin_rights), null, false, nm3Var2, false, true, null, runnable2, new oe(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new qec(this, deVar, j, eVarArr, (byte) 3));
    }
}
