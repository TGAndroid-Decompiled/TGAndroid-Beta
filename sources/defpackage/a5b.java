package defpackage;

import android.content.Context;
public final class a5b implements d8f {
    public final o5b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final w7f e;
    public final Context f;
    public final wie g;
    public final dwb h;
    public final String i;

    public a5b(o5b o5bVar, long j, int i, boolean[] zArr, w7f w7fVar, Context context, wie wieVar, dwb dwbVar, String str) {
        this.a = o5bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = w7fVar;
        this.f = context;
        this.g = wieVar;
        this.h = dwbVar;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        d8f d8fVar = (d8f) obj;
        o5b o5bVar = this.a;
        long j = o5bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        w7f w7fVar = this.e;
        dwb dwbVar = this.h;
        String str = this.i;
        if (i < 0) {
            boolean p5 = gj7.w1(this.c).p5();
            Context context = this.f;
            wie wieVar = this.g;
            if (!p5) {
                if (d8fVar != null) {
                    d8fVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    w7fVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                o5b.d0(context, wieVar);
                return;
            }
            boolean[] zArr2 = {false};
            h7b h7bVar = new h7b(context, wieVar, j2, 1, dwbVar.title, new xg7(o5bVar, zArr2, str, dwbVar, zArr, w7fVar, d8fVar, (byte) 18), 0L);
            h7bVar.setOnDismissListener(new dw0(o5bVar, d8fVar, zArr2, zArr, w7fVar, (byte) 3));
            h7bVar.show();
            return;
        }
        o5bVar.Z(str, dwbVar, new s3b(d8fVar, zArr, w7fVar));
    }
}
