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
public final class h42 implements rfc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public h42(n8b n8bVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = n8bVar;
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
                ((v42) obj3).R.m((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                return;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                x88 x88Var = ((s78) obj3).a;
                TLRPC.User user = x88Var.T2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = x88Var.T2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = x88Var.z0.f;
                accountInstance = x88Var.getAccountInstance();
                long j2 = j;
                jaa.R(this.c, x88Var.r1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, x88Var.E1.a, eVar, this.b);
                x88Var.R1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                x88Var.a0(z2);
                iu6.d0(x88Var.s2).w0(j2, false);
                return;
            case 2:
                n8b n8bVar = (n8b) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                p8b p8bVar = n8bVar.q;
                TLObject d2 = ye7.t1(n8bVar.c).d2(n8bVar.D);
                n8bVar.G = false;
                if (d2 != null) {
                    n8bVar.q(i, list, z);
                    return;
                }
                n8bVar.J = 0;
                n8bVar.H = "";
                hm.r(p8bVar);
                hm.c3(p8bVar);
                return;
            default:
                final wbc wbcVar = (wbc) obj2;
                final i71 i71Var = new i71((boolean[]) obj3, i, (Runnable) obj, (byte) 7);
                if (z) {
                    xbc xbcVar = wbcVar.i;
                    if (wbcVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = ye7.t1(xbcVar.a).p1(wbcVar.c);
                        ConnectionsManager.getInstance(xbcVar.a).sendRequestTyped(confirmbotconnection, new yb7(wbcVar, i71Var, (byte) 18));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = wbcVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(xbcVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    wbc wbcVar2 = wbcVar;
                                    wbcVar2.getClass();
                                    hm.c3(new vbc(wbcVar2, tLObject, i71Var, tL_error));
                                    return;
                                case 1:
                                    wbc wbcVar3 = wbcVar;
                                    wbcVar3.getClass();
                                    hm.c3(new vbc(wbcVar3, i71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    wbc wbcVar4 = wbcVar;
                                    wbcVar4.getClass();
                                    hm.c3(new vbc(wbcVar4, i71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                xbc xbcVar2 = wbcVar.i;
                if (wbcVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = ye7.t1(xbcVar2.a).p1(wbcVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(xbcVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    wbc wbcVar2 = wbcVar;
                                    wbcVar2.getClass();
                                    hm.c3(new vbc(wbcVar2, tLObject, i71Var, tL_error));
                                    return;
                                case 1:
                                    wbc wbcVar3 = wbcVar;
                                    wbcVar3.getClass();
                                    hm.c3(new vbc(wbcVar3, i71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    wbc wbcVar4 = wbcVar;
                                    wbcVar4.getClass();
                                    hm.c3(new vbc(wbcVar4, i71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = wbcVar.b;
                ConnectionsManager.getInstance(xbcVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                wbc wbcVar2 = wbcVar;
                                wbcVar2.getClass();
                                hm.c3(new vbc(wbcVar2, tLObject, i71Var, tL_error));
                                return;
                            case 1:
                                wbc wbcVar3 = wbcVar;
                                wbcVar3.getClass();
                                hm.c3(new vbc(wbcVar3, i71Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                wbc wbcVar4 = wbcVar;
                                wbcVar4.getClass();
                                hm.c3(new vbc(wbcVar4, i71Var, tLObject, tL_error, (byte) 0));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public h42(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public h42(boolean[] zArr, int i, boolean z, wbc wbcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = wbcVar;
    }
}
