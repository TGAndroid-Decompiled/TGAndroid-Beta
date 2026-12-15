package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class t6b implements cnc {
    public final g7b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final vmc e;
    public final Context f;
    public final cyb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public t6b(g7b g7bVar, long j, int i, boolean[] zArr, vmc vmcVar, Context context, cyb cybVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = g7bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = vmcVar;
        this.f = context;
        this.g = cybVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        cnc cncVar = (cnc) obj;
        g7b g7bVar = this.a;
        long j = g7bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        vmc vmcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean j5 = oj7.s1(this.c).j5();
            Context context = this.f;
            cyb cybVar = this.g;
            if (!j5) {
                if (cncVar != null) {
                    cncVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    vmcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                g7b.d0(context, cybVar);
                return;
            }
            boolean[] zArr2 = {false};
            b9b b9bVar = new b9b(context, cybVar, j2, 1, chatInvite.title, new hh7(g7bVar, zArr2, str, chatInvite, zArr, vmcVar, cncVar, (byte) 18), 0L);
            b9bVar.setOnDismissListener(new vv0(g7bVar, cncVar, zArr2, zArr, vmcVar, (byte) 2));
            b9bVar.show();
            return;
        }
        g7bVar.Z(str, chatInvite, new l5b(cncVar, zArr, vmcVar));
    }
}
