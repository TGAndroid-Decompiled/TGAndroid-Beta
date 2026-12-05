package defpackage;

import android.text.Layout;
public final class eec {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public qsb r;
    public String t;
    public String u;
    public String v;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(eec eecVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (eecVar != null) {
            if (!this.c && eecVar.c) {
                this.b = eecVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = eecVar.h;
            }
            if (this.i == -1) {
                this.i = eecVar.i;
            }
            if (this.a == null && (str = eecVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = eecVar.f;
            }
            if (this.g == -1) {
                this.g = eecVar.g;
            }
            if (this.n == -1) {
                this.n = eecVar.n;
            }
            if (this.o == null && (alignment2 = eecVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = eecVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = eecVar.q;
            }
            if (this.j == -1) {
                this.j = eecVar.j;
                this.k = eecVar.k;
            }
            if (this.r == null) {
                this.r = eecVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = eecVar.s;
            }
            if (this.t == null) {
                this.t = eecVar.t;
            }
            if (this.u == null) {
                this.u = eecVar.u;
            }
            if (this.v == null) {
                this.v = eecVar.v;
            }
            if (!this.e && eecVar.e) {
                this.d = eecVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = eecVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
