package defpackage;

import android.text.Layout;
public final class rjc {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public txb r;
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

    public final void a(rjc rjcVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (rjcVar != null) {
            if (!this.c && rjcVar.c) {
                this.b = rjcVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = rjcVar.h;
            }
            if (this.i == -1) {
                this.i = rjcVar.i;
            }
            if (this.a == null && (str = rjcVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = rjcVar.f;
            }
            if (this.g == -1) {
                this.g = rjcVar.g;
            }
            if (this.n == -1) {
                this.n = rjcVar.n;
            }
            if (this.o == null && (alignment2 = rjcVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = rjcVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = rjcVar.q;
            }
            if (this.j == -1) {
                this.j = rjcVar.j;
                this.k = rjcVar.k;
            }
            if (this.r == null) {
                this.r = rjcVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = rjcVar.s;
            }
            if (this.t == null) {
                this.t = rjcVar.t;
            }
            if (this.u == null) {
                this.u = rjcVar.u;
            }
            if (this.v == null) {
                this.v = rjcVar.v;
            }
            if (!this.e && rjcVar.e) {
                this.d = rjcVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = rjcVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
