package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class v52 implements yvc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public v52(jnb jnbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = jnbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override
    public final void a(Object obj) {
        long j;
        String str;
        k5 accountInstance;
        byte b = this.a;
        boolean z = this.b;
        int i = this.c;
        boolean z2 = true;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((j62) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                return;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                xl8 xl8Var = ((uk8) obj3).a;
                TLRPC.User user = xl8Var.H2.getAdapter().A0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = xl8Var.H2.getAdapter().A0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = xl8Var.n0.f;
                accountInstance = xl8Var.getAccountInstance();
                long j2 = j;
                noa.R(this.c, xl8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, xl8Var.s1.a, eVar, this.b);
                xl8Var.F1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                xl8Var.U(z2);
                l47.d0(xl8Var.g2).w0(j2, false);
                return;
            case 2:
                jnb jnbVar = (jnb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                lnb lnbVar = jnbVar.q;
                TLObject c2 = ep7.s1(jnbVar.c).c2(jnbVar.D);
                jnbVar.G = false;
                if (c2 != null) {
                    jnbVar.q(i, list, z);
                    return;
                }
                jnbVar.J = 0;
                jnbVar.H = "";
                cm.r(lnbVar);
                cm.f3(lnbVar);
                return;
            default:
                final rrc rrcVar = (rrc) obj2;
                final l81 l81Var = new l81((boolean[]) obj3, i, (Runnable) obj, (byte) 7);
                if (z) {
                    src srcVar = rrcVar.i;
                    if (rrcVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = ep7.s1(srcVar.a).o1(rrcVar.c);
                        ConnectionsManager.getInstance(srcVar.a).sendRequestTyped(confirmbotconnection, new tm7(rrcVar, l81Var, (byte) 17));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = rrcVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(srcVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    rrc rrcVar2 = rrcVar;
                                    rrcVar2.getClass();
                                    cm.f3(new qrc(rrcVar2, tLObject, l81Var, tL_error));
                                    return;
                                case 1:
                                    rrc rrcVar3 = rrcVar;
                                    rrcVar3.getClass();
                                    cm.f3(new qrc(rrcVar3, l81Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    rrc rrcVar4 = rrcVar;
                                    rrcVar4.getClass();
                                    cm.f3(new qrc(rrcVar4, l81Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                src srcVar2 = rrcVar.i;
                if (rrcVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = ep7.s1(srcVar2.a).o1(rrcVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(srcVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    rrc rrcVar2 = rrcVar;
                                    rrcVar2.getClass();
                                    cm.f3(new qrc(rrcVar2, tLObject, l81Var, tL_error));
                                    return;
                                case 1:
                                    rrc rrcVar3 = rrcVar;
                                    rrcVar3.getClass();
                                    cm.f3(new qrc(rrcVar3, l81Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    rrc rrcVar4 = rrcVar;
                                    rrcVar4.getClass();
                                    cm.f3(new qrc(rrcVar4, l81Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = rrcVar.b;
                ConnectionsManager.getInstance(srcVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                rrc rrcVar2 = rrcVar;
                                rrcVar2.getClass();
                                cm.f3(new qrc(rrcVar2, tLObject, l81Var, tL_error));
                                return;
                            case 1:
                                rrc rrcVar3 = rrcVar;
                                rrcVar3.getClass();
                                cm.f3(new qrc(rrcVar3, l81Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                rrc rrcVar4 = rrcVar;
                                rrcVar4.getClass();
                                cm.f3(new qrc(rrcVar4, l81Var, tLObject, tL_error, (byte) 0));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public v52(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public v52(boolean[] zArr, int i, boolean z, rrc rrcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = rrcVar;
    }
}
