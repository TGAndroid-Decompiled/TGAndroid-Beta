package defpackage;

import java.util.ArrayList;
public final class n9g {
    public long A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public int G;
    public double H;
    public double I;
    public double J;
    public long K;
    public boolean L;
    public int M;
    public boolean N;
    public final Runnable O;
    public final String a;
    public final int b;
    public final long c;
    public final int d;
    public final int e;
    public final int f;
    public final byte[] g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final long l;
    public final String m;
    public final long n;
    public final boolean o;
    public at0 p;
    public String q;
    public String r;
    public long s;
    public qgc t;
    public String u;
    public w9g v;
    public fq9 w;
    public final ArrayList x;
    public fq9 y;
    public int z;

    public n9g(String str, int i, long j, int i2, long j2, qgc qgcVar, boolean z) {
        boolean z2;
        boolean z3;
        this.x = new ArrayList();
        this.O = new b5g(this, (byte) 7);
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = i2;
        this.n = j2;
        this.e = Math.max(0, qgcVar.width);
        this.f = Math.max(0, qgcVar.height);
        this.g = qgcVar.payload;
        this.k = z;
        boolean z4 = true;
        if (!z && qgcVar.is_copy) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.h = z2;
        if (!z && qgcVar.can_query && i2 > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.i = z3;
        this.j = (z || !qgcVar.background_query || i2 <= 0) ? false : z4;
        this.l = qgcVar.widget_id;
        String str2 = null;
        if (!z && !z2) {
            if (nth.D(j)) {
                str2 = "private";
            } else {
                iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
                if (O0 != null) {
                    str2 = !gd2.T(O0) ? "group" : O0.megagroup ? "supergroup" : "channel";
                }
            }
        }
        this.m = str2;
        this.t = qgcVar;
        this.q = q9g.C(qgcVar.chat_data);
        this.r = q9g.C(qgcVar.public_data);
        this.s = qgcVar.public_data_hash;
        this.o = false;
    }

    public final String a() {
        long j = this.c;
        return q9g.B(this.b, this.d, j);
    }

    public n9g(String str, int i, long j, xmb xmbVar) {
        this.x = new ArrayList();
        this.O = new b5g(this, (byte) 7);
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = 0;
        this.n = j;
        this.e = 0;
        this.f = 0;
        this.g = xmbVar.payload;
        this.k = false;
        this.h = false;
        this.i = xmbVar.can_query;
        this.j = xmbVar.background_query;
        this.l = 0L;
        this.m = null;
        this.t = null;
        this.q = q9g.C(xmbVar.chat_data);
        this.r = q9g.C(xmbVar.public_data);
        this.s = xmbVar.public_data_hash;
        this.o = true;
    }
}
