package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class a8c {
    public static final a8c J = new a8c(new z7c());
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
    public final os5 H;
    public final ws5 I;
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
    public final te9 m;
    public final te9 n;
    public final te9 o;
    public final int p;
    public final te9 q;
    public final te9 r;
    public final int s;
    public final int t;
    public final int u;
    public final te9 v;
    public final y7c w;
    public final boolean x;
    public final te9 y;
    public final te9 z;

    static {
        String str = hic.a;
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

    public a8c(z7c z7cVar) {
        this.a = z7cVar.a;
        this.b = z7cVar.b;
        this.c = z7cVar.c;
        this.d = z7cVar.d;
        this.e = z7cVar.e;
        this.f = z7cVar.f;
        this.g = z7cVar.g;
        this.h = z7cVar.h;
        this.i = z7cVar.i;
        this.j = z7cVar.j;
        this.k = z7cVar.k;
        this.l = z7cVar.l;
        this.m = z7cVar.m;
        this.n = z7cVar.n;
        this.o = z7cVar.o;
        this.p = z7cVar.p;
        this.q = z7cVar.q;
        this.s = z7cVar.s;
        this.t = z7cVar.t;
        this.r = z7cVar.r;
        this.u = z7cVar.u;
        this.v = z7cVar.v;
        this.w = z7cVar.w;
        this.x = z7cVar.x;
        this.y = z7cVar.y;
        this.A = z7cVar.z;
        this.B = z7cVar.A;
        this.z = z7cVar.B;
        this.C = z7cVar.C;
        this.D = z7cVar.D;
        this.E = z7cVar.E;
        this.F = z7cVar.F;
        this.G = z7cVar.G;
        this.H = os5.b(z7cVar.H);
        this.I = ws5.q(z7cVar.I);
    }

    public static a8c b(Bundle bundle) {
        boolean z;
        y7c y7cVar;
        te9 b;
        ?? obj = new Object();
        a8c a8cVar = J;
        obj.a = bundle.getInt(P, a8cVar.a);
        obj.b = bundle.getInt(Q, a8cVar.b);
        obj.c = bundle.getInt(R, a8cVar.c);
        obj.d = bundle.getInt(S, a8cVar.d);
        obj.e = bundle.getInt(T, a8cVar.e);
        obj.f = bundle.getInt(U, a8cVar.f);
        obj.g = bundle.getInt(V, a8cVar.g);
        obj.h = bundle.getInt(W, a8cVar.h);
        obj.i = bundle.getInt(X, a8cVar.i);
        int i = bundle.getInt(Y, a8cVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, a8cVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, a8cVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = ks5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = ks5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = ks5.r(stringArray3);
        obj.p = bundle.getInt(i0, a8cVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = z7c.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = ks5.r(stringArray5);
        obj.s = bundle.getInt(L, a8cVar.s);
        obj.t = bundle.getInt(b0, a8cVar.t);
        obj.u = bundle.getInt(c0, a8cVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = ks5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            w02 w02Var = new w02();
            String str = y7c.e;
            y7c y7cVar2 = y7c.d;
            w02Var.a = bundle2.getInt(str, y7cVar2.a);
            w02Var.b = bundle2.getBoolean(y7c.f, y7cVar2.b);
            w02Var.c = bundle2.getBoolean(y7c.g, y7cVar2.c);
            y7cVar = new y7c(w02Var);
        } else {
            w02 w02Var2 = new w02();
            y7c y7cVar3 = y7c.d;
            w02Var2.a = bundle.getInt(k0, y7cVar3.a);
            w02Var2.b = bundle.getBoolean(l0, y7cVar3.b);
            w02Var2.c = bundle.getBoolean(m0, y7cVar3.c);
            y7cVar = new y7c(w02Var2);
        }
        obj.w = y7cVar;
        obj.x = bundle.getBoolean(s0, a8cVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = z7c.e(stringArray7);
        obj.z = bundle.getInt(N, a8cVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, a8cVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, a8cVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = ks5.r(stringArray8);
        obj.D = bundle.getBoolean(O, a8cVar.D);
        obj.E = bundle.getBoolean(o0, a8cVar.E);
        obj.F = bundle.getBoolean(e0, a8cVar.F);
        obj.G = bundle.getBoolean(f0, a8cVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = te9.e;
        } else {
            b = d41.b(new o41((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            x7c x7cVar = (x7c) b.get(i2);
            obj.H.put(x7cVar.a, x7cVar);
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
        return new a8c(obj);
    }

    public z7c a() {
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
        te9 te9Var = this.m;
        bundle.putStringArray(a0, (String[]) te9Var.toArray(new String[0]));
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
        y7c y7cVar = this.w;
        bundle.putInt(k0, y7cVar.a);
        boolean z = y7cVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = y7cVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(y7c.e, y7cVar.a);
        bundle2.putBoolean(y7c.f, z);
        bundle2.putBoolean(y7c.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        es5<x7c> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (x7c x7cVar : values) {
            x7cVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(x7c.c, x7cVar.a.c());
            bundle3.putIntArray(x7c.d, twe.e(x7cVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, twe.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                a8c a8cVar = (a8c) obj;
                if (this.a == a8cVar.a && this.b == a8cVar.b && this.c == a8cVar.c && this.d == a8cVar.d && this.e == a8cVar.e && this.f == a8cVar.f && this.g == a8cVar.g && this.h == a8cVar.h && this.l == a8cVar.l && this.i == a8cVar.i && this.j == a8cVar.j && this.k == a8cVar.k && this.m.equals(a8cVar.m) && this.n.equals(a8cVar.n) && this.o.equals(a8cVar.o) && this.p == a8cVar.p && this.q.equals(a8cVar.q) && this.s == a8cVar.s && this.t == a8cVar.t && this.r.equals(a8cVar.r) && this.u == a8cVar.u && this.v.equals(a8cVar.v) && this.w.equals(a8cVar.w) && this.x == a8cVar.x && this.z.equals(a8cVar.z) && this.y.equals(a8cVar.y) && this.A == a8cVar.A && this.B == a8cVar.B && this.C == a8cVar.C && this.D == a8cVar.D && this.E == a8cVar.E && this.F == a8cVar.F && this.G == a8cVar.G && tze.b(this.H, a8cVar.H) && this.I.equals(a8cVar.I)) {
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
