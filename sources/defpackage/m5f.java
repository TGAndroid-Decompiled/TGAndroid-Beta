package defpackage;

import android.text.Layout;
public final class m5f {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public cje r;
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

    public final void a(m5f m5fVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (m5fVar != null) {
            if (!this.c && m5fVar.c) {
                this.b = m5fVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = m5fVar.h;
            }
            if (this.i == -1) {
                this.i = m5fVar.i;
            }
            if (this.a == null && (str = m5fVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = m5fVar.f;
            }
            if (this.g == -1) {
                this.g = m5fVar.g;
            }
            if (this.n == -1) {
                this.n = m5fVar.n;
            }
            if (this.o == null && (alignment2 = m5fVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = m5fVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = m5fVar.q;
            }
            if (this.j == -1) {
                this.j = m5fVar.j;
                this.k = m5fVar.k;
            }
            if (this.r == null) {
                this.r = m5fVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = m5fVar.s;
            }
            if (this.t == null) {
                this.t = m5fVar.t;
            }
            if (this.u == null) {
                this.u = m5fVar.u;
            }
            if (this.v == null) {
                this.v = m5fVar.v;
            }
            if (!this.e && m5fVar.e) {
                this.d = m5fVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = m5fVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
