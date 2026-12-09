package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class id2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;

    public id2(long j, int i, pa7 pa7Var) {
        this.a = (byte) 4;
        this.c = j;
        this.b = i;
        this.d = pa7Var;
    }

    private final void a() {
        int i;
        k5 k5Var = (k5) this.d;
        qfa B = qfa.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.c);
        if (arrayList != null && !arrayList.isEmpty()) {
            cfa cfaVar = (cfa) arrayList.get(0);
            pa7 pa7Var = (pa7) k10.g(1, cfaVar.x);
            cfaVar.G = pa7Var.f1();
            pa7Var.k.params.put("final", "1");
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(pa7Var.k);
            if (!cfaVar.I && !cfaVar.J) {
                ml7 a0 = ml7.a0(k5Var.a);
                long j = cfaVar.a;
                if (this.b != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                a0.j1(-2, 0, i, j, 0L, tL_messages_messages, false);
            }
            B.s0(cfaVar, true);
        }
    }

    private final void b() {
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            kw1 ga = kw1.ga(l.longValue());
            S.presentFragment(ga);
            TLRPC.Chat M0 = xi7.s1(this.b).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                bm.g3(new r66(ga, this.c, M0, (byte) 1), 250L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id2.run():void");
    }

    public id2(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = j;
    }

    public id2(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = i;
    }
}
