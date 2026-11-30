package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sb2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;

    public sb2(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = j;
    }

    private final void a() {
        int i;
        k5 k5Var = (k5) this.d;
        eaa B = eaa.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.c);
        if (arrayList != null && !arrayList.isEmpty()) {
            p9a p9aVar = (p9a) arrayList.get(0);
            y57 y57Var = (y57) b00.g(1, p9aVar.x);
            p9aVar.G = y57Var.e1();
            y57Var.k.params.put("final", "1");
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(y57Var.k);
            if (!p9aVar.I && !p9aVar.J) {
                rg7 a0 = rg7.a0(k5Var.a);
                long j = p9aVar.a;
                if (this.b != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                a0.i1(-2, 0, i, j, 0L, tL_messages_messages, false);
            }
            B.s0(p9aVar, true);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb2.run():void");
    }

    public sb2(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = i;
    }
}
