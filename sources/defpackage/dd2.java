package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class dd2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;

    public dd2(long j, int i, k97 k97Var) {
        this.a = (byte) 4;
        this.c = j;
        this.b = i;
        this.d = k97Var;
    }

    private final void a() {
        int i;
        k5 k5Var = (k5) this.d;
        vea B = vea.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.c);
        if (arrayList != null && !arrayList.isEmpty()) {
            hea heaVar = (hea) arrayList.get(0);
            k97 k97Var = (k97) f10.g(1, heaVar.x);
            heaVar.G = k97Var.f1();
            k97Var.k.params.put("final", "1");
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(k97Var.k);
            if (!heaVar.I && !heaVar.J) {
                gk7 a0 = gk7.a0(k5Var.a);
                long j = heaVar.a;
                if (this.b != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                a0.j1(-2, 0, i, j, 0L, tL_messages_messages, false);
            }
            B.s0(heaVar, true);
        }
    }

    private final void b() {
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            gw1 ga = gw1.ga(l.longValue());
            S.presentFragment(ga);
            TLRPC.Chat M0 = qh7.s1(this.b).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                ul.f3(new k56(ga, this.c, M0, (byte) 1), 250L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd2.run():void");
    }

    public dd2(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = j;
    }

    public dd2(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = i;
    }
}
