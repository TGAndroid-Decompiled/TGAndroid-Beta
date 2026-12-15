package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class icc {
    public static final icc J = new icc(new hcc());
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
    public final cv5 H;
    public final kv5 I;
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
    public final ii9 m;
    public final ii9 n;
    public final ii9 o;
    public final int p;
    public final ii9 q;
    public final ii9 r;
    public final int s;
    public final int t;
    public final int u;
    public final ii9 v;
    public final gcc w;
    public final boolean x;
    public final ii9 y;
    public final ii9 z;

    static {
        String str = nmc.a;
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

    public icc(hcc hccVar) {
        this.a = hccVar.a;
        this.b = hccVar.b;
        this.c = hccVar.c;
        this.d = hccVar.d;
        this.e = hccVar.e;
        this.f = hccVar.f;
        this.g = hccVar.g;
        this.h = hccVar.h;
        this.i = hccVar.i;
        this.j = hccVar.j;
        this.k = hccVar.k;
        this.l = hccVar.l;
        this.m = hccVar.m;
        this.n = hccVar.n;
        this.o = hccVar.o;
        this.p = hccVar.p;
        this.q = hccVar.q;
        this.s = hccVar.s;
        this.t = hccVar.t;
        this.r = hccVar.r;
        this.u = hccVar.u;
        this.v = hccVar.v;
        this.w = hccVar.w;
        this.x = hccVar.x;
        this.y = hccVar.y;
        this.A = hccVar.z;
        this.B = hccVar.A;
        this.z = hccVar.B;
        this.C = hccVar.C;
        this.D = hccVar.D;
        this.E = hccVar.E;
        this.F = hccVar.F;
        this.G = hccVar.G;
        this.H = cv5.b(hccVar.H);
        this.I = kv5.q(hccVar.I);
    }

    public static icc b(Bundle bundle) {
        boolean z;
        gcc gccVar;
        ii9 b;
        ?? obj = new Object();
        icc iccVar = J;
        obj.a = bundle.getInt(P, iccVar.a);
        obj.b = bundle.getInt(Q, iccVar.b);
        obj.c = bundle.getInt(R, iccVar.c);
        obj.d = bundle.getInt(S, iccVar.d);
        obj.e = bundle.getInt(T, iccVar.e);
        obj.f = bundle.getInt(U, iccVar.f);
        obj.g = bundle.getInt(V, iccVar.g);
        obj.h = bundle.getInt(W, iccVar.h);
        obj.i = bundle.getInt(X, iccVar.i);
        int i = bundle.getInt(Y, iccVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, iccVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, iccVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = yu5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = yu5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = yu5.r(stringArray3);
        obj.p = bundle.getInt(i0, iccVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = hcc.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = yu5.r(stringArray5);
        obj.s = bundle.getInt(L, iccVar.s);
        obj.t = bundle.getInt(b0, iccVar.t);
        obj.u = bundle.getInt(c0, iccVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = yu5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            b12 b12Var = new b12();
            String str = gcc.e;
            gcc gccVar2 = gcc.d;
            b12Var.a = bundle2.getInt(str, gccVar2.a);
            b12Var.b = bundle2.getBoolean(gcc.f, gccVar2.b);
            b12Var.c = bundle2.getBoolean(gcc.g, gccVar2.c);
            gccVar = new gcc(b12Var);
        } else {
            b12 b12Var2 = new b12();
            gcc gccVar3 = gcc.d;
            b12Var2.a = bundle.getInt(k0, gccVar3.a);
            b12Var2.b = bundle.getBoolean(l0, gccVar3.b);
            b12Var2.c = bundle.getBoolean(m0, gccVar3.c);
            gccVar = new gcc(b12Var2);
        }
        obj.w = gccVar;
        obj.x = bundle.getBoolean(s0, iccVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = hcc.e(stringArray7);
        obj.z = bundle.getInt(N, iccVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, iccVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, iccVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = yu5.r(stringArray8);
        obj.D = bundle.getBoolean(O, iccVar.D);
        obj.E = bundle.getBoolean(o0, iccVar.E);
        obj.F = bundle.getBoolean(e0, iccVar.F);
        obj.G = bundle.getBoolean(f0, iccVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = ii9.e;
        } else {
            b = n41.b(new y41((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            fcc fccVar = (fcc) b.get(i2);
            obj.H.put(fccVar.a, fccVar);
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
        return new icc(obj);
    }

    public hcc a() {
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
        ii9 ii9Var = this.m;
        bundle.putStringArray(a0, (String[]) ii9Var.toArray(new String[0]));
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
        gcc gccVar = this.w;
        bundle.putInt(k0, gccVar.a);
        boolean z = gccVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = gccVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(gcc.e, gccVar.a);
        bundle2.putBoolean(gcc.f, z);
        bundle2.putBoolean(gcc.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        su5<fcc> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (fcc fccVar : values) {
            fccVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(fcc.c, fccVar.a.c());
            bundle3.putIntArray(fcc.d, f1f.e(fccVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, f1f.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                icc iccVar = (icc) obj;
                if (this.a == iccVar.a && this.b == iccVar.b && this.c == iccVar.c && this.d == iccVar.d && this.e == iccVar.e && this.f == iccVar.f && this.g == iccVar.g && this.h == iccVar.h && this.l == iccVar.l && this.i == iccVar.i && this.j == iccVar.j && this.k == iccVar.k && this.m.equals(iccVar.m) && this.n.equals(iccVar.n) && this.o.equals(iccVar.o) && this.p == iccVar.p && this.q.equals(iccVar.q) && this.s == iccVar.s && this.t == iccVar.t && this.r.equals(iccVar.r) && this.u == iccVar.u && this.v.equals(iccVar.v) && this.w.equals(iccVar.w) && this.x == iccVar.x && this.z.equals(iccVar.z) && this.y.equals(iccVar.y) && this.A == iccVar.A && this.B == iccVar.B && this.C == iccVar.C && this.D == iccVar.D && this.E == iccVar.E && this.F == iccVar.F && this.G == iccVar.G && e4f.b(this.H, iccVar.H) && this.I.equals(iccVar.I)) {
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
