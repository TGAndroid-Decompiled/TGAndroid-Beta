package defpackage;

import android.text.Layout;
public final class oac {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public cpb r;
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

    public final void a(oac oacVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (oacVar != null) {
            if (!this.c && oacVar.c) {
                this.b = oacVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = oacVar.h;
            }
            if (this.i == -1) {
                this.i = oacVar.i;
            }
            if (this.a == null && (str = oacVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = oacVar.f;
            }
            if (this.g == -1) {
                this.g = oacVar.g;
            }
            if (this.n == -1) {
                this.n = oacVar.n;
            }
            if (this.o == null && (alignment2 = oacVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = oacVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = oacVar.q;
            }
            if (this.j == -1) {
                this.j = oacVar.j;
                this.k = oacVar.k;
            }
            if (this.r == null) {
                this.r = oacVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = oacVar.s;
            }
            if (this.t == null) {
                this.t = oacVar.t;
            }
            if (this.u == null) {
                this.u = oacVar.u;
            }
            if (this.v == null) {
                this.v = oacVar.v;
            }
            if (!this.e && oacVar.e) {
                this.d = oacVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = oacVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
