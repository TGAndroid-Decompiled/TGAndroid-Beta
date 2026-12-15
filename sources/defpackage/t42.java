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
public final class t42 implements xmc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public t42(pfb pfbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = pfbVar;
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
                ef8 ef8Var = ((ae8) obj3).a;
                TLRPC.User user = ef8Var.E2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = ef8Var.E2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = ef8Var.k0.f;
                accountInstance = ef8Var.getAccountInstance();
                long j2 = j;
                qga.R(this.c, ef8Var.c1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, ef8Var.p1.a, eVar, this.b);
                ef8Var.C1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                ef8Var.U(z2);
                py6.d0(ef8Var.d2).w0(j2, false);
                return;
            case 2:
                pfb pfbVar = (pfb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                rfb rfbVar = pfbVar.q;
                TLObject c2 = lj7.s1(pfbVar.c).c2(pfbVar.D);
                pfbVar.G = false;
                if (c2 != null) {
                    pfbVar.q(i, list, z);
                    return;
                }
                pfbVar.J = 0;
                pfbVar.H = "";
                bm.r(rfbVar);
                bm.f3(rfbVar);
                return;
            default:
                final yic yicVar = (yic) obj2;
                final u71 u71Var = new u71((boolean[]) obj3, i, (Runnable) obj, (byte) 7);
                if (z) {
                    zic zicVar = yicVar.i;
                    if (yicVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = lj7.s1(zicVar.a).o1(yicVar.c);
                        ConnectionsManager.getInstance(zicVar.a).sendRequestTyped(confirmbotconnection, new bh7(yicVar, u71Var, (byte) 17));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = yicVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(zicVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    yic yicVar2 = yicVar;
                                    yicVar2.getClass();
                                    bm.f3(new xic(yicVar2, tLObject, u71Var, tL_error));
                                    return;
                                case 1:
                                    yic yicVar3 = yicVar;
                                    yicVar3.getClass();
                                    bm.f3(new xic(yicVar3, u71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    yic yicVar4 = yicVar;
                                    yicVar4.getClass();
                                    bm.f3(new xic(yicVar4, u71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                zic zicVar2 = yicVar.i;
                if (yicVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = lj7.s1(zicVar2.a).o1(yicVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(zicVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    yic yicVar2 = yicVar;
                                    yicVar2.getClass();
                                    bm.f3(new xic(yicVar2, tLObject, u71Var, tL_error));
                                    return;
                                case 1:
                                    yic yicVar3 = yicVar;
                                    yicVar3.getClass();
                                    bm.f3(new xic(yicVar3, u71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    yic yicVar4 = yicVar;
                                    yicVar4.getClass();
                                    bm.f3(new xic(yicVar4, u71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = yicVar.b;
                ConnectionsManager.getInstance(zicVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                yic yicVar2 = yicVar;
                                yicVar2.getClass();
                                bm.f3(new xic(yicVar2, tLObject, u71Var, tL_error));
                                return;
                            case 1:
                                yic yicVar3 = yicVar;
                                yicVar3.getClass();
                                bm.f3(new xic(yicVar3, u71Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                yic yicVar4 = yicVar;
                                yicVar4.getClass();
                                bm.f3(new xic(yicVar4, u71Var, tLObject, tL_error, (byte) 0));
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

    public t42(boolean[] zArr, int i, boolean z, yic yicVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = yicVar;
    }
}
