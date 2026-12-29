package defpackage;

import android.content.Context;
public final class u6b implements ubf {
    public final h7b a;
    public final long b;
    public final boolean[] c;
    public final ubf d;
    public final Context e;
    public final ule f;
    public final boolean g;
    public final String h;
    public final dc7 i;
    public final c7c j;
    public final vhd k;
    public final int l;
    public final long m;

    public u6b(h7b h7bVar, long j, boolean[] zArr, ubf ubfVar, Context context, ule uleVar, boolean z, String str, dc7 dc7Var, c7c c7cVar, vhd vhdVar, int i, long j2) {
        this.a = h7bVar;
        this.b = j;
        this.c = zArr;
        this.d = ubfVar;
        this.e = context;
        this.f = uleVar;
        this.g = z;
        this.h = str;
        this.i = dc7Var;
        this.j = c7cVar;
        this.k = vhdVar;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        ubf ubfVar = (ubf) obj;
        h7b h7bVar = this.a;
        long j = h7bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        ubf ubfVar2 = this.d;
        dc7 dc7Var = this.i;
        c7c c7cVar = this.j;
        vhd vhdVar = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean n5 = mk7.w1(h7bVar.a).n5();
            Context context = this.e;
            ule uleVar = this.f;
            int i3 = 0;
            if (!n5) {
                if (ubfVar != null) {
                    ubfVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && ubfVar2 != null) {
                    ubfVar2.a("cancelled");
                    zArr[0] = true;
                }
                h7b.d0(context, uleVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            a9b a9bVar = new a9b(context, uleVar, j2, i3, this.h, new fz1(h7bVar, zArr2, dc7Var, c7cVar, vhdVar, zArr, i2, ubfVar2, ubfVar), this.m);
            a9bVar.setOnDismissListener(new dw0(h7bVar, ubfVar, zArr2, zArr, ubfVar2, (byte) 2));
            a9bVar.show();
            return;
        }
        h7bVar.Y(dc7Var, c7cVar, vhdVar, new u5b(h7bVar, i2, ubfVar, zArr, ubfVar2));
    }
}
