package defpackage;

import android.content.Context;
public final class b5b implements d8f {
    public final o5b a;
    public final long b;
    public final boolean[] c;
    public final d8f d;
    public final Context e;
    public final wie f;
    public final boolean g;
    public final String h;
    public final xa7 i;
    public final l4c j;
    public final bfd k;
    public final int l;
    public final long m;

    public b5b(o5b o5bVar, long j, boolean[] zArr, d8f d8fVar, Context context, wie wieVar, boolean z, String str, xa7 xa7Var, l4c l4cVar, bfd bfdVar, int i, long j2) {
        this.a = o5bVar;
        this.b = j;
        this.c = zArr;
        this.d = d8fVar;
        this.e = context;
        this.f = wieVar;
        this.g = z;
        this.h = str;
        this.i = xa7Var;
        this.j = l4cVar;
        this.k = bfdVar;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        d8f d8fVar = (d8f) obj;
        o5b o5bVar = this.a;
        long j = o5bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        d8f d8fVar2 = this.d;
        xa7 xa7Var = this.i;
        l4c l4cVar = this.j;
        bfd bfdVar = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean p5 = gj7.w1(o5bVar.a).p5();
            Context context = this.e;
            wie wieVar = this.f;
            int i3 = 0;
            if (!p5) {
                if (d8fVar != null) {
                    d8fVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && d8fVar2 != null) {
                    d8fVar2.a("cancelled");
                    zArr[0] = true;
                }
                o5b.d0(context, wieVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            h7b h7bVar = new h7b(context, wieVar, j2, i3, this.h, new ez1(o5bVar, zArr2, xa7Var, l4cVar, bfdVar, zArr, i2, d8fVar2, d8fVar), this.m);
            h7bVar.setOnDismissListener(new dw0(o5bVar, d8fVar, zArr2, zArr, d8fVar2, (byte) 2));
            h7bVar.show();
            return;
        }
        o5bVar.Y(xa7Var, l4cVar, bfdVar, new b4b(o5bVar, i2, d8fVar, zArr, d8fVar2));
    }
}
