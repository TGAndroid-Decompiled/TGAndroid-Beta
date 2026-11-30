package defpackage;

import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class ar7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final String d;
    public final TLRPC.User e;
    public final TLRPC.Chat f;
    public final rp7 g;
    public final long h;
    public final String i;
    public final long[] j;
    public final int k;
    public final Uri l;
    public final byte m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final byte q;
    public final dr7 r;

    public ar7(dr7 dr7Var, int i, long j, boolean z, String str, TLRPC.User user, TLRPC.Chat chat, rp7 rp7Var, long j2, String str2, long[] jArr, int i2, Uri uri, int i3, boolean z2, boolean z3, boolean z4, int i4) {
        this.r = dr7Var;
        this.h = j2;
        this.i = str2;
        this.j = jArr;
        this.k = i2;
        this.l = uri;
        this.m = i3;
        this.n = z2;
        this.o = z3;
        this.p = z4;
        this.q = i4;
        this.a = i;
        this.d = str;
        this.e = user;
        this.f = chat;
        this.g = rp7Var;
        this.b = j;
        this.c = z;
    }

    public final void a() {
        rp7 rp7Var = this.g;
        boolean z = g11.a;
        int i = this.a;
        if (z) {
            StringBuilder m = ck9.m(i, "show dialog notification with id ", " ");
            m.append(this.b);
            m.append(" user=");
            m.append(this.e);
            m.append(" chat=");
            m.append(this.f);
            yc4.l(m.toString());
        }
        try {
            dr7.m0.e(null, i, rp7Var.b());
        } catch (SecurityException e) {
            yc4.g(e, true);
            this.r.P(rp7Var, this.b, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
        }
    }
}
