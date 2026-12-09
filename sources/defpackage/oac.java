package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class oac {
    public static final oac J = new oac(new nac());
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
    public final gu5 H;
    public final ou5 I;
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
    public final mh9 m;
    public final mh9 n;
    public final mh9 o;
    public final int p;
    public final mh9 q;
    public final mh9 r;
    public final int s;
    public final int t;
    public final int u;
    public final mh9 v;
    public final mac w;
    public final boolean x;
    public final mh9 y;
    public final mh9 z;

    static {
        String str = wkc.a;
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

    public oac(nac nacVar) {
        this.a = nacVar.a;
        this.b = nacVar.b;
        this.c = nacVar.c;
        this.d = nacVar.d;
        this.e = nacVar.e;
        this.f = nacVar.f;
        this.g = nacVar.g;
        this.h = nacVar.h;
        this.i = nacVar.i;
        this.j = nacVar.j;
        this.k = nacVar.k;
        this.l = nacVar.l;
        this.m = nacVar.m;
        this.n = nacVar.n;
        this.o = nacVar.o;
        this.p = nacVar.p;
        this.q = nacVar.q;
        this.s = nacVar.s;
        this.t = nacVar.t;
        this.r = nacVar.r;
        this.u = nacVar.u;
        this.v = nacVar.v;
        this.w = nacVar.w;
        this.x = nacVar.x;
        this.y = nacVar.y;
        this.A = nacVar.z;
        this.B = nacVar.A;
        this.z = nacVar.B;
        this.C = nacVar.C;
        this.D = nacVar.D;
        this.E = nacVar.E;
        this.F = nacVar.F;
        this.G = nacVar.G;
        this.H = gu5.b(nacVar.H);
        this.I = ou5.q(nacVar.I);
    }

    public static oac b(Bundle bundle) {
        boolean z;
        mac macVar;
        mh9 b;
        ?? obj = new Object();
        oac oacVar = J;
        obj.a = bundle.getInt(P, oacVar.a);
        obj.b = bundle.getInt(Q, oacVar.b);
        obj.c = bundle.getInt(R, oacVar.c);
        obj.d = bundle.getInt(S, oacVar.d);
        obj.e = bundle.getInt(T, oacVar.e);
        obj.f = bundle.getInt(U, oacVar.f);
        obj.g = bundle.getInt(V, oacVar.g);
        obj.h = bundle.getInt(W, oacVar.h);
        obj.i = bundle.getInt(X, oacVar.i);
        int i = bundle.getInt(Y, oacVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, oacVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, oacVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = cu5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = cu5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = cu5.r(stringArray3);
        obj.p = bundle.getInt(i0, oacVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = nac.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = cu5.r(stringArray5);
        obj.s = bundle.getInt(L, oacVar.s);
        obj.t = bundle.getInt(b0, oacVar.t);
        obj.u = bundle.getInt(c0, oacVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = cu5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            e12 e12Var = new e12();
            String str = mac.e;
            mac macVar2 = mac.d;
            e12Var.a = bundle2.getInt(str, macVar2.a);
            e12Var.b = bundle2.getBoolean(mac.f, macVar2.b);
            e12Var.c = bundle2.getBoolean(mac.g, macVar2.c);
            macVar = new mac(e12Var);
        } else {
            e12 e12Var2 = new e12();
            mac macVar3 = mac.d;
            e12Var2.a = bundle.getInt(k0, macVar3.a);
            e12Var2.b = bundle.getBoolean(l0, macVar3.b);
            e12Var2.c = bundle.getBoolean(m0, macVar3.c);
            macVar = new mac(e12Var2);
        }
        obj.w = macVar;
        obj.x = bundle.getBoolean(s0, oacVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = nac.e(stringArray7);
        obj.z = bundle.getInt(N, oacVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, oacVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, oacVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = cu5.r(stringArray8);
        obj.D = bundle.getBoolean(O, oacVar.D);
        obj.E = bundle.getBoolean(o0, oacVar.E);
        obj.F = bundle.getBoolean(e0, oacVar.F);
        obj.G = bundle.getBoolean(f0, oacVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = mh9.e;
        } else {
            b = n41.b(new y41((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            lac lacVar = (lac) b.get(i2);
            obj.H.put(lacVar.a, lacVar);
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
        return new oac(obj);
    }

    public nac a() {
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
        mh9 mh9Var = this.m;
        bundle.putStringArray(a0, (String[]) mh9Var.toArray(new String[0]));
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
        mac macVar = this.w;
        bundle.putInt(k0, macVar.a);
        boolean z = macVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = macVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(mac.e, macVar.a);
        bundle2.putBoolean(mac.f, z);
        bundle2.putBoolean(mac.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        wt5<lac> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (lac lacVar : values) {
            lacVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(lac.c, lacVar.a.c());
            bundle3.putIntArray(lac.d, jze.e(lacVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, jze.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                oac oacVar = (oac) obj;
                if (this.a == oacVar.a && this.b == oacVar.b && this.c == oacVar.c && this.d == oacVar.d && this.e == oacVar.e && this.f == oacVar.f && this.g == oacVar.g && this.h == oacVar.h && this.l == oacVar.l && this.i == oacVar.i && this.j == oacVar.j && this.k == oacVar.k && this.m.equals(oacVar.m) && this.n.equals(oacVar.n) && this.o.equals(oacVar.o) && this.p == oacVar.p && this.q.equals(oacVar.q) && this.s == oacVar.s && this.t == oacVar.t && this.r.equals(oacVar.r) && this.u == oacVar.u && this.v.equals(oacVar.v) && this.w.equals(oacVar.w) && this.x == oacVar.x && this.z.equals(oacVar.z) && this.y.equals(oacVar.y) && this.A == oacVar.A && this.B == oacVar.B && this.C == oacVar.C && this.D == oacVar.D && this.E == oacVar.E && this.F == oacVar.F && this.G == oacVar.G && j2f.b(this.H, oacVar.H) && this.I.equals(oacVar.I)) {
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
