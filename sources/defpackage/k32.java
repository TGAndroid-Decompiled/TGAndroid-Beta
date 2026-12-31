package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class k32 implements yjf {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public k32(g8b g8bVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = g8bVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override
    public final void a(Object obj) {
        long j;
        String str;
        l5 accountInstance;
        byte b = this.a;
        boolean z = this.b;
        int i = this.c;
        boolean z2 = true;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((y32) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                return;
            case 1:
                pmb pmbVar = (pmb) obj2;
                Long l = (Long) obj;
                xb8 xb8Var = ((ya8) obj3).a;
                s8d s8dVar = xb8Var.H2.getAdapter().A0;
                if (s8dVar != null) {
                    j = s8dVar.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", pmbVar.id);
                hashMap.put("query_id", String.valueOf(pmbVar.query_id));
                hashMap.put("bot", String.valueOf(j));
                s8d s8dVar2 = xb8Var.H2.getAdapter().A0;
                if (s8dVar2 == null) {
                    str = "";
                } else {
                    str = s8dVar2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = xb8Var.n0.f;
                accountInstance = xb8Var.getAccountInstance();
                long j2 = j;
                hba.R(this.c, xb8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, pmbVar, xb8Var.s1.a, hashMap, eVar, this.b);
                xb8Var.F1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                xb8Var.U(z2);
                cw6.e0(xb8Var.g2).x0(j2, false);
                return;
            case 2:
                g8b g8bVar = (g8b) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                i8b i8bVar = g8bVar.q;
                TLObject g2 = gg7.w1(g8bVar.c).g2(g8bVar.D);
                g8bVar.G = false;
                if (g2 != null) {
                    g8bVar.q(i, list, z);
                    return;
                }
                g8bVar.J = 0;
                g8bVar.H = "";
                pm.r(i8bVar);
                pm.h3(i8bVar);
                return;
            default:
                final sff sffVar = (sff) obj2;
                final p71 p71Var = new p71((boolean[]) obj3, i, (Runnable) obj, (byte) 8);
                if (z) {
                    tff tffVar = sffVar.i;
                    if (sffVar.a) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.bot_id = gg7.w1(tffVar.a).s1(sffVar.c);
                        ConnectionsManager.getInstance(tffVar.a).sendRequestTyped(tLMethod, new cd7(sffVar, p71Var, (byte) 20));
                        return;
                    }
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.hash = sffVar.b;
                    tLMethod2.confirmed = true;
                    ConnectionsManager.getInstance(tffVar.a).sendRequest(tLMethod2, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, jxb jxbVar) {
                            switch (r3) {
                                case 0:
                                    sff sffVar2 = sffVar;
                                    sffVar2.getClass();
                                    pm.h3(new rff(sffVar2, tLObject, p71Var, jxbVar));
                                    return;
                                case 1:
                                    sff sffVar3 = sffVar;
                                    sffVar3.getClass();
                                    pm.h3(new rff(sffVar3, p71Var, tLObject, jxbVar, (byte) 2));
                                    return;
                                default:
                                    sff sffVar4 = sffVar;
                                    sffVar4.getClass();
                                    pm.h3(new rff(sffVar4, p71Var, tLObject, jxbVar, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                tff tffVar2 = sffVar.i;
                if (sffVar.a) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.deleted = true;
                    tLMethod3.bot = gg7.w1(tffVar2.a).s1(sffVar.c);
                    tLMethod3.recipients = new xzb();
                    ConnectionsManager.getInstance(tffVar2.a).sendRequest(tLMethod3, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, jxb jxbVar) {
                            switch (r3) {
                                case 0:
                                    sff sffVar2 = sffVar;
                                    sffVar2.getClass();
                                    pm.h3(new rff(sffVar2, tLObject, p71Var, jxbVar));
                                    return;
                                case 1:
                                    sff sffVar3 = sffVar;
                                    sffVar3.getClass();
                                    pm.h3(new rff(sffVar3, p71Var, tLObject, jxbVar, (byte) 2));
                                    return;
                                default:
                                    sff sffVar4 = sffVar;
                                    sffVar4.getClass();
                                    pm.h3(new rff(sffVar4, p71Var, tLObject, jxbVar, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                ?? tLMethod4 = new TLMethod();
                tLMethod4.hash = sffVar.b;
                ConnectionsManager.getInstance(tffVar2.a).sendRequest(tLMethod4, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, jxb jxbVar) {
                        switch (r3) {
                            case 0:
                                sff sffVar2 = sffVar;
                                sffVar2.getClass();
                                pm.h3(new rff(sffVar2, tLObject, p71Var, jxbVar));
                                return;
                            case 1:
                                sff sffVar3 = sffVar;
                                sffVar3.getClass();
                                pm.h3(new rff(sffVar3, p71Var, tLObject, jxbVar, (byte) 2));
                                return;
                            default:
                                sff sffVar4 = sffVar;
                                sffVar4.getClass();
                                pm.h3(new rff(sffVar4, p71Var, tLObject, jxbVar, (byte) 0));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public k32(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public k32(boolean[] zArr, int i, boolean z, sff sffVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = sffVar;
    }
}
