package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class r1b implements phc {
    public final f2b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final ihc e;
    public final Context f;
    public final vsb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public r1b(f2b f2bVar, long j, int i, boolean[] zArr, ihc ihcVar, Context context, vsb vsbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = f2bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = ihcVar;
        this.f = context;
        this.g = vsbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        phc phcVar = (phc) obj;
        f2b f2bVar = this.a;
        long j = f2bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        ihc ihcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean i5 = fg7.s1(this.c).i5();
            Context context = this.f;
            vsb vsbVar = this.g;
            if (!i5) {
                if (phcVar != null) {
                    phcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    ihcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                f2b.d0(context, vsbVar);
                return;
            }
            boolean[] zArr2 = {false};
            y3b y3bVar = new y3b(context, vsbVar, j2, 1, chatInvite.title, new ce7(f2bVar, zArr2, str, chatInvite, zArr, ihcVar, phcVar, (byte) 18), 0L);
            y3bVar.setOnDismissListener(new yu0(f2bVar, phcVar, zArr2, zArr, ihcVar, (byte) 2));
            y3bVar.show();
            return;
        }
        f2bVar.Z(str, chatInvite, new j0b(phcVar, zArr, ihcVar));
    }
}
