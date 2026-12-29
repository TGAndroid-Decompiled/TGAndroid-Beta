package defpackage;

import android.content.Context;
public final class t6b implements ubf {
    public final h7b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final nbf e;
    public final Context f;
    public final ule g;
    public final lyb h;
    public final String i;

    public t6b(h7b h7bVar, long j, int i, boolean[] zArr, nbf nbfVar, Context context, ule uleVar, lyb lybVar, String str) {
        this.a = h7bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = nbfVar;
        this.f = context;
        this.g = uleVar;
        this.h = lybVar;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        ubf ubfVar = (ubf) obj;
        h7b h7bVar = this.a;
        long j = h7bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        nbf nbfVar = this.e;
        lyb lybVar = this.h;
        String str = this.i;
        if (i < 0) {
            boolean n5 = mk7.w1(this.c).n5();
            Context context = this.f;
            ule uleVar = this.g;
            if (!n5) {
                if (ubfVar != null) {
                    ubfVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    nbfVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                h7b.d0(context, uleVar);
                return;
            }
            boolean[] zArr2 = {false};
            a9b a9bVar = new a9b(context, uleVar, j2, 1, lybVar.title, new di7(h7bVar, zArr2, str, lybVar, zArr, nbfVar, ubfVar, (byte) 18), 0L);
            a9bVar.setOnDismissListener(new dw0(h7bVar, ubfVar, zArr2, zArr, nbfVar, (byte) 3));
            a9bVar.show();
            return;
        }
        h7bVar.Z(str, lybVar, new l5b(ubfVar, zArr, nbfVar));
    }
}
