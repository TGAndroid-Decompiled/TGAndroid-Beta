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
public final class o42 implements pic {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public o42(kbb kbbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = kbbVar;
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
                ((c52) obj3).f0.n((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                return;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                nb8 nb8Var = ((ia8) obj3).a;
                TLRPC.User user = nb8Var.X2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = nb8Var.X2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = nb8Var.D0.f;
                accountInstance = nb8Var.getAccountInstance();
                long j2 = j;
                cda.R(this.c, nb8Var.v1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, nb8Var.I1.a, eVar, this.b);
                nb8Var.V1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                nb8Var.c0(z2);
                gw6.d0(nb8Var.w2).w0(j2, false);
                return;
            case 2:
                kbb kbbVar = (kbb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                mbb mbbVar = kbbVar.q;
                TLObject c2 = yg7.s1(kbbVar.c).c2(kbbVar.D);
                kbbVar.G = false;
                if (c2 != null) {
                    kbbVar.q(i, list, z);
                    return;
                }
                kbbVar.J = 0;
                kbbVar.H = "";
                ol.r(mbbVar);
                ol.d3(mbbVar);
                return;
            default:
                final tec tecVar = (tec) obj2;
                final g71 g71Var = new g71((boolean[]) obj3, i, (Runnable) obj, (byte) 8);
                if (z) {
                    uec uecVar = tecVar.i;
                    if (tecVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = yg7.s1(uecVar.a).o1(tecVar.c);
                        ConnectionsManager.getInstance(uecVar.a).sendRequestTyped(confirmbotconnection, new le7(tecVar, g71Var, (byte) 17));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = tecVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(uecVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    tec tecVar2 = tecVar;
                                    tecVar2.getClass();
                                    ol.d3(new sec(tecVar2, tLObject, g71Var, tL_error));
                                    return;
                                case 1:
                                    tec tecVar3 = tecVar;
                                    tecVar3.getClass();
                                    ol.d3(new sec(tecVar3, g71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    tec tecVar4 = tecVar;
                                    tecVar4.getClass();
                                    ol.d3(new sec(tecVar4, g71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                uec uecVar2 = tecVar.i;
                if (tecVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = yg7.s1(uecVar2.a).o1(tecVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(uecVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    tec tecVar2 = tecVar;
                                    tecVar2.getClass();
                                    ol.d3(new sec(tecVar2, tLObject, g71Var, tL_error));
                                    return;
                                case 1:
                                    tec tecVar3 = tecVar;
                                    tecVar3.getClass();
                                    ol.d3(new sec(tecVar3, g71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    tec tecVar4 = tecVar;
                                    tecVar4.getClass();
                                    ol.d3(new sec(tecVar4, g71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tecVar.b;
                ConnectionsManager.getInstance(uecVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                tec tecVar2 = tecVar;
                                tecVar2.getClass();
                                ol.d3(new sec(tecVar2, tLObject, g71Var, tL_error));
                                return;
                            case 1:
                                tec tecVar3 = tecVar;
                                tecVar3.getClass();
                                ol.d3(new sec(tecVar3, g71Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                tec tecVar4 = tecVar;
                                tecVar4.getClass();
                                ol.d3(new sec(tecVar4, g71Var, tLObject, tL_error, (byte) 0));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public o42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public o42(boolean[] zArr, int i, boolean z, tec tecVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = tecVar;
    }
}
