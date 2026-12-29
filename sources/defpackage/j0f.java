package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class j0f {
    public static final j0f J = new j0f(new i0f());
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
    public final jv5 H;
    public final rv5 I;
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
    public final gj9 m;
    public final gj9 n;
    public final gj9 o;
    public final int p;
    public final gj9 q;
    public final gj9 r;
    public final int s;
    public final int t;
    public final int u;
    public final gj9 v;
    public final h0f w;
    public final boolean x;
    public final gj9 y;
    public final gj9 z;

    static {
        String str = lbf.a;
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

    public j0f(i0f i0fVar) {
        this.a = i0fVar.a;
        this.b = i0fVar.b;
        this.c = i0fVar.c;
        this.d = i0fVar.d;
        this.e = i0fVar.e;
        this.f = i0fVar.f;
        this.g = i0fVar.g;
        this.h = i0fVar.h;
        this.i = i0fVar.i;
        this.j = i0fVar.j;
        this.k = i0fVar.k;
        this.l = i0fVar.l;
        this.m = i0fVar.m;
        this.n = i0fVar.n;
        this.o = i0fVar.o;
        this.p = i0fVar.p;
        this.q = i0fVar.q;
        this.s = i0fVar.s;
        this.t = i0fVar.t;
        this.r = i0fVar.r;
        this.u = i0fVar.u;
        this.v = i0fVar.v;
        this.w = i0fVar.w;
        this.x = i0fVar.x;
        this.y = i0fVar.y;
        this.A = i0fVar.z;
        this.B = i0fVar.A;
        this.z = i0fVar.B;
        this.C = i0fVar.C;
        this.D = i0fVar.D;
        this.E = i0fVar.E;
        this.F = i0fVar.F;
        this.G = i0fVar.G;
        this.H = jv5.b(i0fVar.H);
        this.I = rv5.q(i0fVar.I);
    }

    public static j0f b(Bundle bundle) {
        boolean z;
        h0f h0fVar;
        gj9 b;
        ?? obj = new Object();
        j0f j0fVar = J;
        obj.a = bundle.getInt(P, j0fVar.a);
        obj.b = bundle.getInt(Q, j0fVar.b);
        obj.c = bundle.getInt(R, j0fVar.c);
        obj.d = bundle.getInt(S, j0fVar.d);
        obj.e = bundle.getInt(T, j0fVar.e);
        obj.f = bundle.getInt(U, j0fVar.f);
        obj.g = bundle.getInt(V, j0fVar.g);
        obj.h = bundle.getInt(W, j0fVar.h);
        obj.i = bundle.getInt(X, j0fVar.i);
        int i = bundle.getInt(Y, j0fVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, j0fVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, j0fVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = fv5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = fv5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = fv5.r(stringArray3);
        obj.p = bundle.getInt(i0, j0fVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = i0f.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = fv5.r(stringArray5);
        obj.s = bundle.getInt(L, j0fVar.s);
        obj.t = bundle.getInt(b0, j0fVar.t);
        obj.u = bundle.getInt(c0, j0fVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = fv5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            z02 z02Var = new z02();
            String str = h0f.e;
            h0f h0fVar2 = h0f.d;
            z02Var.a = bundle2.getInt(str, h0fVar2.a);
            z02Var.b = bundle2.getBoolean(h0f.f, h0fVar2.b);
            z02Var.c = bundle2.getBoolean(h0f.g, h0fVar2.c);
            h0fVar = new h0f(z02Var);
        } else {
            z02 z02Var2 = new z02();
            h0f h0fVar3 = h0f.d;
            z02Var2.a = bundle.getInt(k0, h0fVar3.a);
            z02Var2.b = bundle.getBoolean(l0, h0fVar3.b);
            z02Var2.c = bundle.getBoolean(m0, h0fVar3.c);
            h0fVar = new h0f(z02Var2);
        }
        obj.w = h0fVar;
        obj.x = bundle.getBoolean(s0, j0fVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = i0f.e(stringArray7);
        obj.z = bundle.getInt(N, j0fVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, j0fVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, j0fVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = fv5.r(stringArray8);
        obj.D = bundle.getBoolean(O, j0fVar.D);
        obj.E = bundle.getBoolean(o0, j0fVar.E);
        obj.F = bundle.getBoolean(e0, j0fVar.F);
        obj.G = bundle.getBoolean(f0, j0fVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = gj9.e;
        } else {
            b = w41.b(new h51((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            g0f g0fVar = (g0f) b.get(i2);
            obj.H.put(g0fVar.a, g0fVar);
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
        return new j0f(obj);
    }

    public i0f a() {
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
        gj9 gj9Var = this.m;
        bundle.putStringArray(a0, (String[]) gj9Var.toArray(new String[0]));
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
        h0f h0fVar = this.w;
        bundle.putInt(k0, h0fVar.a);
        boolean z = h0fVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = h0fVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(h0f.e, h0fVar.a);
        bundle2.putBoolean(h0f.f, z);
        bundle2.putBoolean(h0f.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        av5<g0f> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (g0f g0fVar : values) {
            g0fVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(g0f.c, g0fVar.a.c());
            bundle3.putIntArray(g0f.d, xsh.f(g0fVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, xsh.f(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                j0f j0fVar = (j0f) obj;
                if (this.a == j0fVar.a && this.b == j0fVar.b && this.c == j0fVar.c && this.d == j0fVar.d && this.e == j0fVar.e && this.f == j0fVar.f && this.g == j0fVar.g && this.h == j0fVar.h && this.l == j0fVar.l && this.i == j0fVar.i && this.j == j0fVar.j && this.k == j0fVar.k && this.m.equals(j0fVar.m) && this.n.equals(j0fVar.n) && this.o.equals(j0fVar.o) && this.p == j0fVar.p && this.q.equals(j0fVar.q) && this.s == j0fVar.s && this.t == j0fVar.t && this.r.equals(j0fVar.r) && this.u == j0fVar.u && this.v.equals(j0fVar.v) && this.w.equals(j0fVar.w) && this.x == j0fVar.x && this.z.equals(j0fVar.z) && this.y.equals(j0fVar.y) && this.A == j0fVar.A && this.B == j0fVar.B && this.C == j0fVar.C && this.D == j0fVar.D && this.E == j0fVar.E && this.F == j0fVar.F && this.G == j0fVar.G && zuh.b(this.H, j0fVar.H) && this.I.equals(j0fVar.I)) {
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
