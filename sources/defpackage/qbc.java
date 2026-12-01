package defpackage;

import android.text.Layout;
public final class qbc {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public fqb r;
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

    public final void a(qbc qbcVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (qbcVar != null) {
            if (!this.c && qbcVar.c) {
                this.b = qbcVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = qbcVar.h;
            }
            if (this.i == -1) {
                this.i = qbcVar.i;
            }
            if (this.a == null && (str = qbcVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = qbcVar.f;
            }
            if (this.g == -1) {
                this.g = qbcVar.g;
            }
            if (this.n == -1) {
                this.n = qbcVar.n;
            }
            if (this.o == null && (alignment2 = qbcVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = qbcVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = qbcVar.q;
            }
            if (this.j == -1) {
                this.j = qbcVar.j;
                this.k = qbcVar.k;
            }
            if (this.r == null) {
                this.r = qbcVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = qbcVar.s;
            }
            if (this.t == null) {
                this.t = qbcVar.t;
            }
            if (this.u == null) {
                this.u = qbcVar.u;
            }
            if (this.v == null) {
                this.v = qbcVar.v;
            }
            if (!this.e && qbcVar.e) {
                this.d = qbcVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = qbcVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
