package defpackage;

import android.text.Layout;
public final class kec {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public xsb r;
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

    public final void a(kec kecVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (kecVar != null) {
            if (!this.c && kecVar.c) {
                this.b = kecVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = kecVar.h;
            }
            if (this.i == -1) {
                this.i = kecVar.i;
            }
            if (this.a == null && (str = kecVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = kecVar.f;
            }
            if (this.g == -1) {
                this.g = kecVar.g;
            }
            if (this.n == -1) {
                this.n = kecVar.n;
            }
            if (this.o == null && (alignment2 = kecVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = kecVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = kecVar.q;
            }
            if (this.j == -1) {
                this.j = kecVar.j;
                this.k = kecVar.k;
            }
            if (this.r == null) {
                this.r = kecVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = kecVar.s;
            }
            if (this.t == null) {
                this.t = kecVar.t;
            }
            if (this.u == null) {
                this.u = kecVar.u;
            }
            if (this.v == null) {
                this.v = kecVar.v;
            }
            if (!this.e && kecVar.e) {
                this.d = kecVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = kecVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
