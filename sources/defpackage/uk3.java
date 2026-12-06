package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class uk3 implements fh5 {
    public final wd a;
    public final xl3 b;

    public uk3(xl3 xl3Var, wd wdVar) {
        this.b = xl3Var;
        this.a = wdVar;
    }

    @Override
    public final void a(gh5 gh5Var, final long j) {
        final e[] eVarArr = {gh5Var, null};
        mkc mkcVar = new mkc(this) {
            public final uk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                uk3 uk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        xl3 xl3Var = uk3Var.b;
                        Boolean bool = xl3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", xl3Var.H.has_username.booleanValue());
                            nj1 nj1Var = new nj1(bundle);
                            nj1Var.v0 = new ga2(runnable, (byte) 18);
                            xl3Var.presentFragment(nj1Var);
                            eVarArr2[1] = nj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        xl3 xl3Var2 = uk3Var.b;
                        xl3Var2.m5(xl3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new aj3(uk3Var, eVarArr2, (byte) 4));
                        return;
                }
            }
        };
        mkc mkcVar2 = new mkc(this) {
            public final uk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                uk3 uk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        xl3 xl3Var = uk3Var.b;
                        Boolean bool = xl3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", xl3Var.H.has_username.booleanValue());
                            nj1 nj1Var = new nj1(bundle);
                            nj1Var.v0 = new ga2(runnable, (byte) 18);
                            xl3Var.presentFragment(nj1Var);
                            eVarArr2[1] = nj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        xl3 xl3Var2 = uk3Var.b;
                        xl3Var2.m5(xl3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new aj3(uk3Var, eVarArr2, (byte) 4));
                        return;
                }
            }
        };
        wd wdVar = this.a;
        Utilities.u(0, mkcVar, mkcVar2, new hcc(this, wdVar, j, (byte) 2), new mkc(this) {
            public final uk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                uk3 uk3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        xl3 xl3Var = uk3Var.b;
                        if (xl3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = xl3Var.getMessagesController().X1(Long.valueOf(xl3Var.I));
                            qh7 messagesController = xl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = xl3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, xl3Var, z2, true, null, runnable, new he(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        xl3 xl3Var2 = uk3Var.b;
                        if (xl3Var2.H.user_admin_rights != null) {
                            qh7 messagesController2 = xl3Var2.getMessagesController();
                            long j2 = j;
                            xl3Var2.getMessagesController().e5(j2, uic.h(xl3Var2.getAccountInstance().a).f(), lf2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, xl3Var2.H.user_admin_rights), null, false, xl3Var2, false, true, null, runnable2, new he(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new mkc(this) {
            public final uk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                uk3 uk3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        xl3 xl3Var = uk3Var.b;
                        if (xl3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = xl3Var.getMessagesController().X1(Long.valueOf(xl3Var.I));
                            qh7 messagesController = xl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = xl3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, xl3Var, z2, true, null, runnable, new he(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        xl3 xl3Var2 = uk3Var.b;
                        if (xl3Var2.H.user_admin_rights != null) {
                            qh7 messagesController2 = xl3Var2.getMessagesController();
                            long j2 = j;
                            xl3Var2.getMessagesController().e5(j2, uic.h(xl3Var2.getAccountInstance().a).f(), lf2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, xl3Var2.H.user_admin_rights), null, false, xl3Var2, false, true, null, runnable2, new he(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new jcc(this, wdVar, j, eVarArr, (byte) 3));
    }
}
