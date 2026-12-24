package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class bfc {
    public static final bfc J = new bfc(new afc());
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
    public final pv5 H;
    public final xv5 I;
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
    public final gk9 m;
    public final gk9 n;
    public final gk9 o;
    public final int p;
    public final gk9 q;
    public final gk9 r;
    public final int s;
    public final int t;
    public final int u;
    public final gk9 v;
    public final zec w;
    public final boolean x;
    public final gk9 y;
    public final gk9 z;

    static {
        String str = spc.a;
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

    public bfc(afc afcVar) {
        this.a = afcVar.a;
        this.b = afcVar.b;
        this.c = afcVar.c;
        this.d = afcVar.d;
        this.e = afcVar.e;
        this.f = afcVar.f;
        this.g = afcVar.g;
        this.h = afcVar.h;
        this.i = afcVar.i;
        this.j = afcVar.j;
        this.k = afcVar.k;
        this.l = afcVar.l;
        this.m = afcVar.m;
        this.n = afcVar.n;
        this.o = afcVar.o;
        this.p = afcVar.p;
        this.q = afcVar.q;
        this.s = afcVar.s;
        this.t = afcVar.t;
        this.r = afcVar.r;
        this.u = afcVar.u;
        this.v = afcVar.v;
        this.w = afcVar.w;
        this.x = afcVar.x;
        this.y = afcVar.y;
        this.A = afcVar.z;
        this.B = afcVar.A;
        this.z = afcVar.B;
        this.C = afcVar.C;
        this.D = afcVar.D;
        this.E = afcVar.E;
        this.F = afcVar.F;
        this.G = afcVar.G;
        this.H = pv5.b(afcVar.H);
        this.I = xv5.q(afcVar.I);
    }

    public static bfc b(Bundle bundle) {
        boolean z;
        zec zecVar;
        gk9 b;
        ?? obj = new Object();
        bfc bfcVar = J;
        obj.a = bundle.getInt(P, bfcVar.a);
        obj.b = bundle.getInt(Q, bfcVar.b);
        obj.c = bundle.getInt(R, bfcVar.c);
        obj.d = bundle.getInt(S, bfcVar.d);
        obj.e = bundle.getInt(T, bfcVar.e);
        obj.f = bundle.getInt(U, bfcVar.f);
        obj.g = bundle.getInt(V, bfcVar.g);
        obj.h = bundle.getInt(W, bfcVar.h);
        obj.i = bundle.getInt(X, bfcVar.i);
        int i = bundle.getInt(Y, bfcVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, bfcVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, bfcVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = lv5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = lv5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = lv5.r(stringArray3);
        obj.p = bundle.getInt(i0, bfcVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = afc.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = lv5.r(stringArray5);
        obj.s = bundle.getInt(L, bfcVar.s);
        obj.t = bundle.getInt(b0, bfcVar.t);
        obj.u = bundle.getInt(c0, bfcVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = lv5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            u02 u02Var = new u02();
            String str = zec.e;
            zec zecVar2 = zec.d;
            u02Var.a = bundle2.getInt(str, zecVar2.a);
            u02Var.b = bundle2.getBoolean(zec.f, zecVar2.b);
            u02Var.c = bundle2.getBoolean(zec.g, zecVar2.c);
            zecVar = new zec(u02Var);
        } else {
            u02 u02Var2 = new u02();
            zec zecVar3 = zec.d;
            u02Var2.a = bundle.getInt(k0, zecVar3.a);
            u02Var2.b = bundle.getBoolean(l0, zecVar3.b);
            u02Var2.c = bundle.getBoolean(m0, zecVar3.c);
            zecVar = new zec(u02Var2);
        }
        obj.w = zecVar;
        obj.x = bundle.getBoolean(s0, bfcVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = afc.e(stringArray7);
        obj.z = bundle.getInt(N, bfcVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, bfcVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, bfcVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = lv5.r(stringArray8);
        obj.D = bundle.getBoolean(O, bfcVar.D);
        obj.E = bundle.getBoolean(o0, bfcVar.E);
        obj.F = bundle.getBoolean(e0, bfcVar.F);
        obj.G = bundle.getBoolean(f0, bfcVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = gk9.e;
        } else {
            b = k41.b(new v41((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            yec yecVar = (yec) b.get(i2);
            obj.H.put(yecVar.a, yecVar);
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
        return new bfc(obj);
    }

    public afc a() {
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
        gk9 gk9Var = this.m;
        bundle.putStringArray(a0, (String[]) gk9Var.toArray(new String[0]));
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
        zec zecVar = this.w;
        bundle.putInt(k0, zecVar.a);
        boolean z = zecVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = zecVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(zec.e, zecVar.a);
        bundle2.putBoolean(zec.f, z);
        bundle2.putBoolean(zec.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        fv5<yec> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (yec yecVar : values) {
            yecVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(yec.c, yecVar.a.c());
            bundle3.putIntArray(yec.d, o4f.e(yecVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, o4f.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                bfc bfcVar = (bfc) obj;
                if (this.a == bfcVar.a && this.b == bfcVar.b && this.c == bfcVar.c && this.d == bfcVar.d && this.e == bfcVar.e && this.f == bfcVar.f && this.g == bfcVar.g && this.h == bfcVar.h && this.l == bfcVar.l && this.i == bfcVar.i && this.j == bfcVar.j && this.k == bfcVar.k && this.m.equals(bfcVar.m) && this.n.equals(bfcVar.n) && this.o.equals(bfcVar.o) && this.p == bfcVar.p && this.q.equals(bfcVar.q) && this.s == bfcVar.s && this.t == bfcVar.t && this.r.equals(bfcVar.r) && this.u == bfcVar.u && this.v.equals(bfcVar.v) && this.w.equals(bfcVar.w) && this.x == bfcVar.x && this.z.equals(bfcVar.z) && this.y.equals(bfcVar.y) && this.A == bfcVar.A && this.B == bfcVar.B && this.C == bfcVar.C && this.D == bfcVar.D && this.E == bfcVar.E && this.F == bfcVar.F && this.G == bfcVar.G && o7f.b(this.H, bfcVar.H) && this.I.equals(bfcVar.I)) {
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
