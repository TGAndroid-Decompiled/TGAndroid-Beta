package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mc2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;

    public mc2(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = j;
    }

    private final void a() {
        int i;
        k5 k5Var = (k5) this.d;
        nca B = nca.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.c);
        if (arrayList != null && !arrayList.isEmpty()) {
            yba ybaVar = (yba) arrayList.get(0);
            a87 a87Var = (a87) m00.g(1, ybaVar.x);
            ybaVar.G = a87Var.e1();
            a87Var.k.params.put("final", "1");
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(a87Var.k);
            if (!ybaVar.I && !ybaVar.J) {
                vi7 a0 = vi7.a0(k5Var.a);
                long j = ybaVar.a;
                if (this.b != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                a0.i1(-2, 0, i, j, 0L, tL_messages_messages, false);
            }
            B.s0(ybaVar, true);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc2.run():void");
    }

    public mc2(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = i;
    }
}
