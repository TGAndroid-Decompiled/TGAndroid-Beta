package defpackage;

import android.text.Layout;
public final class bhc {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public lvb r;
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

    public final void a(bhc bhcVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (bhcVar != null) {
            if (!this.c && bhcVar.c) {
                this.b = bhcVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = bhcVar.h;
            }
            if (this.i == -1) {
                this.i = bhcVar.i;
            }
            if (this.a == null && (str = bhcVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = bhcVar.f;
            }
            if (this.g == -1) {
                this.g = bhcVar.g;
            }
            if (this.n == -1) {
                this.n = bhcVar.n;
            }
            if (this.o == null && (alignment2 = bhcVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = bhcVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = bhcVar.q;
            }
            if (this.j == -1) {
                this.j = bhcVar.j;
                this.k = bhcVar.k;
            }
            if (this.r == null) {
                this.r = bhcVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = bhcVar.s;
            }
            if (this.t == null) {
                this.t = bhcVar.t;
            }
            if (this.u == null) {
                this.u = bhcVar.u;
            }
            if (this.v == null) {
                this.v = bhcVar.v;
            }
            if (!this.e && bhcVar.e) {
                this.d = bhcVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = bhcVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
