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
public final class o42 implements qic {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public o42(lbb lbbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = lbbVar;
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
                ob8 ob8Var = ((ja8) obj3).a;
                TLRPC.User user = ob8Var.X2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = ob8Var.X2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = ob8Var.D0.f;
                accountInstance = ob8Var.getAccountInstance();
                long j2 = j;
                dda.R(this.c, ob8Var.v1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, ob8Var.I1.a, eVar, this.b);
                ob8Var.V1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                ob8Var.c0(z2);
                hw6.d0(ob8Var.w2).w0(j2, false);
                return;
            case 2:
                lbb lbbVar = (lbb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                nbb nbbVar = lbbVar.q;
                TLObject c2 = zg7.s1(lbbVar.c).c2(lbbVar.D);
                lbbVar.G = false;
                if (c2 != null) {
                    lbbVar.q(i, list, z);
                    return;
                }
                lbbVar.J = 0;
                lbbVar.H = "";
                ol.r(nbbVar);
                ol.d3(nbbVar);
                return;
            default:
                final uec uecVar = (uec) obj2;
                final g71 g71Var = new g71((boolean[]) obj3, i, (Runnable) obj, (byte) 8);
                if (z) {
                    vec vecVar = uecVar.i;
                    if (uecVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = zg7.s1(vecVar.a).o1(uecVar.c);
                        ConnectionsManager.getInstance(vecVar.a).sendRequestTyped(confirmbotconnection, new me7(uecVar, g71Var, (byte) 17));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = uecVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(vecVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    uec uecVar2 = uecVar;
                                    uecVar2.getClass();
                                    ol.d3(new tec(uecVar2, tLObject, g71Var, tL_error));
                                    return;
                                case 1:
                                    uec uecVar3 = uecVar;
                                    uecVar3.getClass();
                                    ol.d3(new tec(uecVar3, g71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    uec uecVar4 = uecVar;
                                    uecVar4.getClass();
                                    ol.d3(new tec(uecVar4, g71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                vec vecVar2 = uecVar.i;
                if (uecVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = zg7.s1(vecVar2.a).o1(uecVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(vecVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    uec uecVar2 = uecVar;
                                    uecVar2.getClass();
                                    ol.d3(new tec(uecVar2, tLObject, g71Var, tL_error));
                                    return;
                                case 1:
                                    uec uecVar3 = uecVar;
                                    uecVar3.getClass();
                                    ol.d3(new tec(uecVar3, g71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    uec uecVar4 = uecVar;
                                    uecVar4.getClass();
                                    ol.d3(new tec(uecVar4, g71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = uecVar.b;
                ConnectionsManager.getInstance(vecVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                uec uecVar2 = uecVar;
                                uecVar2.getClass();
                                ol.d3(new tec(uecVar2, tLObject, g71Var, tL_error));
                                return;
                            case 1:
                                uec uecVar3 = uecVar;
                                uecVar3.getClass();
                                ol.d3(new tec(uecVar3, g71Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                uec uecVar4 = uecVar;
                                uecVar4.getClass();
                                ol.d3(new tec(uecVar4, g71Var, tLObject, tL_error, (byte) 0));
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

    public o42(boolean[] zArr, int i, boolean z, uec uecVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = uecVar;
    }
}
