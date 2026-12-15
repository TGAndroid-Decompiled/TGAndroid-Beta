package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ld2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;

    public ld2(long j, int i, xa7 xa7Var) {
        this.a = (byte) 3;
        this.c = j;
        this.b = i;
        this.d = xa7Var;
    }

    private final void a() {
        int i;
        k5 k5Var = (k5) this.d;
        nga B = nga.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.c);
        if (arrayList != null && !arrayList.isEmpty()) {
            zfa zfaVar = (zfa) arrayList.get(0);
            xa7 xa7Var = (xa7) o40.h(1, zfaVar.x);
            zfaVar.G = xa7Var.f1();
            xa7Var.k.params.put("final", "1");
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(xa7Var.k);
            if (!zfaVar.I && !zfaVar.J) {
                wl7 a0 = wl7.a0(k5Var.a);
                long j = zfaVar.a;
                if (this.b != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                a0.k1(-2, 0, i, j, 0L, tL_messages_messages, false);
            }
            B.s0(zfaVar, true);
        }
    }

    private final void b() {
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            gw1 da = gw1.da(l.longValue());
            S.presentFragment(da);
            TLRPC.Chat M0 = ij7.s1(this.b).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                bm.g3(new g76(da, this.c, M0, (byte) 1), 250L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.run():void");
    }

    public ld2(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = j;
    }

    public ld2(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = i;
    }
}
