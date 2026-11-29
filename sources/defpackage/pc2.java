package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class pc2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;

    public pc2(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = j;
    }

    private final void a() {
        int i;
        k5 k5Var = (k5) this.d;
        jaa B = jaa.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.c);
        if (arrayList != null && !arrayList.isEmpty()) {
            v9a v9aVar = (v9a) arrayList.get(0);
            s67 s67Var = (s67) b10.g(1, v9aVar.x);
            v9aVar.G = s67Var.e1();
            s67Var.k.params.put("final", "1");
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(s67Var.k);
            if (!v9aVar.I && !v9aVar.J) {
                nh7 a0 = nh7.a0(k5Var.a);
                long j = v9aVar.a;
                if (this.b != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                a0.i1(-2, 0, i, j, 0L, tL_messages_messages, false);
            }
            B.s0(v9aVar, true);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc2.run():void");
    }

    public pc2(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = i;
    }
}
