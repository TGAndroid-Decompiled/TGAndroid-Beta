package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class kd2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;

    public kd2(int i, long j, fc7 fc7Var) {
        this.a = (byte) 3;
        this.c = j;
        this.b = i;
        this.d = fc7Var;
    }

    private final void a() {
        int i;
        k5 k5Var = (k5) this.d;
        pia B = pia.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.c);
        if (arrayList != null && !arrayList.isEmpty()) {
            bia biaVar = (bia) arrayList.get(0);
            fc7 fc7Var = (fc7) o40.h(1, biaVar.x);
            biaVar.G = fc7Var.i1();
            fc7Var.k.params.put("final", "1");
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(fc7Var.k);
            if (!biaVar.I && !biaVar.J) {
                en7 a0 = en7.a0(k5Var.a);
                long j = biaVar.a;
                if (this.b != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                a0.l1(-2, 0, i, j, 0L, tL_messages_messages, false);
            }
            B.s0(biaVar, true);
        }
    }

    private final void b() {
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            zv1 fa = zv1.fa(l.longValue());
            T.presentFragment(fa);
            TLRPC.Chat M0 = pk7.u1(this.b).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                bm.h3(new u76(fa, this.c, M0, (byte) 1), 250L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd2.run():void");
    }

    public kd2(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = j;
    }

    public kd2(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = i;
    }
}
