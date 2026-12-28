package defpackage;

import android.text.Layout;
public final class u1f {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public gge r;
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

    public final void a(u1f u1fVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (u1fVar != null) {
            if (!this.c && u1fVar.c) {
                this.b = u1fVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = u1fVar.h;
            }
            if (this.i == -1) {
                this.i = u1fVar.i;
            }
            if (this.a == null && (str = u1fVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = u1fVar.f;
            }
            if (this.g == -1) {
                this.g = u1fVar.g;
            }
            if (this.n == -1) {
                this.n = u1fVar.n;
            }
            if (this.o == null && (alignment2 = u1fVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = u1fVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = u1fVar.q;
            }
            if (this.j == -1) {
                this.j = u1fVar.j;
                this.k = u1fVar.k;
            }
            if (this.r == null) {
                this.r = u1fVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = u1fVar.s;
            }
            if (this.t == null) {
                this.t = u1fVar.t;
            }
            if (this.u == null) {
                this.u = u1fVar.u;
            }
            if (this.v == null) {
                this.v = u1fVar.v;
            }
            if (!this.e && u1fVar.e) {
                this.d = u1fVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = u1fVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
