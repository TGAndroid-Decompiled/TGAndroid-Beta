package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bp3 implements ep5 {
    public final ef a;
    public final eq3 b;

    public bp3(eq3 eq3Var, ef efVar) {
        this.b = eq3Var;
        this.a = efVar;
    }

    @Override
    public final void a(fp5 fp5Var, final long j) {
        final e[] eVarArr = {fp5Var, null};
        cxc cxcVar = new cxc(this) {
            public final bp3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                bp3 bp3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        eq3 eq3Var = bp3Var.b;
                        Boolean bool = eq3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", eq3Var.K.has_username.booleanValue());
                            jl1 jl1Var = new jl1(bundle);
                            jl1Var.x0 = new nc2(runnable, (byte) 18);
                            eq3Var.presentFragment(jl1Var);
                            eVarArr2[1] = jl1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        eq3 eq3Var2 = bp3Var.b;
                        eq3Var2.u5(eq3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new bk3(bp3Var, eVarArr2, (byte) 6));
                        return;
                }
            }
        };
        cxc cxcVar2 = new cxc(this) {
            public final bp3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                bp3 bp3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        eq3 eq3Var = bp3Var.b;
                        Boolean bool = eq3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", eq3Var.K.has_username.booleanValue());
                            jl1 jl1Var = new jl1(bundle);
                            jl1Var.x0 = new nc2(runnable, (byte) 18);
                            eq3Var.presentFragment(jl1Var);
                            eVarArr2[1] = jl1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        eq3 eq3Var2 = bp3Var.b;
                        eq3Var2.u5(eq3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new bk3(bp3Var, eVarArr2, (byte) 6));
                        return;
                }
            }
        };
        ef efVar = this.a;
        Utilities.u(0, cxcVar, cxcVar2, new moc(this, efVar, j, (byte) 2), new cxc(this) {
            public final bp3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                bp3 bp3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        eq3 eq3Var = bp3Var.b;
                        if (eq3Var.K.bot_admin_rights != null) {
                            TLRPC.User b2 = eq3Var.getMessagesController().b2(Long.valueOf(eq3Var.L));
                            cq7 messagesController = eq3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = eq3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.j5(j, b2, tL_chatAdminRights, null, false, eq3Var, z2, true, null, runnable, new qf(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        eq3 eq3Var2 = bp3Var.b;
                        if (eq3Var2.K.user_admin_rights != null) {
                            cq7 messagesController2 = eq3Var2.getMessagesController();
                            long j2 = j;
                            eq3Var2.getMessagesController().j5(j2, yuc.h(eq3Var2.getAccountInstance().a).f(), bi2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, eq3Var2.K.user_admin_rights), null, false, eq3Var2, false, true, null, runnable2, new qf(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new cxc(this) {
            public final bp3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                bp3 bp3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        eq3 eq3Var = bp3Var.b;
                        if (eq3Var.K.bot_admin_rights != null) {
                            TLRPC.User b2 = eq3Var.getMessagesController().b2(Long.valueOf(eq3Var.L));
                            cq7 messagesController = eq3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = eq3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.j5(j, b2, tL_chatAdminRights, null, false, eq3Var, z2, true, null, runnable, new qf(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        eq3 eq3Var2 = bp3Var.b;
                        if (eq3Var2.K.user_admin_rights != null) {
                            cq7 messagesController2 = eq3Var2.getMessagesController();
                            long j2 = j;
                            eq3Var2.getMessagesController().j5(j2, yuc.h(eq3Var2.getAccountInstance().a).f(), bi2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, eq3Var2.K.user_admin_rights), null, false, eq3Var2, false, true, null, runnable2, new qf(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new ooc(this, efVar, j, eVarArr, (byte) 3));
    }
}
