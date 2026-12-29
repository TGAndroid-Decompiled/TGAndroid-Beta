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
public final class o42 implements ubf {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public o42(kfb kfbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = kfbVar;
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
                ((c52) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                return;
            case 1:
                ntb ntbVar = (ntb) obj2;
                Long l = (Long) obj;
                tg8 tg8Var = ((qf8) obj3).a;
                k2d k2dVar = tg8Var.H2.getAdapter().A0;
                if (k2dVar != null) {
                    j = k2dVar.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", ntbVar.id);
                hashMap.put("query_id", String.valueOf(ntbVar.query_id));
                hashMap.put("bot", String.valueOf(j));
                k2d k2dVar2 = tg8Var.H2.getAdapter().A0;
                if (k2dVar2 == null) {
                    str = "";
                } else {
                    str = k2dVar2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = tg8Var.n0.f;
                accountInstance = tg8Var.getAccountInstance();
                long j2 = j;
                oha.R(this.c, tg8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, ntbVar, hashMap, tg8Var.s1.a, eVar, this.b);
                tg8Var.F1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                tg8Var.U(z2);
                zz6.e0(tg8Var.g2).x0(j2, false);
                return;
            case 2:
                kfb kfbVar = (kfb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                mfb mfbVar = kfbVar.q;
                TLObject g2 = mk7.w1(kfbVar.c).g2(kfbVar.D);
                kfbVar.G = false;
                if (g2 != null) {
                    kfbVar.q(i, list, z);
                    return;
                }
                kfbVar.J = 0;
                kfbVar.H = "";
                nm.r(mfbVar);
                nm.h3(mfbVar);
                return;
            default:
                final n7f n7fVar = (n7f) obj2;
                final b81 b81Var = new b81((boolean[]) obj3, i, (Runnable) obj, (byte) 8);
                if (z) {
                    o7f o7fVar = n7fVar.i;
                    if (n7fVar.a) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.bot_id = mk7.w1(o7fVar.a).s1(n7fVar.c);
                        ConnectionsManager.getInstance(o7fVar.a).sendRequestTyped(tLMethod, new fh7(n7fVar, b81Var, (byte) 20));
                        return;
                    }
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.hash = n7fVar.b;
                    tLMethod2.confirmed = true;
                    ConnectionsManager.getInstance(o7fVar.a).sendRequest(tLMethod2, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    n7f n7fVar2 = n7fVar;
                                    n7fVar2.getClass();
                                    nm.h3(new m7f(n7fVar2, tLObject, b81Var, tL_error));
                                    return;
                                case 1:
                                    n7f n7fVar3 = n7fVar;
                                    n7fVar3.getClass();
                                    nm.h3(new m7f(n7fVar3, b81Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    n7f n7fVar4 = n7fVar;
                                    n7fVar4.getClass();
                                    nm.h3(new m7f(n7fVar4, b81Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                o7f o7fVar2 = n7fVar.i;
                if (n7fVar.a) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.deleted = true;
                    tLMethod3.bot = mk7.w1(o7fVar2.a).s1(n7fVar.c);
                    tLMethod3.recipients = new t4c();
                    ConnectionsManager.getInstance(o7fVar2.a).sendRequest(tLMethod3, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    n7f n7fVar2 = n7fVar;
                                    n7fVar2.getClass();
                                    nm.h3(new m7f(n7fVar2, tLObject, b81Var, tL_error));
                                    return;
                                case 1:
                                    n7f n7fVar3 = n7fVar;
                                    n7fVar3.getClass();
                                    nm.h3(new m7f(n7fVar3, b81Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    n7f n7fVar4 = n7fVar;
                                    n7fVar4.getClass();
                                    nm.h3(new m7f(n7fVar4, b81Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                ?? tLMethod4 = new TLMethod();
                tLMethod4.hash = n7fVar.b;
                ConnectionsManager.getInstance(o7fVar2.a).sendRequest(tLMethod4, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                n7f n7fVar2 = n7fVar;
                                n7fVar2.getClass();
                                nm.h3(new m7f(n7fVar2, tLObject, b81Var, tL_error));
                                return;
                            case 1:
                                n7f n7fVar3 = n7fVar;
                                n7fVar3.getClass();
                                nm.h3(new m7f(n7fVar3, b81Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                n7f n7fVar4 = n7fVar;
                                n7fVar4.getClass();
                                nm.h3(new m7f(n7fVar4, b81Var, tLObject, tL_error, (byte) 0));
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

    public o42(boolean[] zArr, int i, boolean z, n7f n7fVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = n7fVar;
    }
}
