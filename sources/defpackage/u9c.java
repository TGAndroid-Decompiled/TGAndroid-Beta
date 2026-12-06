package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class u9c {
    public static final u9c J = new u9c(new t9c());
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;
    public static final String r0;
    public static final String s0;
    public static final String t0;
    public static final String u0;
    public static final String v0;
    public final int A;
    public final boolean B;
    public final int C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final ct5 H;
    public final kt5 I;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;
    public final boolean l;
    public final ig9 m;
    public final ig9 n;
    public final ig9 o;
    public final int p;
    public final ig9 q;
    public final ig9 r;
    public final int s;
    public final int t;
    public final int u;
    public final ig9 v;
    public final s9c w;
    public final boolean x;
    public final ig9 y;
    public final ig9 z;

    static {
        String str = dkc.a;
        K = "1";
        L = "2";
        M = "3";
        N = "4";
        O = "5";
        P = "6";
        Q = "7";
        R = "8";
        S = "9";
        T = "a";
        U = "b";
        V = "c";
        W = "d";
        X = "e";
        Y = "f";
        Z = "g";
        a0 = "h";
        b0 = "i";
        c0 = "j";
        d0 = "k";
        e0 = "l";
        f0 = "m";
        g0 = "n";
        h0 = "o";
        i0 = "p";
        j0 = "q";
        k0 = "r";
        l0 = "s";
        m0 = "t";
        n0 = "u";
        o0 = "v";
        p0 = "w";
        q0 = "x";
        r0 = "y";
        s0 = "z";
        t0 = "10";
        u0 = "11";
        v0 = "12";
    }

    public u9c(t9c t9cVar) {
        this.a = t9cVar.a;
        this.b = t9cVar.b;
        this.c = t9cVar.c;
        this.d = t9cVar.d;
        this.e = t9cVar.e;
        this.f = t9cVar.f;
        this.g = t9cVar.g;
        this.h = t9cVar.h;
        this.i = t9cVar.i;
        this.j = t9cVar.j;
        this.k = t9cVar.k;
        this.l = t9cVar.l;
        this.m = t9cVar.m;
        this.n = t9cVar.n;
        this.o = t9cVar.o;
        this.p = t9cVar.p;
        this.q = t9cVar.q;
        this.s = t9cVar.s;
        this.t = t9cVar.t;
        this.r = t9cVar.r;
        this.u = t9cVar.u;
        this.v = t9cVar.v;
        this.w = t9cVar.w;
        this.x = t9cVar.x;
        this.y = t9cVar.y;
        this.A = t9cVar.z;
        this.B = t9cVar.A;
        this.z = t9cVar.B;
        this.C = t9cVar.C;
        this.D = t9cVar.D;
        this.E = t9cVar.E;
        this.F = t9cVar.F;
        this.G = t9cVar.G;
        this.H = ct5.b(t9cVar.H);
        this.I = kt5.q(t9cVar.I);
    }

    public static u9c b(Bundle bundle) {
        boolean z;
        s9c s9cVar;
        ig9 b;
        ?? obj = new Object();
        u9c u9cVar = J;
        obj.a = bundle.getInt(P, u9cVar.a);
        obj.b = bundle.getInt(Q, u9cVar.b);
        obj.c = bundle.getInt(R, u9cVar.c);
        obj.d = bundle.getInt(S, u9cVar.d);
        obj.e = bundle.getInt(T, u9cVar.e);
        obj.f = bundle.getInt(U, u9cVar.f);
        obj.g = bundle.getInt(V, u9cVar.g);
        obj.h = bundle.getInt(W, u9cVar.h);
        obj.i = bundle.getInt(X, u9cVar.i);
        int i = bundle.getInt(Y, u9cVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, u9cVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, u9cVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = ys5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = ys5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = ys5.r(stringArray3);
        obj.p = bundle.getInt(i0, u9cVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = t9c.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = ys5.r(stringArray5);
        obj.s = bundle.getInt(L, u9cVar.s);
        obj.t = bundle.getInt(b0, u9cVar.t);
        obj.u = bundle.getInt(c0, u9cVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = ys5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            a12 a12Var = new a12();
            String str = s9c.e;
            s9c s9cVar2 = s9c.d;
            a12Var.a = bundle2.getInt(str, s9cVar2.a);
            a12Var.b = bundle2.getBoolean(s9c.f, s9cVar2.b);
            a12Var.c = bundle2.getBoolean(s9c.g, s9cVar2.c);
            s9cVar = new s9c(a12Var);
        } else {
            a12 a12Var2 = new a12();
            s9c s9cVar3 = s9c.d;
            a12Var2.a = bundle.getInt(k0, s9cVar3.a);
            a12Var2.b = bundle.getBoolean(l0, s9cVar3.b);
            a12Var2.c = bundle.getBoolean(m0, s9cVar3.c);
            s9cVar = new s9c(a12Var2);
        }
        obj.w = s9cVar;
        obj.x = bundle.getBoolean(s0, u9cVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = t9c.e(stringArray7);
        obj.z = bundle.getInt(N, u9cVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, u9cVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, u9cVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = ys5.r(stringArray8);
        obj.D = bundle.getBoolean(O, u9cVar.D);
        obj.E = bundle.getBoolean(o0, u9cVar.E);
        obj.F = bundle.getBoolean(e0, u9cVar.F);
        obj.G = bundle.getBoolean(f0, u9cVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = ig9.e;
        } else {
            b = i41.b(new t41((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            r9c r9cVar = (r9c) b.get(i2);
            obj.H.put(r9cVar.a, r9cVar);
        }
        int[] intArray = bundle.getIntArray(h0);
        int[] iArr = new int[0];
        if (intArray == null) {
            intArray = iArr;
        }
        obj.I = new HashSet();
        for (int i3 : intArray) {
            obj.I.add(Integer.valueOf(i3));
        }
        return new u9c(obj);
    }

    public t9c a() {
        ?? obj = new Object();
        obj.d(this);
        return obj;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(P, this.a);
        bundle.putInt(Q, this.b);
        bundle.putInt(R, this.c);
        bundle.putInt(S, this.d);
        bundle.putInt(T, this.e);
        bundle.putInt(U, this.f);
        bundle.putInt(V, this.g);
        bundle.putInt(W, this.h);
        bundle.putInt(X, this.i);
        bundle.putInt(Y, this.j);
        bundle.putBoolean(q0, this.k);
        bundle.putBoolean(Z, this.l);
        ig9 ig9Var = this.m;
        bundle.putStringArray(a0, (String[]) ig9Var.toArray(new String[0]));
        bundle.putStringArray(p0, (String[]) this.o.toArray(new String[0]));
        bundle.putStringArray(t0, (String[]) this.n.toArray(new String[0]));
        bundle.putInt(i0, this.p);
        bundle.putStringArray(K, (String[]) this.q.toArray(new String[0]));
        bundle.putInt(L, this.s);
        bundle.putInt(b0, this.t);
        bundle.putInt(c0, this.u);
        bundle.putStringArray(u0, (String[]) this.r.toArray(new String[0]));
        bundle.putStringArray(d0, (String[]) this.v.toArray(new String[0]));
        bundle.putBoolean(s0, this.x);
        bundle.putStringArray(M, (String[]) this.y.toArray(new String[0]));
        bundle.putInt(N, this.A);
        bundle.putBoolean(r0, this.B);
        bundle.putStringArray(v0, (String[]) this.z.toArray(new String[0]));
        bundle.putInt(j0, this.C);
        bundle.putBoolean(O, this.D);
        s9c s9cVar = this.w;
        bundle.putInt(k0, s9cVar.a);
        boolean z = s9cVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = s9cVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(s9c.e, s9cVar.a);
        bundle2.putBoolean(s9c.f, z);
        bundle2.putBoolean(s9c.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        ss5<r9c> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (r9c r9cVar : values) {
            r9cVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(r9c.c, r9cVar.a.c());
            bundle3.putIntArray(r9c.d, oye.e(r9cVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, oye.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                u9c u9cVar = (u9c) obj;
                if (this.a == u9cVar.a && this.b == u9cVar.b && this.c == u9cVar.c && this.d == u9cVar.d && this.e == u9cVar.e && this.f == u9cVar.f && this.g == u9cVar.g && this.h == u9cVar.h && this.l == u9cVar.l && this.i == u9cVar.i && this.j == u9cVar.j && this.k == u9cVar.k && this.m.equals(u9cVar.m) && this.n.equals(u9cVar.n) && this.o.equals(u9cVar.o) && this.p == u9cVar.p && this.q.equals(u9cVar.q) && this.s == u9cVar.s && this.t == u9cVar.t && this.r.equals(u9cVar.r) && this.u == u9cVar.u && this.v.equals(u9cVar.v) && this.w.equals(u9cVar.w) && this.x == u9cVar.x && this.z.equals(u9cVar.z) && this.y.equals(u9cVar.y) && this.A == u9cVar.A && this.B == u9cVar.B && this.C == u9cVar.C && this.D == u9cVar.D && this.E == u9cVar.E && this.F == u9cVar.F && this.G == u9cVar.G && o1f.b(this.H, u9cVar.H) && this.I.equals(u9cVar.I)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = this.m.hashCode();
        int hashCode2 = this.n.hashCode();
        int hashCode3 = this.o.hashCode();
        int hashCode4 = this.q.hashCode();
        int hashCode5 = this.r.hashCode();
        int hashCode6 = this.v.hashCode();
        int hashCode7 = this.w.hashCode();
        int hashCode8 = this.y.hashCode();
        int hashCode9 = this.z.hashCode();
        int hashCode10 = this.H.hashCode();
        return this.I.hashCode() + ((hashCode10 + ((((((((((((hashCode9 + ((((((hashCode8 + ((((hashCode7 + ((hashCode6 + ((((hashCode5 + ((((((hashCode4 + ((((hashCode3 + ((hashCode2 + ((hashCode + ((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31)) * 31)) * 31)) * 31) + this.p) * 31)) * 31) + this.s) * 31) + this.t) * 31)) * 31) + this.u) * 31)) * 31)) * 31) + (this.x ? 1 : 0)) * 31)) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31)) * 31);
    }
}
