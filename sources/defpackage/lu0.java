package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
public final class lu0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lu0(bf bfVar, long j, l5 l5Var, ni7 ni7Var) {
        this.a = (byte) 2;
        this.d = bfVar;
        this.b = j;
        this.c = l5Var;
        this.e = ni7Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new fd7((qu0) this.c, (bf) this.d, tLObject, this.b, (yjf) this.e));
                return;
            case 1:
                pm.h3(new xn1((e) this.c, tLObject, (mf7) this.d, jxbVar, (lj4) this.e, this.b, (byte) 2));
                return;
            case 2:
                pm.h3(new fd7((bf) this.d, tLObject, this.b, (l5) this.c, (ni7) this.e, (byte) 8));
                return;
            case 3:
                ko6 ko6Var = (ko6) this.c;
                long j = this.b;
                io6 io6Var = (io6) this.d;
                byte[] bArr = (byte[]) this.e;
                synchronized (ko6Var) {
                    if (tLObject instanceof Vector) {
                        ko6Var.a(((Vector) tLObject).objects);
                    }
                    if (ko6Var.p.containsKey(Long.valueOf(j))) {
                        ko6.q.postRunnable(new ho6(ko6Var, io6Var, bArr, (byte) 0));
                    } else {
                        ko6Var.k = false;
                        ko6Var.d(io6Var, "RETRY_NO_CDN_HASH");
                    }
                }
                return;
            case 4:
                pm.h3(new fd7((gg7) this.c, tLObject, this.b, (rod) this.d, (xbe) this.e, (byte) 10));
                return;
            case 5:
                gg7 gg7Var = (gg7) this.c;
                long j2 = this.b;
                int[] iArr = (int[]) this.d;
                h4c h4cVar = (h4c) this.e;
                if (jxbVar == null) {
                    wkd wkdVar = (wkd) tLObject;
                    if (wkdVar.offset > 0) {
                        gg7Var.h0(j2, iArr[0], h4cVar);
                    }
                    gg7Var.b4(wkdVar.pts, -1, wkdVar.pts_count);
                    wi7 messagesStorage = gg7Var.getMessagesStorage();
                    messagesStorage.a.b(new yh7(messagesStorage, j2, (byte) 4));
                    return;
                }
                return;
            case 6:
                pm.h3(new xn1((zxa) this.c, tLObject, (String) this.d, (y5c) this.e, jxbVar, this.b, (byte) 4));
                return;
            case 7:
                pm.h3(new fd7((l0b) this.c, tLObject, (z77) this.d, this.b, (Runnable) this.e, (byte) 17));
                return;
            default:
                r5f r5fVar = (r5f) this.c;
                e eVar = (e) this.d;
                long j3 = this.b;
                ArrayList arrayList = (ArrayList) this.e;
                r5fVar.getClass();
                if (jxbVar != null) {
                    if ("PINNED_TOO_MUCH".equals(jxbVar.text)) {
                        if (eVar != null) {
                            r5fVar.a(j3, arrayList, true);
                            pm.h3(new cf2(r5fVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    } else if ("PINNED_TOPIC_NOT_MODIFIED".equals(jxbVar.text)) {
                        pm.h3(new lp2((Object) r5fVar, j3, false, (byte) 6));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public lu0(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }

    public lu0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public lu0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
