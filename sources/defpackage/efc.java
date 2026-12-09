package defpackage;

import android.text.Layout;
public final class efc {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public ttb r;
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

    public final void a(efc efcVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (efcVar != null) {
            if (!this.c && efcVar.c) {
                this.b = efcVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = efcVar.h;
            }
            if (this.i == -1) {
                this.i = efcVar.i;
            }
            if (this.a == null && (str = efcVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = efcVar.f;
            }
            if (this.g == -1) {
                this.g = efcVar.g;
            }
            if (this.n == -1) {
                this.n = efcVar.n;
            }
            if (this.o == null && (alignment2 = efcVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = efcVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = efcVar.q;
            }
            if (this.j == -1) {
                this.j = efcVar.j;
                this.k = efcVar.k;
            }
            if (this.r == null) {
                this.r = efcVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = efcVar.s;
            }
            if (this.t == null) {
                this.t = efcVar.t;
            }
            if (this.u == null) {
                this.u = efcVar.u;
            }
            if (this.v == null) {
                this.v = efcVar.v;
            }
            if (!this.e && efcVar.e) {
                this.d = efcVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = efcVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
