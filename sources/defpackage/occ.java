package defpackage;

import android.text.Layout;
public final class occ {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public crb r;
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

    public final void a(occ occVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (occVar != null) {
            if (!this.c && occVar.c) {
                this.b = occVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = occVar.h;
            }
            if (this.i == -1) {
                this.i = occVar.i;
            }
            if (this.a == null && (str = occVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = occVar.f;
            }
            if (this.g == -1) {
                this.g = occVar.g;
            }
            if (this.n == -1) {
                this.n = occVar.n;
            }
            if (this.o == null && (alignment2 = occVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = occVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = occVar.q;
            }
            if (this.j == -1) {
                this.j = occVar.j;
                this.k = occVar.k;
            }
            if (this.r == null) {
                this.r = occVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = occVar.s;
            }
            if (this.t == null) {
                this.t = occVar.t;
            }
            if (this.u == null) {
                this.u = occVar.u;
            }
            if (this.v == null) {
                this.v = occVar.v;
            }
            if (!this.e && occVar.e) {
                this.d = occVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = occVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
