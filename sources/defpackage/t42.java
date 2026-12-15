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
public final class t42 implements zmc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public t42(qfb qfbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = qfbVar;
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
                ((h52) obj3).f0.n((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                return;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                ff8 ff8Var = ((be8) obj3).a;
                TLRPC.User user = ff8Var.E2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = ff8Var.E2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = ff8Var.k0.f;
                accountInstance = ff8Var.getAccountInstance();
                long j2 = j;
                rga.R(this.c, ff8Var.c1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, ff8Var.p1.a, eVar, this.b);
                ff8Var.C1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                ff8Var.U(z2);
                qy6.d0(ff8Var.d2).w0(j2, false);
                return;
            case 2:
                qfb qfbVar = (qfb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                sfb sfbVar = qfbVar.q;
                TLObject c2 = mj7.s1(qfbVar.c).c2(qfbVar.D);
                qfbVar.G = false;
                if (c2 != null) {
                    qfbVar.q(i, list, z);
                    return;
                }
                qfbVar.J = 0;
                qfbVar.H = "";
                bm.r(sfbVar);
                bm.f3(sfbVar);
                return;
            default:
                final ajc ajcVar = (ajc) obj2;
                final u71 u71Var = new u71((boolean[]) obj3, i, (Runnable) obj, (byte) 7);
                if (z) {
                    bjc bjcVar = ajcVar.i;
                    if (ajcVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = mj7.s1(bjcVar.a).o1(ajcVar.c);
                        ConnectionsManager.getInstance(bjcVar.a).sendRequestTyped(confirmbotconnection, new ch7(ajcVar, u71Var, (byte) 17));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = ajcVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(bjcVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    ajc ajcVar2 = ajcVar;
                                    ajcVar2.getClass();
                                    bm.f3(new zic(ajcVar2, tLObject, u71Var, tL_error));
                                    return;
                                case 1:
                                    ajc ajcVar3 = ajcVar;
                                    ajcVar3.getClass();
                                    bm.f3(new zic(ajcVar3, u71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    ajc ajcVar4 = ajcVar;
                                    ajcVar4.getClass();
                                    bm.f3(new zic(ajcVar4, u71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                bjc bjcVar2 = ajcVar.i;
                if (ajcVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = mj7.s1(bjcVar2.a).o1(ajcVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(bjcVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    ajc ajcVar2 = ajcVar;
                                    ajcVar2.getClass();
                                    bm.f3(new zic(ajcVar2, tLObject, u71Var, tL_error));
                                    return;
                                case 1:
                                    ajc ajcVar3 = ajcVar;
                                    ajcVar3.getClass();
                                    bm.f3(new zic(ajcVar3, u71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    ajc ajcVar4 = ajcVar;
                                    ajcVar4.getClass();
                                    bm.f3(new zic(ajcVar4, u71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = ajcVar.b;
                ConnectionsManager.getInstance(bjcVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                ajc ajcVar2 = ajcVar;
                                ajcVar2.getClass();
                                bm.f3(new zic(ajcVar2, tLObject, u71Var, tL_error));
                                return;
                            case 1:
                                ajc ajcVar3 = ajcVar;
                                ajcVar3.getClass();
                                bm.f3(new zic(ajcVar3, u71Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                ajc ajcVar4 = ajcVar;
                                ajcVar4.getClass();
                                bm.f3(new zic(ajcVar4, u71Var, tLObject, tL_error, (byte) 0));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public t42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public t42(boolean[] zArr, int i, boolean z, ajc ajcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = ajcVar;
    }
}
