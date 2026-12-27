package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class b12 implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public b12(int i, long j, vh7 vh7Var) {
        this.a = (byte) 4;
        this.b = j;
        this.c = i;
        this.d = vh7Var;
    }

    private final void a() {
        vh7 vh7Var = (vh7) this.d;
        HashMap hashMap = qv8.d;
        long j = this.b;
        ArrayList arrayList = (ArrayList) hashMap.remove(Long.valueOf(j));
        if (qv8.e.remove(Long.valueOf(j))) {
            int i = this.c;
            if (arrayList != null && !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    qv8.b(i, vh7Var, (Runnable) obj);
                }
                return;
            }
            qv8.b(i, vh7Var, null);
        }
    }

    private final void b() {
        int i;
        k5 k5Var = (k5) this.d;
        wpa B = wpa.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.b);
        if (arrayList != null && !arrayList.isEmpty()) {
            ipa ipaVar = (ipa) arrayList.get(0);
            vh7 vh7Var = (vh7) w50.g(1, ipaVar.x);
            ipaVar.G = vh7Var.i1();
            vh7Var.k.params.put("final", "1");
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(vh7Var.k);
            if (!ipaVar.I && !ipaVar.J) {
                at7 b0 = at7.b0(k5Var.a);
                long j = ipaVar.a;
                if (this.c != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                b0.m1(-2, 0, i, j, 0L, tL_messages_messages, false);
            }
            B.s0(ipaVar, true);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b12.run():void");
    }

    public b12(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public b12(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }
}
