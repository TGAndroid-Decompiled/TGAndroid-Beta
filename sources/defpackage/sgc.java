package defpackage;

import android.text.Layout;
public final class sgc {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public cvb r;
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

    public final void a(sgc sgcVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (sgcVar != null) {
            if (!this.c && sgcVar.c) {
                this.b = sgcVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = sgcVar.h;
            }
            if (this.i == -1) {
                this.i = sgcVar.i;
            }
            if (this.a == null && (str = sgcVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = sgcVar.f;
            }
            if (this.g == -1) {
                this.g = sgcVar.g;
            }
            if (this.n == -1) {
                this.n = sgcVar.n;
            }
            if (this.o == null && (alignment2 = sgcVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = sgcVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = sgcVar.q;
            }
            if (this.j == -1) {
                this.j = sgcVar.j;
                this.k = sgcVar.k;
            }
            if (this.r == null) {
                this.r = sgcVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = sgcVar.s;
            }
            if (this.t == null) {
                this.t = sgcVar.t;
            }
            if (this.u == null) {
                this.u = sgcVar.u;
            }
            if (this.v == null) {
                this.v = sgcVar.v;
            }
            if (!this.e && sgcVar.e) {
                this.d = sgcVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = sgcVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
