package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vj3 implements xf5 {
    public final hd a;
    public final yk3 b;

    public vj3(yk3 yk3Var, hd hdVar) {
        this.b = yk3Var;
        this.a = hdVar;
    }

    @Override
    public final void a(yf5 yf5Var, final long j) {
        final e[] eVarArr = {yf5Var, null};
        shc shcVar = new shc(this) {
            public final vj3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                vj3 vj3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        yk3 yk3Var = vj3Var.b;
                        Boolean bool = yk3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", yk3Var.H.has_username.booleanValue());
                            ui1 ui1Var = new ui1(bundle);
                            ui1Var.v0 = new o92(runnable, (byte) 18);
                            yk3Var.presentFragment(ui1Var);
                            eVarArr2[1] = ui1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        yk3 yk3Var2 = vj3Var.b;
                        yk3Var2.l5(yk3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new bi3(vj3Var, eVarArr2, (byte) 4));
                        return;
                }
            }
        };
        shc shcVar2 = new shc(this) {
            public final vj3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                vj3 vj3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        yk3 yk3Var = vj3Var.b;
                        Boolean bool = yk3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", yk3Var.H.has_username.booleanValue());
                            ui1 ui1Var = new ui1(bundle);
                            ui1Var.v0 = new o92(runnable, (byte) 18);
                            yk3Var.presentFragment(ui1Var);
                            eVarArr2[1] = ui1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        yk3 yk3Var2 = vj3Var.b;
                        yk3Var2.l5(yk3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new bi3(vj3Var, eVarArr2, (byte) 4));
                        return;
                }
            }
        };
        hd hdVar = this.a;
        Utilities.u(0, shcVar, shcVar2, new s9c(this, hdVar, j, (byte) 2), new shc(this) {
            public final vj3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                vj3 vj3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        yk3 yk3Var = vj3Var.b;
                        if (yk3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = yk3Var.getMessagesController().X1(Long.valueOf(yk3Var.I));
                            fg7 messagesController = yk3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = yk3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.d5(j, X1, tL_chatAdminRights, null, false, yk3Var, z2, true, null, runnable, new sd(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        yk3 yk3Var2 = vj3Var.b;
                        if (yk3Var2.H.user_admin_rights != null) {
                            fg7 messagesController2 = yk3Var2.getMessagesController();
                            long j2 = j;
                            yk3Var2.getMessagesController().d5(j2, bgc.h(yk3Var2.getAccountInstance().a).f(), te2.o0(messagesController2.M0(Long.valueOf(j2)).admin_rights, yk3Var2.H.user_admin_rights), null, false, yk3Var2, false, true, null, runnable2, new sd(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new shc(this) {
            public final vj3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                vj3 vj3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        yk3 yk3Var = vj3Var.b;
                        if (yk3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = yk3Var.getMessagesController().X1(Long.valueOf(yk3Var.I));
                            fg7 messagesController = yk3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = yk3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.d5(j, X1, tL_chatAdminRights, null, false, yk3Var, z2, true, null, runnable, new sd(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        yk3 yk3Var2 = vj3Var.b;
                        if (yk3Var2.H.user_admin_rights != null) {
                            fg7 messagesController2 = yk3Var2.getMessagesController();
                            long j2 = j;
                            yk3Var2.getMessagesController().d5(j2, bgc.h(yk3Var2.getAccountInstance().a).f(), te2.o0(messagesController2.M0(Long.valueOf(j2)).admin_rights, yk3Var2.H.user_admin_rights), null, false, yk3Var2, false, true, null, runnable2, new sd(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new u9c(this, hdVar, j, eVarArr, (byte) 3));
    }
}
