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
public final class t42 implements mkc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public t42(jdb jdbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = jdbVar;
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
                dd8 dd8Var = ((zb8) obj3).a;
                TLRPC.User user = dd8Var.D2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = dd8Var.D2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = dd8Var.j0.f;
                accountInstance = dd8Var.getAccountInstance();
                long j2 = j;
                vea.R(this.c, dd8Var.b1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, dd8Var.o1.a, eVar, this.b);
                dd8Var.B1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                dd8Var.U(z2);
                yw6.d0(dd8Var.c2).w0(j2, false);
                return;
            case 2:
                jdb jdbVar = (jdb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                ldb ldbVar = jdbVar.q;
                TLObject c2 = qh7.s1(jdbVar.c).c2(jdbVar.D);
                jdbVar.G = false;
                if (c2 != null) {
                    jdbVar.q(i, list, z);
                    return;
                }
                jdbVar.J = 0;
                jdbVar.H = "";
                ul.r(ldbVar);
                ul.e3(ldbVar);
                return;
            default:
                final qgc qgcVar = (qgc) obj2;
                final m71 m71Var = new m71((boolean[]) obj3, i, (Runnable) obj, (byte) 8);
                if (z) {
                    rgc rgcVar = qgcVar.i;
                    if (qgcVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = qh7.s1(rgcVar.a).o1(qgcVar.c);
                        ConnectionsManager.getInstance(rgcVar.a).sendRequestTyped(confirmbotconnection, new ff7(qgcVar, m71Var, (byte) 17));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = qgcVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(rgcVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    qgc qgcVar2 = qgcVar;
                                    qgcVar2.getClass();
                                    ul.e3(new pgc(qgcVar2, tLObject, m71Var, tL_error));
                                    return;
                                case 1:
                                    qgc qgcVar3 = qgcVar;
                                    qgcVar3.getClass();
                                    ul.e3(new pgc(qgcVar3, m71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    qgc qgcVar4 = qgcVar;
                                    qgcVar4.getClass();
                                    ul.e3(new pgc(qgcVar4, m71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                rgc rgcVar2 = qgcVar.i;
                if (qgcVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = qh7.s1(rgcVar2.a).o1(qgcVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(rgcVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    qgc qgcVar2 = qgcVar;
                                    qgcVar2.getClass();
                                    ul.e3(new pgc(qgcVar2, tLObject, m71Var, tL_error));
                                    return;
                                case 1:
                                    qgc qgcVar3 = qgcVar;
                                    qgcVar3.getClass();
                                    ul.e3(new pgc(qgcVar3, m71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    qgc qgcVar4 = qgcVar;
                                    qgcVar4.getClass();
                                    ul.e3(new pgc(qgcVar4, m71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = qgcVar.b;
                ConnectionsManager.getInstance(rgcVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                qgc qgcVar2 = qgcVar;
                                qgcVar2.getClass();
                                ul.e3(new pgc(qgcVar2, tLObject, m71Var, tL_error));
                                return;
                            case 1:
                                qgc qgcVar3 = qgcVar;
                                qgcVar3.getClass();
                                ul.e3(new pgc(qgcVar3, m71Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                qgc qgcVar4 = qgcVar;
                                qgcVar4.getClass();
                                ul.e3(new pgc(qgcVar4, m71Var, tLObject, tL_error, (byte) 0));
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

    public t42(boolean[] zArr, int i, boolean z, qgc qgcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = qgcVar;
    }
}
