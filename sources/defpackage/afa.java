package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class afa {
    public static final qk8 k;
    public static final afa l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public final qk8 a;
    public final boolean b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;

    static {
        qk8 qk8Var = new qk8(null, 0, null, null, 0, 0L, 0L, -1, -1);
        k = qk8Var;
        l = new afa(qk8Var, false, -9223372036854775807L, -9223372036854775807L, 0L, 0, 0L, -9223372036854775807L, -9223372036854775807L, 0L);
        String str = jhc.a;
        m = "0";
        n = "1";
        o = "2";
        p = "3";
        q = "4";
        r = "5";
        s = "6";
        t = "7";
        u = "8";
        v = "9";
    }

    public afa(qk8 qk8Var, boolean z, long j, long j2, long j3, int i, long j4, long j5, long j6, long j7) {
        boolean z2;
        if (qk8Var.h != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        x1f.f(z == z2);
        this.a = qk8Var;
        this.b = z;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = i;
        this.g = j4;
        this.h = j5;
        this.i = j6;
        this.j = j7;
    }

    public final afa a(boolean z, boolean z2) {
        boolean z3;
        qk8 qk8Var;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        if (z && z2) {
            return this;
        }
        qk8 b = this.a.b(z, z2);
        int i = 0;
        if (z && this.b) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z) {
            j = this.d;
            long j7 = this.e;
            i = this.f;
            j4 = this.g;
            j2 = this.h;
            j3 = this.i;
            qk8Var = b;
            j5 = this.j;
            j6 = j7;
        } else {
            qk8Var = b;
            j = -9223372036854775807L;
            j2 = -9223372036854775807L;
            j3 = -9223372036854775807L;
            j4 = 0;
            j5 = 0;
            j6 = 0;
        }
        return new afa(qk8Var, z3, this.c, j, j6, i, j4, j2, j3, j5);
    }

    public final Bundle b(int i) {
        Bundle bundle = new Bundle();
        qk8 qk8Var = this.a;
        if (i < 3 || !k.a(qk8Var)) {
            bundle.putBundle(m, qk8Var.c(i));
        }
        boolean z = this.b;
        if (z) {
            bundle.putBoolean(n, z);
        }
        long j = this.c;
        if (j != -9223372036854775807L) {
            bundle.putLong(o, j);
        }
        long j2 = this.d;
        if (j2 != -9223372036854775807L) {
            bundle.putLong(p, j2);
        }
        long j3 = this.e;
        if (i < 3 || j3 != 0) {
            bundle.putLong(q, j3);
        }
        int i2 = this.f;
        if (i2 != 0) {
            bundle.putInt(r, i2);
        }
        long j4 = this.g;
        if (j4 != 0) {
            bundle.putLong(s, j4);
        }
        long j5 = this.h;
        if (j5 != -9223372036854775807L) {
            bundle.putLong(t, j5);
        }
        long j6 = this.i;
        if (j6 != -9223372036854775807L) {
            bundle.putLong(u, j6);
        }
        long j7 = this.j;
        if (i >= 3 && j7 == 0) {
            return bundle;
        }
        bundle.putLong(v, j7);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && afa.class == obj.getClass()) {
                afa afaVar = (afa) obj;
                if (this.c == afaVar.c && this.a.equals(afaVar.a) && this.b == afaVar.b && this.d == afaVar.d && this.e == afaVar.e && this.f == afaVar.f && this.g == afaVar.g && this.h == afaVar.h && this.i == afaVar.i && this.j == afaVar.j) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, Boolean.valueOf(this.b));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionPositionInfo {PositionInfo {mediaItemIndex=");
        qk8 qk8Var = this.a;
        sb.append(qk8Var.b);
        sb.append(", periodIndex=");
        sb.append(qk8Var.e);
        sb.append(", positionMs=");
        sb.append(qk8Var.f);
        sb.append(", contentPositionMs=");
        sb.append(qk8Var.g);
        sb.append(", adGroupIndex=");
        sb.append(qk8Var.h);
        sb.append(", adIndexInAdGroup=");
        sb.append(qk8Var.i);
        sb.append("}, isPlayingAd=");
        sb.append(this.b);
        sb.append(", eventTimeMs=");
        sb.append(this.c);
        sb.append(", durationMs=");
        sb.append(this.d);
        sb.append(", bufferedPositionMs=");
        sb.append(this.e);
        sb.append(", bufferedPercentage=");
        sb.append(this.f);
        sb.append(", totalBufferedDurationMs=");
        sb.append(this.g);
        sb.append(", currentLiveOffsetMs=");
        sb.append(this.h);
        sb.append(", contentDurationMs=");
        sb.append(this.i);
        sb.append(", contentBufferedPositionMs=");
        return sw6.q(sb, this.j, "}");
    }
}
