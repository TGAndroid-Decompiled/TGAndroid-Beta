package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class gd2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;

    public gd2(long j, int i, ca7 ca7Var) {
        this.a = (byte) 3;
        this.c = j;
        this.b = i;
        this.d = ca7Var;
    }

    private final void a() {
        int i;
        k5 k5Var = (k5) this.d;
        ifa B = ifa.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.c);
        if (arrayList != null && !arrayList.isEmpty()) {
            uea ueaVar = (uea) arrayList.get(0);
            ca7 ca7Var = (ca7) j10.g(1, ueaVar.x);
            ueaVar.G = ca7Var.f1();
            ca7Var.k.params.put("final", "1");
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(ca7Var.k);
            if (!ueaVar.I && !ueaVar.J) {
                zk7 a0 = zk7.a0(k5Var.a);
                long j = ueaVar.a;
                if (this.b != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                a0.j1(-2, 0, i, j, 0L, tL_messages_messages, false);
            }
            B.s0(ueaVar, true);
        }
    }

    private final void b() {
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            hw1 ha = hw1.ha(l.longValue());
            S.presentFragment(ha);
            TLRPC.Chat M0 = li7.s1(this.b).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                am.g3(new k66(ha, this.c, M0, (byte) 1), 250L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd2.run():void");
    }

    public gd2(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = j;
    }

    public gd2(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = i;
    }
}
