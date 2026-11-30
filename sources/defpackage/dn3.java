package defpackage;

import java.util.ArrayList;
public final class dn3 {
    public final fn3 a;
    public final an3 b;
    public final String c;
    public final bf d;
    public volatile int[] g;
    public int i;
    public boolean j;
    public volatile boolean k;
    public volatile boolean l;
    public volatile String n;
    public go3 o;
    public final StringBuilder e = new StringBuilder();
    public final ArrayList f = new ArrayList();
    public String h = "";
    public volatile int m = -1;

    public dn3(fn3 fn3Var, cn3 cn3Var, bf bfVar) {
        this.a = fn3Var;
        this.b = (an3) cn3Var.b;
        this.c = (String) cn3Var.c;
        this.d = bfVar;
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn3.a(java.lang.String):void");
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
        hl.d3(new dt(this, iArr, sb, str, z, i, runnable));
    }
}
