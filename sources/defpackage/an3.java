package defpackage;

import java.util.ArrayList;
public final class an3 {
    public final cn3 a;
    public final xm3 b;
    public final String c;
    public final af d;
    public volatile int[] g;
    public int i;
    public boolean j;
    public volatile boolean k;
    public volatile boolean l;
    public volatile String n;
    public do3 o;
    public final StringBuilder e = new StringBuilder();
    public final ArrayList f = new ArrayList();
    public String h = "";
    public volatile int m = -1;

    public an3(cn3 cn3Var, zm3 zm3Var, af afVar) {
        this.a = cn3Var;
        this.b = (xm3) zm3Var.b;
        this.c = (String) zm3Var.c;
        this.d = afVar;
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.a(java.lang.String):void");
    }

    public final void b(Runnable runnable) {
        String sb = this.e.toString();
        String str = this.h;
        boolean z = this.j;
        int i = this.i;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        gl.d3(new dt(this, iArr, sb, str, z, i, runnable));
    }
}
