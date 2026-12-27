package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class l62 implements qhe {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public l62(apb apbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = apbVar;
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
                ((z62) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                return;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                fn8 fn8Var = ((cm8) obj3).a;
                TLRPC.User user = fn8Var.H2.getAdapter().A0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = fn8Var.H2.getAdapter().A0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = fn8Var.n0.f;
                accountInstance = fn8Var.getAccountInstance();
                long j2 = j;
                wpa.R(this.c, fn8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, fn8Var.s1.a, eVar, this.b);
                fn8Var.F1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                fn8Var.U(z2);
                q57.e0(fn8Var.g2).x0(j2, false);
                return;
            case 2:
                apb apbVar = (apb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                cpb cpbVar = apbVar.q;
                TLObject g2 = kq7.w1(apbVar.c).g2(apbVar.D);
                apbVar.G = false;
                if (g2 != null) {
                    apbVar.q(i, list, z);
                    return;
                }
                apbVar.J = 0;
                apbVar.H = "";
                an.r(cpbVar);
                an.h3(cpbVar);
                return;
            default:
                final dde ddeVar = (dde) obj2;
                final f91 f91Var = new f91((boolean[]) obj3, i, (Runnable) obj, (byte) 8);
                if (z) {
                    ede edeVar = ddeVar.i;
                    if (ddeVar.a) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.bot_id = kq7.w1(edeVar.a).s1(ddeVar.c);
                        ConnectionsManager.getInstance(edeVar.a).sendRequestTyped(tLMethod, new en7(ddeVar, f91Var, (byte) 19));
                        return;
                    }
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.hash = ddeVar.b;
                    tLMethod2.confirmed = true;
                    ConnectionsManager.getInstance(edeVar.a).sendRequest(tLMethod2, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    dde ddeVar2 = ddeVar;
                                    ddeVar2.getClass();
                                    an.h3(new cde(ddeVar2, tLObject, f91Var, tL_error));
                                    return;
                                case 1:
                                    dde ddeVar3 = ddeVar;
                                    ddeVar3.getClass();
                                    an.h3(new cde(ddeVar3, f91Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    dde ddeVar4 = ddeVar;
                                    ddeVar4.getClass();
                                    an.h3(new cde(ddeVar4, f91Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                ede edeVar2 = ddeVar.i;
                if (ddeVar.a) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.deleted = true;
                    tLMethod3.bot = kq7.w1(edeVar2.a).s1(ddeVar.c);
                    tLMethod3.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(edeVar2.a).sendRequest(tLMethod3, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    dde ddeVar2 = ddeVar;
                                    ddeVar2.getClass();
                                    an.h3(new cde(ddeVar2, tLObject, f91Var, tL_error));
                                    return;
                                case 1:
                                    dde ddeVar3 = ddeVar;
                                    ddeVar3.getClass();
                                    an.h3(new cde(ddeVar3, f91Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    dde ddeVar4 = ddeVar;
                                    ddeVar4.getClass();
                                    an.h3(new cde(ddeVar4, f91Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                ?? tLMethod4 = new TLMethod();
                tLMethod4.hash = ddeVar.b;
                ConnectionsManager.getInstance(edeVar2.a).sendRequest(tLMethod4, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                dde ddeVar2 = ddeVar;
                                ddeVar2.getClass();
                                an.h3(new cde(ddeVar2, tLObject, f91Var, tL_error));
                                return;
                            case 1:
                                dde ddeVar3 = ddeVar;
                                ddeVar3.getClass();
                                an.h3(new cde(ddeVar3, f91Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                dde ddeVar4 = ddeVar;
                                ddeVar4.getClass();
                                an.h3(new cde(ddeVar4, f91Var, tLObject, tL_error, (byte) 0));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public l62(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public l62(boolean[] zArr, int i, boolean z, dde ddeVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = ddeVar;
    }
}
