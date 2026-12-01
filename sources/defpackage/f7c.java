package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class f7c {
    public static final f7c J = new f7c(new e7c());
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
    public final tr5 H;
    public final bs5 I;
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
    public final ce9 m;
    public final ce9 n;
    public final ce9 o;
    public final int p;
    public final ce9 q;
    public final ce9 r;
    public final int s;
    public final int t;
    public final int u;
    public final ce9 v;
    public final d7c w;
    public final boolean x;
    public final ce9 y;
    public final ce9 z;

    static {
        String str = jhc.a;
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

    public f7c(e7c e7cVar) {
        this.a = e7cVar.a;
        this.b = e7cVar.b;
        this.c = e7cVar.c;
        this.d = e7cVar.d;
        this.e = e7cVar.e;
        this.f = e7cVar.f;
        this.g = e7cVar.g;
        this.h = e7cVar.h;
        this.i = e7cVar.i;
        this.j = e7cVar.j;
        this.k = e7cVar.k;
        this.l = e7cVar.l;
        this.m = e7cVar.m;
        this.n = e7cVar.n;
        this.o = e7cVar.o;
        this.p = e7cVar.p;
        this.q = e7cVar.q;
        this.s = e7cVar.s;
        this.t = e7cVar.t;
        this.r = e7cVar.r;
        this.u = e7cVar.u;
        this.v = e7cVar.v;
        this.w = e7cVar.w;
        this.x = e7cVar.x;
        this.y = e7cVar.y;
        this.A = e7cVar.z;
        this.B = e7cVar.A;
        this.z = e7cVar.B;
        this.C = e7cVar.C;
        this.D = e7cVar.D;
        this.E = e7cVar.E;
        this.F = e7cVar.F;
        this.G = e7cVar.G;
        this.H = tr5.b(e7cVar.H);
        this.I = bs5.q(e7cVar.I);
    }

    public static f7c b(Bundle bundle) {
        boolean z;
        d7c d7cVar;
        ce9 b;
        ?? obj = new Object();
        f7c f7cVar = J;
        obj.a = bundle.getInt(P, f7cVar.a);
        obj.b = bundle.getInt(Q, f7cVar.b);
        obj.c = bundle.getInt(R, f7cVar.c);
        obj.d = bundle.getInt(S, f7cVar.d);
        obj.e = bundle.getInt(T, f7cVar.e);
        obj.f = bundle.getInt(U, f7cVar.f);
        obj.g = bundle.getInt(V, f7cVar.g);
        obj.h = bundle.getInt(W, f7cVar.h);
        obj.i = bundle.getInt(X, f7cVar.i);
        int i = bundle.getInt(Y, f7cVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, f7cVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, f7cVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = pr5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = pr5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = pr5.r(stringArray3);
        obj.p = bundle.getInt(i0, f7cVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = e7c.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = pr5.r(stringArray5);
        obj.s = bundle.getInt(L, f7cVar.s);
        obj.t = bundle.getInt(b0, f7cVar.t);
        obj.u = bundle.getInt(c0, f7cVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = pr5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            i02 i02Var = new i02();
            String str = d7c.e;
            d7c d7cVar2 = d7c.d;
            i02Var.a = bundle2.getInt(str, d7cVar2.a);
            i02Var.b = bundle2.getBoolean(d7c.f, d7cVar2.b);
            i02Var.c = bundle2.getBoolean(d7c.g, d7cVar2.c);
            d7cVar = new d7c(i02Var);
        } else {
            i02 i02Var2 = new i02();
            d7c d7cVar3 = d7c.d;
            i02Var2.a = bundle.getInt(k0, d7cVar3.a);
            i02Var2.b = bundle.getBoolean(l0, d7cVar3.b);
            i02Var2.c = bundle.getBoolean(m0, d7cVar3.c);
            d7cVar = new d7c(i02Var2);
        }
        obj.w = d7cVar;
        obj.x = bundle.getBoolean(s0, f7cVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = e7c.e(stringArray7);
        obj.z = bundle.getInt(N, f7cVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, f7cVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, f7cVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = pr5.r(stringArray8);
        obj.D = bundle.getBoolean(O, f7cVar.D);
        obj.E = bundle.getBoolean(o0, f7cVar.E);
        obj.F = bundle.getBoolean(e0, f7cVar.F);
        obj.G = bundle.getBoolean(f0, f7cVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = ce9.e;
        } else {
            b = q31.b(new b41((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            c7c c7cVar = (c7c) b.get(i2);
            obj.H.put(c7cVar.a, c7cVar);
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
        return new f7c(obj);
    }

    public e7c a() {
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
        ce9 ce9Var = this.m;
        bundle.putStringArray(a0, (String[]) ce9Var.toArray(new String[0]));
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
        d7c d7cVar = this.w;
        bundle.putInt(k0, d7cVar.a);
        boolean z = d7cVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = d7cVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(d7c.e, d7cVar.a);
        bundle2.putBoolean(d7c.f, z);
        bundle2.putBoolean(d7c.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        jr5<c7c> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (c7c c7cVar : values) {
            c7cVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(c7c.c, c7cVar.a.c());
            bundle3.putIntArray(c7c.d, vve.e(c7cVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, vve.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                f7c f7cVar = (f7c) obj;
                if (this.a == f7cVar.a && this.b == f7cVar.b && this.c == f7cVar.c && this.d == f7cVar.d && this.e == f7cVar.e && this.f == f7cVar.f && this.g == f7cVar.g && this.h == f7cVar.h && this.l == f7cVar.l && this.i == f7cVar.i && this.j == f7cVar.j && this.k == f7cVar.k && this.m.equals(f7cVar.m) && this.n.equals(f7cVar.n) && this.o.equals(f7cVar.o) && this.p == f7cVar.p && this.q.equals(f7cVar.q) && this.s == f7cVar.s && this.t == f7cVar.t && this.r.equals(f7cVar.r) && this.u == f7cVar.u && this.v.equals(f7cVar.v) && this.w.equals(f7cVar.w) && this.x == f7cVar.x && this.z.equals(f7cVar.z) && this.y.equals(f7cVar.y) && this.A == f7cVar.A && this.B == f7cVar.B && this.C == f7cVar.C && this.D == f7cVar.D && this.E == f7cVar.E && this.F == f7cVar.F && this.G == f7cVar.G && vye.b(this.H, f7cVar.H) && this.I.equals(f7cVar.I)) {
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
