package defpackage;

import android.text.Layout;
public final class pcc {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public drb r;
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

    public final void a(pcc pccVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (pccVar != null) {
            if (!this.c && pccVar.c) {
                this.b = pccVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = pccVar.h;
            }
            if (this.i == -1) {
                this.i = pccVar.i;
            }
            if (this.a == null && (str = pccVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = pccVar.f;
            }
            if (this.g == -1) {
                this.g = pccVar.g;
            }
            if (this.n == -1) {
                this.n = pccVar.n;
            }
            if (this.o == null && (alignment2 = pccVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = pccVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = pccVar.q;
            }
            if (this.j == -1) {
                this.j = pccVar.j;
                this.k = pccVar.k;
            }
            if (this.r == null) {
                this.r = pccVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = pccVar.s;
            }
            if (this.t == null) {
                this.t = pccVar.t;
            }
            if (this.u == null) {
                this.u = pccVar.u;
            }
            if (this.v == null) {
                this.v = pccVar.v;
            }
            if (!this.e && pccVar.e) {
                this.d = pccVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = pccVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
