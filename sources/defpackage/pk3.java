package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pk3 implements sg5 {
    public final qd a;
    public final sl3 b;

    public pk3(sl3 sl3Var, qd qdVar) {
        this.b = sl3Var;
        this.a = qdVar;
    }

    @Override
    public final void a(tg5 tg5Var, final long j) {
        final e[] eVarArr = {tg5Var, null};
        qic qicVar = new qic(this) {
            public final pk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                pk3 pk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        sl3 sl3Var = pk3Var.b;
                        Boolean bool = sl3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", sl3Var.H.has_username.booleanValue());
                            ij1 ij1Var = new ij1(bundle);
                            ij1Var.v0 = new ca2(runnable, (byte) 18);
                            sl3Var.presentFragment(ij1Var);
                            eVarArr2[1] = ij1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        sl3 sl3Var2 = pk3Var.b;
                        sl3Var2.m5(sl3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new vi3(pk3Var, eVarArr2, (byte) 4));
                        return;
                }
            }
        };
        qic qicVar2 = new qic(this) {
            public final pk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                pk3 pk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        sl3 sl3Var = pk3Var.b;
                        Boolean bool = sl3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", sl3Var.H.has_username.booleanValue());
                            ij1 ij1Var = new ij1(bundle);
                            ij1Var.v0 = new ca2(runnable, (byte) 18);
                            sl3Var.presentFragment(ij1Var);
                            eVarArr2[1] = ij1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        sl3 sl3Var2 = pk3Var.b;
                        sl3Var2.m5(sl3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new vi3(pk3Var, eVarArr2, (byte) 4));
                        return;
                }
            }
        };
        qd qdVar = this.a;
        Utilities.u(0, qicVar, qicVar2, new oac(this, qdVar, j, (byte) 2), new qic(this) {
            public final pk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                pk3 pk3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        sl3 sl3Var = pk3Var.b;
                        if (sl3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = sl3Var.getMessagesController().X1(Long.valueOf(sl3Var.I));
                            ah7 messagesController = sl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = sl3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, sl3Var, z2, true, null, runnable, new be(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        sl3 sl3Var2 = pk3Var.b;
                        if (sl3Var2.H.user_admin_rights != null) {
                            ah7 messagesController2 = sl3Var2.getMessagesController();
                            long j2 = j;
                            sl3Var2.getMessagesController().e5(j2, ygc.h(sl3Var2.getAccountInstance().a).f(), hf2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, sl3Var2.H.user_admin_rights), null, false, sl3Var2, false, true, null, runnable2, new be(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new qic(this) {
            public final pk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                pk3 pk3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        sl3 sl3Var = pk3Var.b;
                        if (sl3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = sl3Var.getMessagesController().X1(Long.valueOf(sl3Var.I));
                            ah7 messagesController = sl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = sl3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, sl3Var, z2, true, null, runnable, new be(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        sl3 sl3Var2 = pk3Var.b;
                        if (sl3Var2.H.user_admin_rights != null) {
                            ah7 messagesController2 = sl3Var2.getMessagesController();
                            long j2 = j;
                            sl3Var2.getMessagesController().e5(j2, ygc.h(sl3Var2.getAccountInstance().a).f(), hf2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, sl3Var2.H.user_admin_rights), null, false, sl3Var2, false, true, null, runnable2, new be(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new qac(this, qdVar, j, eVarArr, (byte) 3));
    }
}
