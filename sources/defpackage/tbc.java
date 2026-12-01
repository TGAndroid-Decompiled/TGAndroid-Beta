package defpackage;

import android.text.Layout;
public final class tbc {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public iqb r;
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

    public final void a(tbc tbcVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (tbcVar != null) {
            if (!this.c && tbcVar.c) {
                this.b = tbcVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = tbcVar.h;
            }
            if (this.i == -1) {
                this.i = tbcVar.i;
            }
            if (this.a == null && (str = tbcVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = tbcVar.f;
            }
            if (this.g == -1) {
                this.g = tbcVar.g;
            }
            if (this.n == -1) {
                this.n = tbcVar.n;
            }
            if (this.o == null && (alignment2 = tbcVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = tbcVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = tbcVar.q;
            }
            if (this.j == -1) {
                this.j = tbcVar.j;
                this.k = tbcVar.k;
            }
            if (this.r == null) {
                this.r = tbcVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = tbcVar.s;
            }
            if (this.t == null) {
                this.t = tbcVar.t;
            }
            if (this.u == null) {
                this.u = tbcVar.u;
            }
            if (this.v == null) {
                this.v = tbcVar.v;
            }
            if (!this.e && tbcVar.e) {
                this.d = tbcVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = tbcVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
