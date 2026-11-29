package defpackage;

import android.text.Layout;
public final class s9c {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public gob r;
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

    public final void a(s9c s9cVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (s9cVar != null) {
            if (!this.c && s9cVar.c) {
                this.b = s9cVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = s9cVar.h;
            }
            if (this.i == -1) {
                this.i = s9cVar.i;
            }
            if (this.a == null && (str = s9cVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = s9cVar.f;
            }
            if (this.g == -1) {
                this.g = s9cVar.g;
            }
            if (this.n == -1) {
                this.n = s9cVar.n;
            }
            if (this.o == null && (alignment2 = s9cVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = s9cVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = s9cVar.q;
            }
            if (this.j == -1) {
                this.j = s9cVar.j;
                this.k = s9cVar.k;
            }
            if (this.r == null) {
                this.r = s9cVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = s9cVar.s;
            }
            if (this.t == null) {
                this.t = s9cVar.t;
            }
            if (this.u == null) {
                this.u = s9cVar.u;
            }
            if (this.v == null) {
                this.v = s9cVar.v;
            }
            if (!this.e && s9cVar.e) {
                this.d = s9cVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = s9cVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
