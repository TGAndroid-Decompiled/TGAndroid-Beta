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
public final class t42 implements xkc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public t42(aeb aebVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = aebVar;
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
                zd8 zd8Var = ((vc8) obj3).a;
                TLRPC.User user = zd8Var.D2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = zd8Var.D2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = zd8Var.j0.f;
                accountInstance = zd8Var.getAccountInstance();
                long j2 = j;
                ifa.R(this.c, zd8Var.b1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, zd8Var.o1.a, eVar, this.b);
                zd8Var.B1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                zd8Var.U(z2);
                rx6.d0(zd8Var.c2).w0(j2, false);
                return;
            case 2:
                aeb aebVar = (aeb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                ceb cebVar = aebVar.q;
                TLObject c2 = li7.s1(aebVar.c).c2(aebVar.D);
                aebVar.G = false;
                if (c2 != null) {
                    aebVar.q(i, list, z);
                    return;
                }
                aebVar.J = 0;
                aebVar.H = "";
                am.r(cebVar);
                am.f3(cebVar);
                return;
            default:
                final ygc ygcVar = (ygc) obj2;
                final r71 r71Var = new r71((boolean[]) obj3, i, (Runnable) obj, (byte) 7);
                if (z) {
                    zgc zgcVar = ygcVar.i;
                    if (ygcVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = li7.s1(zgcVar.a).o1(ygcVar.c);
                        ConnectionsManager.getInstance(zgcVar.a).sendRequestTyped(confirmbotconnection, new yf7(ygcVar, r71Var, (byte) 17));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = ygcVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(zgcVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    ygc ygcVar2 = ygcVar;
                                    ygcVar2.getClass();
                                    am.f3(new xgc(ygcVar2, tLObject, r71Var, tL_error));
                                    return;
                                case 1:
                                    ygc ygcVar3 = ygcVar;
                                    ygcVar3.getClass();
                                    am.f3(new xgc(ygcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    ygc ygcVar4 = ygcVar;
                                    ygcVar4.getClass();
                                    am.f3(new xgc(ygcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                zgc zgcVar2 = ygcVar.i;
                if (ygcVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = li7.s1(zgcVar2.a).o1(ygcVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(zgcVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    ygc ygcVar2 = ygcVar;
                                    ygcVar2.getClass();
                                    am.f3(new xgc(ygcVar2, tLObject, r71Var, tL_error));
                                    return;
                                case 1:
                                    ygc ygcVar3 = ygcVar;
                                    ygcVar3.getClass();
                                    am.f3(new xgc(ygcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    ygc ygcVar4 = ygcVar;
                                    ygcVar4.getClass();
                                    am.f3(new xgc(ygcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = ygcVar.b;
                ConnectionsManager.getInstance(zgcVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                ygc ygcVar2 = ygcVar;
                                ygcVar2.getClass();
                                am.f3(new xgc(ygcVar2, tLObject, r71Var, tL_error));
                                return;
                            case 1:
                                ygc ygcVar3 = ygcVar;
                                ygcVar3.getClass();
                                am.f3(new xgc(ygcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                ygc ygcVar4 = ygcVar;
                                ygcVar4.getClass();
                                am.f3(new xgc(ygcVar4, r71Var, tLObject, tL_error, (byte) 0));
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

    public t42(boolean[] zArr, int i, boolean z, ygc ygcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = ygcVar;
    }
}
