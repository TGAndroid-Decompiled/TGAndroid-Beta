package defpackage;

import android.text.Layout;
public final class bbe {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public uod r;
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

    public final void a(bbe bbeVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (bbeVar != null) {
            if (!this.c && bbeVar.c) {
                this.b = bbeVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = bbeVar.h;
            }
            if (this.i == -1) {
                this.i = bbeVar.i;
            }
            if (this.a == null && (str = bbeVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = bbeVar.f;
            }
            if (this.g == -1) {
                this.g = bbeVar.g;
            }
            if (this.n == -1) {
                this.n = bbeVar.n;
            }
            if (this.o == null && (alignment2 = bbeVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = bbeVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = bbeVar.q;
            }
            if (this.j == -1) {
                this.j = bbeVar.j;
                this.k = bbeVar.k;
            }
            if (this.r == null) {
                this.r = bbeVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = bbeVar.s;
            }
            if (this.t == null) {
                this.t = bbeVar.t;
            }
            if (this.u == null) {
                this.u = bbeVar.u;
            }
            if (this.v == null) {
                this.v = bbeVar.v;
            }
            if (!this.e && bbeVar.e) {
                this.d = bbeVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = bbeVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
