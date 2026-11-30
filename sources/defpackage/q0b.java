package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class q0b implements ngc {
    public final e1b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final ggc e;
    public final Context f;
    public final trb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public q0b(e1b e1bVar, long j, int i, boolean[] zArr, ggc ggcVar, Context context, trb trbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = e1bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = ggcVar;
        this.f = context;
        this.g = trbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        ngc ngcVar = (ngc) obj;
        e1b e1bVar = this.a;
        long j = e1bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        ggc ggcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean i5 = ef7.s1(this.c).i5();
            Context context = this.f;
            trb trbVar = this.g;
            if (!i5) {
                if (ngcVar != null) {
                    ngcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    ggcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                e1b.d0(context, trbVar);
                return;
            }
            boolean[] zArr2 = {false};
            x2b x2bVar = new x2b(context, trbVar, j2, 1, chatInvite.title, new bd7(e1bVar, zArr2, str, chatInvite, zArr, ggcVar, ngcVar, (byte) 18), 0L);
            x2bVar.setOnDismissListener(new mu0(e1bVar, ngcVar, zArr2, zArr, ggcVar, (byte) 2));
            x2bVar.show();
            return;
        }
        e1bVar.Z(str, chatInvite, new iza(ngcVar, zArr, ggcVar));
    }
}
