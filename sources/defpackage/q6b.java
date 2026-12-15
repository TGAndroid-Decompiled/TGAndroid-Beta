package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class q6b implements xmc {
    public final d7b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final qmc e;
    public final Context f;
    public final yxb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public q6b(d7b d7bVar, long j, int i, boolean[] zArr, qmc qmcVar, Context context, yxb yxbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = d7bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = qmcVar;
        this.f = context;
        this.g = yxbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        xmc xmcVar = (xmc) obj;
        d7b d7bVar = this.a;
        long j = d7bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        qmc qmcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean j5 = lj7.s1(this.c).j5();
            Context context = this.f;
            yxb yxbVar = this.g;
            if (!j5) {
                if (xmcVar != null) {
                    xmcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    qmcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                d7b.d0(context, yxbVar);
                return;
            }
            boolean[] zArr2 = {false};
            y8b y8bVar = new y8b(context, yxbVar, j2, 1, chatInvite.title, new eh7(d7bVar, zArr2, str, chatInvite, zArr, qmcVar, xmcVar, (byte) 18), 0L);
            y8bVar.setOnDismissListener(new vv0(d7bVar, xmcVar, zArr2, zArr, qmcVar, (byte) 2));
            y8bVar.show();
            return;
        }
        d7bVar.Z(str, chatInvite, new i5b(xmcVar, zArr, qmcVar));
    }
}
