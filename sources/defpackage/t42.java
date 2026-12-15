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
public final class t42 implements cnc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public t42(sfb sfbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = sfbVar;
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
                hf8 hf8Var = ((de8) obj3).a;
                TLRPC.User user = hf8Var.E2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = hf8Var.E2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = hf8Var.k0.f;
                accountInstance = hf8Var.getAccountInstance();
                long j2 = j;
                tga.R(this.c, hf8Var.c1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, hf8Var.p1.a, eVar, this.b);
                hf8Var.C1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                hf8Var.U(z2);
                sy6.d0(hf8Var.d2).w0(j2, false);
                return;
            case 2:
                sfb sfbVar = (sfb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                ufb ufbVar = sfbVar.q;
                TLObject c2 = oj7.s1(sfbVar.c).c2(sfbVar.D);
                sfbVar.G = false;
                if (c2 != null) {
                    sfbVar.q(i, list, z);
                    return;
                }
                sfbVar.J = 0;
                sfbVar.H = "";
                bm.r(ufbVar);
                bm.f3(ufbVar);
                return;
            default:
                final cjc cjcVar = (cjc) obj2;
                final u71 u71Var = new u71((boolean[]) obj3, i, (Runnable) obj, (byte) 7);
                if (z) {
                    djc djcVar = cjcVar.i;
                    if (cjcVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = oj7.s1(djcVar.a).o1(cjcVar.c);
                        ConnectionsManager.getInstance(djcVar.a).sendRequestTyped(confirmbotconnection, new eh7(cjcVar, u71Var, (byte) 17));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = cjcVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(djcVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    cjc cjcVar2 = cjcVar;
                                    cjcVar2.getClass();
                                    bm.f3(new bjc(cjcVar2, tLObject, u71Var, tL_error));
                                    return;
                                case 1:
                                    cjc cjcVar3 = cjcVar;
                                    cjcVar3.getClass();
                                    bm.f3(new bjc(cjcVar3, u71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    cjc cjcVar4 = cjcVar;
                                    cjcVar4.getClass();
                                    bm.f3(new bjc(cjcVar4, u71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                djc djcVar2 = cjcVar.i;
                if (cjcVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = oj7.s1(djcVar2.a).o1(cjcVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(djcVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    cjc cjcVar2 = cjcVar;
                                    cjcVar2.getClass();
                                    bm.f3(new bjc(cjcVar2, tLObject, u71Var, tL_error));
                                    return;
                                case 1:
                                    cjc cjcVar3 = cjcVar;
                                    cjcVar3.getClass();
                                    bm.f3(new bjc(cjcVar3, u71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    cjc cjcVar4 = cjcVar;
                                    cjcVar4.getClass();
                                    bm.f3(new bjc(cjcVar4, u71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = cjcVar.b;
                ConnectionsManager.getInstance(djcVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                cjc cjcVar2 = cjcVar;
                                cjcVar2.getClass();
                                bm.f3(new bjc(cjcVar2, tLObject, u71Var, tL_error));
                                return;
                            case 1:
                                cjc cjcVar3 = cjcVar;
                                cjcVar3.getClass();
                                bm.f3(new bjc(cjcVar3, u71Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                cjc cjcVar4 = cjcVar;
                                cjcVar4.getClass();
                                bm.f3(new bjc(cjcVar4, u71Var, tLObject, tL_error, (byte) 0));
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

    public t42(boolean[] zArr, int i, boolean z, cjc cjcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = cjcVar;
    }
}
