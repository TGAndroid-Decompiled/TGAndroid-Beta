package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class i12 implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public i12(int i, long j, fi7 fi7Var) {
        this.a = (byte) 4;
        this.b = j;
        this.c = i;
        this.d = fi7Var;
    }

    private final void a() {
        fi7 fi7Var = (fi7) this.d;
        HashMap hashMap = uv8.d;
        long j = this.b;
        ArrayList arrayList = (ArrayList) hashMap.remove(Long.valueOf(j));
        if (uv8.e.remove(Long.valueOf(j))) {
            int i = this.c;
            if (arrayList != null && !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    uv8.b(i, fi7Var, (Runnable) obj);
                }
                return;
            }
            uv8.b(i, fi7Var, null);
        }
    }

    private final void b() {
        int i;
        k5 k5Var = (k5) this.d;
        eqa B = eqa.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.b);
        if (arrayList != null && !arrayList.isEmpty()) {
            qpa qpaVar = (qpa) arrayList.get(0);
            fi7 fi7Var = (fi7) y50.g(1, qpaVar.x);
            qpaVar.G = fi7Var.i1();
            fi7Var.k.params.put("final", "1");
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(fi7Var.k);
            if (!qpaVar.I && !qpaVar.J) {
                et7 a0 = et7.a0(k5Var.a);
                long j = qpaVar.a;
                if (this.c != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                a0.l1(-2, 0, i, j, 0L, tL_messages_messages, false);
            }
            B.s0(qpaVar, true);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i12.run():void");
    }

    public i12(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public i12(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }
}
