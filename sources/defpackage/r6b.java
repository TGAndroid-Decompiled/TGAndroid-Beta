package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class r6b implements zmc {
    public final e7b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final smc e;
    public final Context f;
    public final ayb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public r6b(e7b e7bVar, long j, int i, boolean[] zArr, smc smcVar, Context context, ayb aybVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = e7bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = smcVar;
        this.f = context;
        this.g = aybVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        zmc zmcVar = (zmc) obj;
        e7b e7bVar = this.a;
        long j = e7bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        smc smcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean j5 = mj7.s1(this.c).j5();
            Context context = this.f;
            ayb aybVar = this.g;
            if (!j5) {
                if (zmcVar != null) {
                    zmcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    smcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                e7b.d0(context, aybVar);
                return;
            }
            boolean[] zArr2 = {false};
            z8b z8bVar = new z8b(context, aybVar, j2, 1, chatInvite.title, new fh7(e7bVar, zArr2, str, chatInvite, zArr, smcVar, zmcVar, (byte) 18), 0L);
            z8bVar.setOnDismissListener(new vv0(e7bVar, zmcVar, zArr2, zArr, smcVar, (byte) 2));
            z8bVar.show();
            return;
        }
        e7bVar.Z(str, chatInvite, new j5b(zmcVar, zArr, smcVar));
    }
}
