package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_changeAuthorizationSettings;
import org.telegram.tlgen.TLMethod_account_confirmBotConnection;
import org.telegram.tlgen.TLMethod_account_resetAuthorization;
import org.telegram.tlgen.TLMethod_account_updateConnectedBot;
import org.telegram.ui.ActionBar.e;
public final class s62 implements kyc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public s62(hpb hpbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = hpbVar;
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
                ((g72) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                return;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                jn8 jn8Var = ((gm8) obj3).a;
                TLRPC.User user = jn8Var.H2.getAdapter().A0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = jn8Var.H2.getAdapter().A0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = jn8Var.n0.f;
                accountInstance = jn8Var.getAccountInstance();
                long j2 = j;
                eqa.R(this.c, jn8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, jn8Var.s1.a, eVar, this.b);
                jn8Var.F1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                jn8Var.U(z2);
                x57.e0(jn8Var.g2).x0(j2, false);
                return;
            case 2:
                hpb hpbVar = (hpb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                jpb jpbVar = hpbVar.q;
                TLObject f2 = pq7.v1(hpbVar.c).f2(hpbVar.D);
                hpbVar.G = false;
                if (f2 != null) {
                    hpbVar.q(i, list, z);
                    return;
                }
                hpbVar.J = 0;
                hpbVar.H = "";
                cn.r(jpbVar);
                cn.g3(jpbVar);
                return;
            default:
                final ztc ztcVar = (ztc) obj2;
                final l91 l91Var = new l91((boolean[]) obj3, i, (Runnable) obj, (byte) 8);
                if (z) {
                    auc aucVar = ztcVar.i;
                    if (ztcVar.a) {
                        TLMethod_account_confirmBotConnection tLMethod_account_confirmBotConnection = new TLMethod_account_confirmBotConnection();
                        tLMethod_account_confirmBotConnection.bot_id = pq7.v1(aucVar.a).r1(ztcVar.c);
                        ConnectionsManager.getInstance(aucVar.a).sendRequestTyped(tLMethod_account_confirmBotConnection, new nn7(ztcVar, l91Var, (byte) 19));
                        return;
                    }
                    TLMethod_account_changeAuthorizationSettings tLMethod_account_changeAuthorizationSettings = new TLMethod_account_changeAuthorizationSettings();
                    tLMethod_account_changeAuthorizationSettings.hash = ztcVar.b;
                    tLMethod_account_changeAuthorizationSettings.confirmed = true;
                    ConnectionsManager.getInstance(aucVar.a).sendRequest(tLMethod_account_changeAuthorizationSettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    ztc ztcVar2 = ztcVar;
                                    ztcVar2.getClass();
                                    cn.g3(new ytc(ztcVar2, tLObject, l91Var, tL_error));
                                    return;
                                case 1:
                                    ztc ztcVar3 = ztcVar;
                                    ztcVar3.getClass();
                                    cn.g3(new ytc(ztcVar3, l91Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    ztc ztcVar4 = ztcVar;
                                    ztcVar4.getClass();
                                    cn.g3(new ytc(ztcVar4, l91Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                auc aucVar2 = ztcVar.i;
                if (ztcVar.a) {
                    TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
                    tLMethod_account_updateConnectedBot.deleted = true;
                    tLMethod_account_updateConnectedBot.bot = pq7.v1(aucVar2.a).r1(ztcVar.c);
                    tLMethod_account_updateConnectedBot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(aucVar2.a).sendRequest(tLMethod_account_updateConnectedBot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    ztc ztcVar2 = ztcVar;
                                    ztcVar2.getClass();
                                    cn.g3(new ytc(ztcVar2, tLObject, l91Var, tL_error));
                                    return;
                                case 1:
                                    ztc ztcVar3 = ztcVar;
                                    ztcVar3.getClass();
                                    cn.g3(new ytc(ztcVar3, l91Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    ztc ztcVar4 = ztcVar;
                                    ztcVar4.getClass();
                                    cn.g3(new ytc(ztcVar4, l91Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TLMethod_account_resetAuthorization tLMethod_account_resetAuthorization = new TLMethod_account_resetAuthorization();
                tLMethod_account_resetAuthorization.hash = ztcVar.b;
                ConnectionsManager.getInstance(aucVar2.a).sendRequest(tLMethod_account_resetAuthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                ztc ztcVar2 = ztcVar;
                                ztcVar2.getClass();
                                cn.g3(new ytc(ztcVar2, tLObject, l91Var, tL_error));
                                return;
                            case 1:
                                ztc ztcVar3 = ztcVar;
                                ztcVar3.getClass();
                                cn.g3(new ytc(ztcVar3, l91Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                ztc ztcVar4 = ztcVar;
                                ztcVar4.getClass();
                                cn.g3(new ytc(ztcVar4, l91Var, tLObject, tL_error, (byte) 0));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public s62(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public s62(boolean[] zArr, int i, boolean z, ztc ztcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = ztcVar;
    }
}
