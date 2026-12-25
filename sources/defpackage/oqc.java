package defpackage;

import android.text.Layout;
public final class oqc {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public j4c r;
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

    public final void a(oqc oqcVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (oqcVar != null) {
            if (!this.c && oqcVar.c) {
                this.b = oqcVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = oqcVar.h;
            }
            if (this.i == -1) {
                this.i = oqcVar.i;
            }
            if (this.a == null && (str = oqcVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = oqcVar.f;
            }
            if (this.g == -1) {
                this.g = oqcVar.g;
            }
            if (this.n == -1) {
                this.n = oqcVar.n;
            }
            if (this.o == null && (alignment2 = oqcVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = oqcVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = oqcVar.q;
            }
            if (this.j == -1) {
                this.j = oqcVar.j;
                this.k = oqcVar.k;
            }
            if (this.r == null) {
                this.r = oqcVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = oqcVar.s;
            }
            if (this.t == null) {
                this.t = oqcVar.t;
            }
            if (this.u == null) {
                this.u = oqcVar.u;
            }
            if (this.v == null) {
                this.v = oqcVar.v;
            }
            if (!this.e && oqcVar.e) {
                this.d = oqcVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = oqcVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
