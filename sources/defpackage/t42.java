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
public final class t42 implements qmc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public t42(mfb mfbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = mfbVar;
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
                bf8 bf8Var = ((xd8) obj3).a;
                TLRPC.User user = bf8Var.E2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = bf8Var.E2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = bf8Var.k0.f;
                accountInstance = bf8Var.getAccountInstance();
                long j2 = j;
                nga.R(this.c, bf8Var.c1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, bf8Var.p1.a, eVar, this.b);
                bf8Var.C1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                bf8Var.U(z2);
                my6.d0(bf8Var.d2).w0(j2, false);
                return;
            case 2:
                mfb mfbVar = (mfb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                ofb ofbVar = mfbVar.q;
                TLObject c2 = ij7.s1(mfbVar.c).c2(mfbVar.D);
                mfbVar.G = false;
                if (c2 != null) {
                    mfbVar.q(i, list, z);
                    return;
                }
                mfbVar.J = 0;
                mfbVar.H = "";
                bm.r(ofbVar);
                bm.f3(ofbVar);
                return;
            default:
                final ric ricVar = (ric) obj2;
                final u71 u71Var = new u71((boolean[]) obj3, i, (Runnable) obj, (byte) 7);
                if (z) {
                    sic sicVar = ricVar.i;
                    if (ricVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = ij7.s1(sicVar.a).o1(ricVar.c);
                        ConnectionsManager.getInstance(sicVar.a).sendRequestTyped(confirmbotconnection, new yg7(ricVar, u71Var, (byte) 17));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = ricVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(sicVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    ric ricVar2 = ricVar;
                                    ricVar2.getClass();
                                    bm.f3(new qic(ricVar2, tLObject, u71Var, tL_error));
                                    return;
                                case 1:
                                    ric ricVar3 = ricVar;
                                    ricVar3.getClass();
                                    bm.f3(new qic(ricVar3, u71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    ric ricVar4 = ricVar;
                                    ricVar4.getClass();
                                    bm.f3(new qic(ricVar4, u71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                sic sicVar2 = ricVar.i;
                if (ricVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = ij7.s1(sicVar2.a).o1(ricVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(sicVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    ric ricVar2 = ricVar;
                                    ricVar2.getClass();
                                    bm.f3(new qic(ricVar2, tLObject, u71Var, tL_error));
                                    return;
                                case 1:
                                    ric ricVar3 = ricVar;
                                    ricVar3.getClass();
                                    bm.f3(new qic(ricVar3, u71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    ric ricVar4 = ricVar;
                                    ricVar4.getClass();
                                    bm.f3(new qic(ricVar4, u71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = ricVar.b;
                ConnectionsManager.getInstance(sicVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                ric ricVar2 = ricVar;
                                ricVar2.getClass();
                                bm.f3(new qic(ricVar2, tLObject, u71Var, tL_error));
                                return;
                            case 1:
                                ric ricVar3 = ricVar;
                                ricVar3.getClass();
                                bm.f3(new qic(ricVar3, u71Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                ric ricVar4 = ricVar;
                                ricVar4.getClass();
                                bm.f3(new qic(ricVar4, u71Var, tLObject, tL_error, (byte) 0));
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

    public t42(boolean[] zArr, int i, boolean z, ric ricVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = ricVar;
    }
}
