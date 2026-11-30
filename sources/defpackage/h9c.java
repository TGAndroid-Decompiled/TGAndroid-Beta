package defpackage;

import android.text.Layout;
public final class h9c {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public unb r;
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

    public final void a(h9c h9cVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (h9cVar != null) {
            if (!this.c && h9cVar.c) {
                this.b = h9cVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = h9cVar.h;
            }
            if (this.i == -1) {
                this.i = h9cVar.i;
            }
            if (this.a == null && (str = h9cVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = h9cVar.f;
            }
            if (this.g == -1) {
                this.g = h9cVar.g;
            }
            if (this.n == -1) {
                this.n = h9cVar.n;
            }
            if (this.o == null && (alignment2 = h9cVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = h9cVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = h9cVar.q;
            }
            if (this.j == -1) {
                this.j = h9cVar.j;
                this.k = h9cVar.k;
            }
            if (this.r == null) {
                this.r = h9cVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = h9cVar.s;
            }
            if (this.t == null) {
                this.t = h9cVar.t;
            }
            if (this.u == null) {
                this.u = h9cVar.u;
            }
            if (this.v == null) {
                this.v = h9cVar.v;
            }
            if (!this.e && h9cVar.e) {
                this.d = h9cVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = h9cVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
