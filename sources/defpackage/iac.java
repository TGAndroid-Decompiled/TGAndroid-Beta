package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class iac {
    public static final iac J = new iac(new hac());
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
    public final fu5 H;
    public final nu5 I;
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
    public final dh9 m;
    public final dh9 n;
    public final dh9 o;
    public final int p;
    public final dh9 q;
    public final dh9 r;
    public final int s;
    public final int t;
    public final int u;
    public final dh9 v;
    public final gac w;
    public final boolean x;
    public final dh9 y;
    public final dh9 z;

    static {
        String str = nkc.a;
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

    public iac(hac hacVar) {
        this.a = hacVar.a;
        this.b = hacVar.b;
        this.c = hacVar.c;
        this.d = hacVar.d;
        this.e = hacVar.e;
        this.f = hacVar.f;
        this.g = hacVar.g;
        this.h = hacVar.h;
        this.i = hacVar.i;
        this.j = hacVar.j;
        this.k = hacVar.k;
        this.l = hacVar.l;
        this.m = hacVar.m;
        this.n = hacVar.n;
        this.o = hacVar.o;
        this.p = hacVar.p;
        this.q = hacVar.q;
        this.s = hacVar.s;
        this.t = hacVar.t;
        this.r = hacVar.r;
        this.u = hacVar.u;
        this.v = hacVar.v;
        this.w = hacVar.w;
        this.x = hacVar.x;
        this.y = hacVar.y;
        this.A = hacVar.z;
        this.B = hacVar.A;
        this.z = hacVar.B;
        this.C = hacVar.C;
        this.D = hacVar.D;
        this.E = hacVar.E;
        this.F = hacVar.F;
        this.G = hacVar.G;
        this.H = fu5.b(hacVar.H);
        this.I = nu5.q(hacVar.I);
    }

    public static iac b(Bundle bundle) {
        boolean z;
        gac gacVar;
        dh9 b;
        ?? obj = new Object();
        iac iacVar = J;
        obj.a = bundle.getInt(P, iacVar.a);
        obj.b = bundle.getInt(Q, iacVar.b);
        obj.c = bundle.getInt(R, iacVar.c);
        obj.d = bundle.getInt(S, iacVar.d);
        obj.e = bundle.getInt(T, iacVar.e);
        obj.f = bundle.getInt(U, iacVar.f);
        obj.g = bundle.getInt(V, iacVar.g);
        obj.h = bundle.getInt(W, iacVar.h);
        obj.i = bundle.getInt(X, iacVar.i);
        int i = bundle.getInt(Y, iacVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, iacVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, iacVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = bu5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = bu5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = bu5.r(stringArray3);
        obj.p = bundle.getInt(i0, iacVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = hac.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = bu5.r(stringArray5);
        obj.s = bundle.getInt(L, iacVar.s);
        obj.t = bundle.getInt(b0, iacVar.t);
        obj.u = bundle.getInt(c0, iacVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = bu5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            b12 b12Var = new b12();
            String str = gac.e;
            gac gacVar2 = gac.d;
            b12Var.a = bundle2.getInt(str, gacVar2.a);
            b12Var.b = bundle2.getBoolean(gac.f, gacVar2.b);
            b12Var.c = bundle2.getBoolean(gac.g, gacVar2.c);
            gacVar = new gac(b12Var);
        } else {
            b12 b12Var2 = new b12();
            gac gacVar3 = gac.d;
            b12Var2.a = bundle.getInt(k0, gacVar3.a);
            b12Var2.b = bundle.getBoolean(l0, gacVar3.b);
            b12Var2.c = bundle.getBoolean(m0, gacVar3.c);
            gacVar = new gac(b12Var2);
        }
        obj.w = gacVar;
        obj.x = bundle.getBoolean(s0, iacVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = hac.e(stringArray7);
        obj.z = bundle.getInt(N, iacVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, iacVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, iacVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = bu5.r(stringArray8);
        obj.D = bundle.getBoolean(O, iacVar.D);
        obj.E = bundle.getBoolean(o0, iacVar.E);
        obj.F = bundle.getBoolean(e0, iacVar.F);
        obj.G = bundle.getBoolean(f0, iacVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = dh9.e;
        } else {
            b = n41.b(new y41((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            fac facVar = (fac) b.get(i2);
            obj.H.put(facVar.a, facVar);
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
        return new iac(obj);
    }

    public hac a() {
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
        dh9 dh9Var = this.m;
        bundle.putStringArray(a0, (String[]) dh9Var.toArray(new String[0]));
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
        gac gacVar = this.w;
        bundle.putInt(k0, gacVar.a);
        boolean z = gacVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = gacVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(gac.e, gacVar.a);
        bundle2.putBoolean(gac.f, z);
        bundle2.putBoolean(gac.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        vt5<fac> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (fac facVar : values) {
            facVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(fac.c, facVar.a.c());
            bundle3.putIntArray(fac.d, aze.e(facVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, aze.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                iac iacVar = (iac) obj;
                if (this.a == iacVar.a && this.b == iacVar.b && this.c == iacVar.c && this.d == iacVar.d && this.e == iacVar.e && this.f == iacVar.f && this.g == iacVar.g && this.h == iacVar.h && this.l == iacVar.l && this.i == iacVar.i && this.j == iacVar.j && this.k == iacVar.k && this.m.equals(iacVar.m) && this.n.equals(iacVar.n) && this.o.equals(iacVar.o) && this.p == iacVar.p && this.q.equals(iacVar.q) && this.s == iacVar.s && this.t == iacVar.t && this.r.equals(iacVar.r) && this.u == iacVar.u && this.v.equals(iacVar.v) && this.w.equals(iacVar.w) && this.x == iacVar.x && this.z.equals(iacVar.z) && this.y.equals(iacVar.y) && this.A == iacVar.A && this.B == iacVar.B && this.C == iacVar.C && this.D == iacVar.D && this.E == iacVar.E && this.F == iacVar.F && this.G == iacVar.G && a2f.b(this.H, iacVar.H) && this.I.equals(iacVar.I)) {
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
