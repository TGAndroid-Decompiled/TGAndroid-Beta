package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class n8b implements cqc {
    public final a9b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final vpc e;
    public final Context f;
    public final k0c g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public n8b(a9b a9bVar, long j, int i, boolean[] zArr, vpc vpcVar, Context context, k0c k0cVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = a9bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = vpcVar;
        this.f = context;
        this.g = k0cVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        cqc cqcVar = (cqc) obj;
        a9b a9bVar = this.a;
        long j = a9bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        vpc vpcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean l5 = pk7.u1(this.c).l5();
            Context context = this.f;
            k0c k0cVar = this.g;
            if (!l5) {
                if (cqcVar != null) {
                    cqcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    vpcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                a9b.d0(context, k0cVar);
                return;
            }
            boolean[] zArr2 = {false};
            uab uabVar = new uab(context, k0cVar, j2, 1, chatInvite.title, new li7(a9bVar, zArr2, str, chatInvite, zArr, vpcVar, cqcVar, (byte) 17), 0L);
            uabVar.setOnDismissListener(new rv0(a9bVar, cqcVar, zArr2, zArr, vpcVar, (byte) 2));
            uabVar.show();
            return;
        }
        a9bVar.Z(str, chatInvite, new f7b(cqcVar, zArr, vpcVar));
    }
}
