package defpackage;

import android.text.Layout;
public final class dhc {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public nvb r;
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

    public final void a(dhc dhcVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (dhcVar != null) {
            if (!this.c && dhcVar.c) {
                this.b = dhcVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = dhcVar.h;
            }
            if (this.i == -1) {
                this.i = dhcVar.i;
            }
            if (this.a == null && (str = dhcVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = dhcVar.f;
            }
            if (this.g == -1) {
                this.g = dhcVar.g;
            }
            if (this.n == -1) {
                this.n = dhcVar.n;
            }
            if (this.o == null && (alignment2 = dhcVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = dhcVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = dhcVar.q;
            }
            if (this.j == -1) {
                this.j = dhcVar.j;
                this.k = dhcVar.k;
            }
            if (this.r == null) {
                this.r = dhcVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = dhcVar.s;
            }
            if (this.t == null) {
                this.t = dhcVar.t;
            }
            if (this.u == null) {
                this.u = dhcVar.u;
            }
            if (this.v == null) {
                this.v = dhcVar.v;
            }
            if (!this.e && dhcVar.e) {
                this.d = dhcVar.d;
                this.e = true;
            }
            if (this.m == -1 && (i = dhcVar.m) != -1) {
                this.m = i;
            }
        }
    }
}
