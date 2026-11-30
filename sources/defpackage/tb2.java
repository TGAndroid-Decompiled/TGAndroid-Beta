package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tb2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;

    public tb2(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = j;
    }

    private final void a() {
        int i;
        k5 k5Var = (k5) this.d;
        kba B = kba.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.c);
        if (arrayList != null && !arrayList.isEmpty()) {
            vaa vaaVar = (vaa) arrayList.get(0);
            a77 a77Var = (a77) b00.g(1, vaaVar.x);
            vaaVar.G = a77Var.e1();
            a77Var.k.params.put("final", "1");
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(a77Var.k);
            if (!vaaVar.I && !vaaVar.J) {
                uh7 a0 = uh7.a0(k5Var.a);
                long j = vaaVar.a;
                if (this.b != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                a0.i1(-2, 0, i, j, 0L, tL_messages_messages, false);
            }
            B.s0(vaaVar, true);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb2.run():void");
    }

    public tb2(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = i;
    }
}
