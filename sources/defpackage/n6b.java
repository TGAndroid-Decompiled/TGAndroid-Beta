package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class n6b implements qmc {
    public final a7b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final jmc e;
    public final Context f;
    public final rxb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public n6b(a7b a7bVar, long j, int i, boolean[] zArr, jmc jmcVar, Context context, rxb rxbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = a7bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = jmcVar;
        this.f = context;
        this.g = rxbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        qmc qmcVar = (qmc) obj;
        a7b a7bVar = this.a;
        long j = a7bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        jmc jmcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean j5 = ij7.s1(this.c).j5();
            Context context = this.f;
            rxb rxbVar = this.g;
            if (!j5) {
                if (qmcVar != null) {
                    qmcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    jmcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                a7b.d0(context, rxbVar);
                return;
            }
            boolean[] zArr2 = {false};
            v8b v8bVar = new v8b(context, rxbVar, j2, 1, chatInvite.title, new bh7(a7bVar, zArr2, str, chatInvite, zArr, jmcVar, qmcVar, (byte) 18), 0L);
            v8bVar.setOnDismissListener(new vv0(a7bVar, qmcVar, zArr2, zArr, jmcVar, (byte) 2));
            v8bVar.show();
            return;
        }
        a7bVar.Z(str, chatInvite, new f5b(qmcVar, zArr, jmcVar));
    }
}
