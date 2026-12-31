package defpackage;

import android.text.Layout;
public final class sdf {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public ese r;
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

    public final void a(sdf sdfVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (sdfVar != null) {
            if (!this.c && sdfVar.c) {
                this.b = sdfVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = sdfVar.h;
            }
            if (this.i == -1) {
                this.i = sdfVar.i;
            }
            if (this.a == null && (str = sdfVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = sdfVar.f;
            }
            if (this.g == -1) {
                this.g = sdfVar.g;
            }
            if (this.n == -1) {
                this.n = sdfVar.n;
            }
            if (this.o == null && (alignment2 = sdfVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = sdfVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = sdfVar.q;
            }
            if (this.j == -1) {
                this.j = sdfVar.j;
                this.k = sdfVar.k;
            }
            if (this.r == null) {
                this.r = sdfVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = sdfVar.s;
            }
            if (this.t == null) {
                this.t = sdfVar.t;
            }
            if (this.u == null) {
                this.u = sdfVar.u;
            }
            if (this.v == null) {
                this.v = sdfVar.v;
            }
            if (!this.e && sdfVar.e) {
                this.d = sdfVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = sdfVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
