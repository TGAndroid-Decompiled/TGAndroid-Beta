package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ok3 implements zg5 {
    public final qd a;
    public final rl3 b;

    public ok3(rl3 rl3Var, qd qdVar) {
        this.b = rl3Var;
        this.a = qdVar;
    }

    @Override
    public final void a(ah5 ah5Var, final long j) {
        final e[] eVarArr = {ah5Var, null};
        fkc fkcVar = new fkc(this) {
            public final ok3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                ok3 ok3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        rl3 rl3Var = ok3Var.b;
                        Boolean bool = rl3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", rl3Var.H.has_username.booleanValue());
                            hj1 hj1Var = new hj1(bundle);
                            hj1Var.v0 = new ba2(runnable, (byte) 18);
                            rl3Var.presentFragment(hj1Var);
                            eVarArr2[1] = hj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        rl3 rl3Var2 = ok3Var.b;
                        rl3Var2.m5(rl3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new ui3(ok3Var, eVarArr2, (byte) 4));
                        return;
                }
            }
        };
        fkc fkcVar2 = new fkc(this) {
            public final ok3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                ok3 ok3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        rl3 rl3Var = ok3Var.b;
                        Boolean bool = rl3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", rl3Var.H.has_username.booleanValue());
                            hj1 hj1Var = new hj1(bundle);
                            hj1Var.v0 = new ba2(runnable, (byte) 18);
                            rl3Var.presentFragment(hj1Var);
                            eVarArr2[1] = hj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        rl3 rl3Var2 = ok3Var.b;
                        rl3Var2.m5(rl3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new ui3(ok3Var, eVarArr2, (byte) 4));
                        return;
                }
            }
        };
        qd qdVar = this.a;
        Utilities.u(0, fkcVar, fkcVar2, new bcc(this, qdVar, j, (byte) 2), new fkc(this) {
            public final ok3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                ok3 ok3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        rl3 rl3Var = ok3Var.b;
                        if (rl3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = rl3Var.getMessagesController().X1(Long.valueOf(rl3Var.I));
                            kh7 messagesController = rl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = rl3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, rl3Var, z2, true, null, runnable, new be(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        rl3 rl3Var2 = ok3Var.b;
                        if (rl3Var2.H.user_admin_rights != null) {
                            kh7 messagesController2 = rl3Var2.getMessagesController();
                            long j2 = j;
                            rl3Var2.getMessagesController().e5(j2, nic.h(rl3Var2.getAccountInstance().a).f(), gf2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, rl3Var2.H.user_admin_rights), null, false, rl3Var2, false, true, null, runnable2, new be(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new fkc(this) {
            public final ok3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                ok3 ok3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        rl3 rl3Var = ok3Var.b;
                        if (rl3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = rl3Var.getMessagesController().X1(Long.valueOf(rl3Var.I));
                            kh7 messagesController = rl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = rl3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, rl3Var, z2, true, null, runnable, new be(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        rl3 rl3Var2 = ok3Var.b;
                        if (rl3Var2.H.user_admin_rights != null) {
                            kh7 messagesController2 = rl3Var2.getMessagesController();
                            long j2 = j;
                            rl3Var2.getMessagesController().e5(j2, nic.h(rl3Var2.getAccountInstance().a).f(), gf2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, rl3Var2.H.user_admin_rights), null, false, rl3Var2, false, true, null, runnable2, new be(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new dcc(this, qdVar, j, eVarArr, (byte) 3));
    }
}
