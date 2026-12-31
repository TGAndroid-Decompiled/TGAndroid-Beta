package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jk3 implements pg5 {
    public final bf a;
    public final jl3 b;

    public jk3(jl3 jl3Var, bf bfVar) {
        this.b = jl3Var;
        this.a = bfVar;
    }

    @Override
    public final void h(qg5 qg5Var, final long j) {
        final e[] eVarArr = {qg5Var, null};
        yjf yjfVar = new yjf(this) {
            public final jk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                jk3 jk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        jl3 jl3Var = jk3Var.b;
                        Boolean bool = jl3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", jl3Var.K.has_username.booleanValue());
                            ej1 ej1Var = new ej1(bundle);
                            ej1Var.x0 = new z82(runnable, (byte) 18);
                            jl3Var.presentFragment(ej1Var);
                            eVarArr2[1] = ej1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        jl3 jl3Var2 = jk3Var.b;
                        jl3Var2.w5(jl3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new jf3(jk3Var, eVarArr2, (byte) 6));
                        return;
                }
            }
        };
        yjf yjfVar2 = new yjf(this) {
            public final jk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                jk3 jk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        jl3 jl3Var = jk3Var.b;
                        Boolean bool = jl3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", jl3Var.K.has_username.booleanValue());
                            ej1 ej1Var = new ej1(bundle);
                            ej1Var.x0 = new z82(runnable, (byte) 18);
                            jl3Var.presentFragment(ej1Var);
                            eVarArr2[1] = ej1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        jl3 jl3Var2 = jk3Var.b;
                        jl3Var2.w5(jl3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new jf3(jk3Var, eVarArr2, (byte) 6));
                        return;
                }
            }
        };
        bf bfVar = this.a;
        Utilities.v(0, yjfVar, yjfVar2, new qbf(this, bfVar, j, (byte) 2), new yjf(this) {
            public final jk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                jk3 jk3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        jl3 jl3Var = jk3Var.b;
                        if (jl3Var.K.bot_admin_rights != null) {
                            s8d b2 = jl3Var.getMessagesController().b2(Long.valueOf(jl3Var.L));
                            gg7 messagesController = jl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = jl3Var.K;
                            jqb jqbVar = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.i5(j, b2, jqbVar, null, false, jl3Var, z2, true, null, runnable, new eg(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        jl3 jl3Var2 = jk3Var.b;
                        if (jl3Var2.K.user_admin_rights != null) {
                            gg7 messagesController2 = jl3Var2.getMessagesController();
                            long j2 = j;
                            jl3Var2.getMessagesController().i5(j2, zhf.h(jl3Var2.getAccountInstance().a).f(), ce2.w0(messagesController2.O0(Long.valueOf(j2)).admin_rights, jl3Var2.K.user_admin_rights), null, false, jl3Var2, false, true, null, runnable2, new eg(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new yjf(this) {
            public final jk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                jk3 jk3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        jl3 jl3Var = jk3Var.b;
                        if (jl3Var.K.bot_admin_rights != null) {
                            s8d b2 = jl3Var.getMessagesController().b2(Long.valueOf(jl3Var.L));
                            gg7 messagesController = jl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = jl3Var.K;
                            jqb jqbVar = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.i5(j, b2, jqbVar, null, false, jl3Var, z2, true, null, runnable, new eg(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        jl3 jl3Var2 = jk3Var.b;
                        if (jl3Var2.K.user_admin_rights != null) {
                            gg7 messagesController2 = jl3Var2.getMessagesController();
                            long j2 = j;
                            jl3Var2.getMessagesController().i5(j2, zhf.h(jl3Var2.getAccountInstance().a).f(), ce2.w0(messagesController2.O0(Long.valueOf(j2)).admin_rights, jl3Var2.K.user_admin_rights), null, false, jl3Var2, false, true, null, runnable2, new eg(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new sbf(this, bfVar, j, eVarArr, (byte) 3));
    }
}
