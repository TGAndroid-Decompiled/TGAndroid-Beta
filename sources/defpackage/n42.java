package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n42 implements d8f {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public n42(rdb rdbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = rdbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override
    public final void a(Object obj) {
        long j;
        String str;
        j5 accountInstance;
        byte b = this.a;
        boolean z = this.b;
        int i = this.c;
        boolean z2 = true;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((b52) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                return;
            case 1:
                frb frbVar = (frb) obj2;
                Long l = (Long) obj;
                bf8 bf8Var = ((yd8) obj3).a;
                qzc qzcVar = bf8Var.H2.getAdapter().A0;
                if (qzcVar != null) {
                    j = qzcVar.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", frbVar.id);
                hashMap.put("query_id", String.valueOf(frbVar.query_id));
                hashMap.put("bot", String.valueOf(j));
                qzc qzcVar2 = bf8Var.H2.getAdapter().A0;
                if (qzcVar2 == null) {
                    str = "";
                } else {
                    str = qzcVar2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = bf8Var.n0.f;
                accountInstance = bf8Var.getAccountInstance();
                long j2 = j;
                vfa.R(this.c, bf8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, frbVar, hashMap, bf8Var.s1.a, eVar, this.b);
                bf8Var.F1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                bf8Var.U(z2);
                sy6.e0(bf8Var.g2).x0(j2, false);
                return;
            case 2:
                rdb rdbVar = (rdb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                tdb tdbVar = rdbVar.q;
                TLObject g2 = gj7.w1(rdbVar.c).g2(rdbVar.D);
                rdbVar.G = false;
                if (g2 != null) {
                    rdbVar.q(i, list, z);
                    return;
                }
                rdbVar.J = 0;
                rdbVar.H = "";
                nm.r(tdbVar);
                nm.h3(tdbVar);
                return;
            default:
                final v3f v3fVar = (v3f) obj2;
                final a81 a81Var = new a81((boolean[]) obj3, i, (Runnable) obj, (byte) 8);
                if (z) {
                    w3f w3fVar = v3fVar.i;
                    if (v3fVar.a) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.bot_id = gj7.w1(w3fVar.a).s1(v3fVar.c);
                        ConnectionsManager.getInstance(w3fVar.a).sendRequestTyped(tLMethod, new yf7(v3fVar, a81Var, (byte) 19));
                        return;
                    }
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.hash = v3fVar.b;
                    tLMethod2.confirmed = true;
                    ConnectionsManager.getInstance(w3fVar.a).sendRequest(tLMethod2, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    v3f v3fVar2 = v3fVar;
                                    v3fVar2.getClass();
                                    nm.h3(new u3f(v3fVar2, tLObject, a81Var, tL_error));
                                    return;
                                case 1:
                                    v3f v3fVar3 = v3fVar;
                                    v3fVar3.getClass();
                                    nm.h3(new u3f(v3fVar3, a81Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    v3f v3fVar4 = v3fVar;
                                    v3fVar4.getClass();
                                    nm.h3(new u3f(v3fVar4, a81Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                w3f w3fVar2 = v3fVar.i;
                if (v3fVar.a) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.deleted = true;
                    tLMethod3.bot = gj7.w1(w3fVar2.a).s1(v3fVar.c);
                    tLMethod3.recipients = new c2c();
                    ConnectionsManager.getInstance(w3fVar2.a).sendRequest(tLMethod3, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    v3f v3fVar2 = v3fVar;
                                    v3fVar2.getClass();
                                    nm.h3(new u3f(v3fVar2, tLObject, a81Var, tL_error));
                                    return;
                                case 1:
                                    v3f v3fVar3 = v3fVar;
                                    v3fVar3.getClass();
                                    nm.h3(new u3f(v3fVar3, a81Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    v3f v3fVar4 = v3fVar;
                                    v3fVar4.getClass();
                                    nm.h3(new u3f(v3fVar4, a81Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                ?? tLMethod4 = new TLMethod();
                tLMethod4.hash = v3fVar.b;
                ConnectionsManager.getInstance(w3fVar2.a).sendRequest(tLMethod4, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                v3f v3fVar2 = v3fVar;
                                v3fVar2.getClass();
                                nm.h3(new u3f(v3fVar2, tLObject, a81Var, tL_error));
                                return;
                            case 1:
                                v3f v3fVar3 = v3fVar;
                                v3fVar3.getClass();
                                nm.h3(new u3f(v3fVar3, a81Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                v3f v3fVar4 = v3fVar;
                                v3fVar4.getClass();
                                nm.h3(new u3f(v3fVar4, a81Var, tLObject, tL_error, (byte) 0));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public n42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public n42(boolean[] zArr, int i, boolean z, v3f v3fVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = v3fVar;
    }
}
