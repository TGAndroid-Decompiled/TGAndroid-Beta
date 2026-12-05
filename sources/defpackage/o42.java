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
public final class o42 implements fkc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public o42(adb adbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = adbVar;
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
                wc8 wc8Var = ((sb8) obj3).a;
                TLRPC.User user = wc8Var.X2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = wc8Var.X2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = wc8Var.D0.f;
                accountInstance = wc8Var.getAccountInstance();
                long j2 = j;
                kea.R(this.c, wc8Var.v1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, wc8Var.I1.a, eVar, this.b);
                wc8Var.V1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                wc8Var.c0(z2);
                sw6.d0(wc8Var.w2).w0(j2, false);
                return;
            case 2:
                adb adbVar = (adb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                cdb cdbVar = adbVar.q;
                TLObject c2 = kh7.s1(adbVar.c).c2(adbVar.D);
                adbVar.G = false;
                if (c2 != null) {
                    adbVar.q(i, list, z);
                    return;
                }
                adbVar.J = 0;
                adbVar.H = "";
                pl.r(cdbVar);
                pl.e3(cdbVar);
                return;
            default:
                final jgc jgcVar = (jgc) obj2;
                final h71 h71Var = new h71((boolean[]) obj3, i, (Runnable) obj, (byte) 8);
                if (z) {
                    kgc kgcVar = jgcVar.i;
                    if (jgcVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = kh7.s1(kgcVar.a).o1(jgcVar.c);
                        ConnectionsManager.getInstance(kgcVar.a).sendRequestTyped(confirmbotconnection, new xe7(jgcVar, h71Var, (byte) 17));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = jgcVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(kgcVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    jgc jgcVar2 = jgcVar;
                                    jgcVar2.getClass();
                                    pl.e3(new igc(jgcVar2, tLObject, h71Var, tL_error));
                                    return;
                                case 1:
                                    jgc jgcVar3 = jgcVar;
                                    jgcVar3.getClass();
                                    pl.e3(new igc(jgcVar3, h71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    jgc jgcVar4 = jgcVar;
                                    jgcVar4.getClass();
                                    pl.e3(new igc(jgcVar4, h71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                kgc kgcVar2 = jgcVar.i;
                if (jgcVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = kh7.s1(kgcVar2.a).o1(jgcVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(kgcVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    jgc jgcVar2 = jgcVar;
                                    jgcVar2.getClass();
                                    pl.e3(new igc(jgcVar2, tLObject, h71Var, tL_error));
                                    return;
                                case 1:
                                    jgc jgcVar3 = jgcVar;
                                    jgcVar3.getClass();
                                    pl.e3(new igc(jgcVar3, h71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    jgc jgcVar4 = jgcVar;
                                    jgcVar4.getClass();
                                    pl.e3(new igc(jgcVar4, h71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = jgcVar.b;
                ConnectionsManager.getInstance(kgcVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                jgc jgcVar2 = jgcVar;
                                jgcVar2.getClass();
                                pl.e3(new igc(jgcVar2, tLObject, h71Var, tL_error));
                                return;
                            case 1:
                                jgc jgcVar3 = jgcVar;
                                jgcVar3.getClass();
                                pl.e3(new igc(jgcVar3, h71Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                jgc jgcVar4 = jgcVar;
                                jgcVar4.getClass();
                                pl.e3(new igc(jgcVar4, h71Var, tLObject, tL_error, (byte) 0));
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

    public o42(boolean[] zArr, int i, boolean z, jgc jgcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = jgcVar;
    }
}
