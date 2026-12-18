package defpackage;

import android.text.Layout;
public final class spc {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public o3c r;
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

    public final void a(spc spcVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (spcVar != null) {
            if (!this.c && spcVar.c) {
                this.b = spcVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = spcVar.h;
            }
            if (this.i == -1) {
                this.i = spcVar.i;
            }
            if (this.a == null && (str = spcVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = spcVar.f;
            }
            if (this.g == -1) {
                this.g = spcVar.g;
            }
            if (this.n == -1) {
                this.n = spcVar.n;
            }
            if (this.o == null && (alignment2 = spcVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = spcVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = spcVar.q;
            }
            if (this.j == -1) {
                this.j = spcVar.j;
                this.k = spcVar.k;
            }
            if (this.r == null) {
                this.r = spcVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = spcVar.s;
            }
            if (this.t == null) {
                this.t = spcVar.t;
            }
            if (this.u == null) {
                this.u = spcVar.u;
            }
            if (this.v == null) {
                this.v = spcVar.v;
            }
            if (!this.e && spcVar.e) {
                this.d = spcVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = spcVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
