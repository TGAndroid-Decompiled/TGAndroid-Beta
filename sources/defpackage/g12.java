package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class g12 implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public g12(int i, long j, qh7 qh7Var) {
        this.a = (byte) 4;
        this.b = j;
        this.c = i;
        this.d = qh7Var;
    }

    private final void a() {
        qh7 qh7Var = (qh7) this.d;
        HashMap hashMap = uu8.d;
        long j = this.b;
        ArrayList arrayList = (ArrayList) hashMap.remove(Long.valueOf(j));
        if (uu8.e.remove(Long.valueOf(j))) {
            int i = this.c;
            if (arrayList != null && !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    uu8.b(i, qh7Var, (Runnable) obj);
                }
                return;
            }
            uu8.b(i, qh7Var, null);
        }
    }

    private final void b() {
        int i;
        k5 k5Var = (k5) this.d;
        epa B = epa.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.b);
        if (arrayList != null && !arrayList.isEmpty()) {
            qoa qoaVar = (qoa) arrayList.get(0);
            qh7 qh7Var = (qh7) y50.g(1, qoaVar.x);
            qoaVar.G = qh7Var.i1();
            qh7Var.k.params.put("final", "1");
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(qh7Var.k);
            if (!qoaVar.I && !qoaVar.J) {
                qs7 a0 = qs7.a0(k5Var.a);
                long j = qoaVar.a;
                if (this.c != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                a0.l1(-2, 0, i, j, 0L, tL_messages_messages, false);
            }
            B.s0(qoaVar, true);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g12.run():void");
    }

    public g12(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public g12(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }
}
