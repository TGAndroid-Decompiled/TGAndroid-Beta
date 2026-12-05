package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class o9c {
    public static final o9c J = new o9c(new n9c());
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
    public final vs5 H;
    public final dt5 I;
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
    public final yf9 m;
    public final yf9 n;
    public final yf9 o;
    public final int p;
    public final yf9 q;
    public final yf9 r;
    public final int s;
    public final int t;
    public final int u;
    public final yf9 v;
    public final m9c w;
    public final boolean x;
    public final yf9 y;
    public final yf9 z;

    static {
        String str = wjc.a;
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

    public o9c(n9c n9cVar) {
        this.a = n9cVar.a;
        this.b = n9cVar.b;
        this.c = n9cVar.c;
        this.d = n9cVar.d;
        this.e = n9cVar.e;
        this.f = n9cVar.f;
        this.g = n9cVar.g;
        this.h = n9cVar.h;
        this.i = n9cVar.i;
        this.j = n9cVar.j;
        this.k = n9cVar.k;
        this.l = n9cVar.l;
        this.m = n9cVar.m;
        this.n = n9cVar.n;
        this.o = n9cVar.o;
        this.p = n9cVar.p;
        this.q = n9cVar.q;
        this.s = n9cVar.s;
        this.t = n9cVar.t;
        this.r = n9cVar.r;
        this.u = n9cVar.u;
        this.v = n9cVar.v;
        this.w = n9cVar.w;
        this.x = n9cVar.x;
        this.y = n9cVar.y;
        this.A = n9cVar.z;
        this.B = n9cVar.A;
        this.z = n9cVar.B;
        this.C = n9cVar.C;
        this.D = n9cVar.D;
        this.E = n9cVar.E;
        this.F = n9cVar.F;
        this.G = n9cVar.G;
        this.H = vs5.b(n9cVar.H);
        this.I = dt5.q(n9cVar.I);
    }

    public static o9c b(Bundle bundle) {
        boolean z;
        m9c m9cVar;
        yf9 b;
        ?? obj = new Object();
        o9c o9cVar = J;
        obj.a = bundle.getInt(P, o9cVar.a);
        obj.b = bundle.getInt(Q, o9cVar.b);
        obj.c = bundle.getInt(R, o9cVar.c);
        obj.d = bundle.getInt(S, o9cVar.d);
        obj.e = bundle.getInt(T, o9cVar.e);
        obj.f = bundle.getInt(U, o9cVar.f);
        obj.g = bundle.getInt(V, o9cVar.g);
        obj.h = bundle.getInt(W, o9cVar.h);
        obj.i = bundle.getInt(X, o9cVar.i);
        int i = bundle.getInt(Y, o9cVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, o9cVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, o9cVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = rs5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = rs5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = rs5.r(stringArray3);
        obj.p = bundle.getInt(i0, o9cVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = n9c.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = rs5.r(stringArray5);
        obj.s = bundle.getInt(L, o9cVar.s);
        obj.t = bundle.getInt(b0, o9cVar.t);
        obj.u = bundle.getInt(c0, o9cVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = rs5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            v02 v02Var = new v02();
            String str = m9c.e;
            m9c m9cVar2 = m9c.d;
            v02Var.a = bundle2.getInt(str, m9cVar2.a);
            v02Var.b = bundle2.getBoolean(m9c.f, m9cVar2.b);
            v02Var.c = bundle2.getBoolean(m9c.g, m9cVar2.c);
            m9cVar = new m9c(v02Var);
        } else {
            v02 v02Var2 = new v02();
            m9c m9cVar3 = m9c.d;
            v02Var2.a = bundle.getInt(k0, m9cVar3.a);
            v02Var2.b = bundle.getBoolean(l0, m9cVar3.b);
            v02Var2.c = bundle.getBoolean(m0, m9cVar3.c);
            m9cVar = new m9c(v02Var2);
        }
        obj.w = m9cVar;
        obj.x = bundle.getBoolean(s0, o9cVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = n9c.e(stringArray7);
        obj.z = bundle.getInt(N, o9cVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, o9cVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, o9cVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = rs5.r(stringArray8);
        obj.D = bundle.getBoolean(O, o9cVar.D);
        obj.E = bundle.getBoolean(o0, o9cVar.E);
        obj.F = bundle.getBoolean(e0, o9cVar.F);
        obj.G = bundle.getBoolean(f0, o9cVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = yf9.e;
        } else {
            b = d41.b(new o41((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            l9c l9cVar = (l9c) b.get(i2);
            obj.H.put(l9cVar.a, l9cVar);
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
        return new o9c(obj);
    }

    public n9c a() {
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
        yf9 yf9Var = this.m;
        bundle.putStringArray(a0, (String[]) yf9Var.toArray(new String[0]));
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
        m9c m9cVar = this.w;
        bundle.putInt(k0, m9cVar.a);
        boolean z = m9cVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = m9cVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(m9c.e, m9cVar.a);
        bundle2.putBoolean(m9c.f, z);
        bundle2.putBoolean(m9c.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        ls5<l9c> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (l9c l9cVar : values) {
            l9cVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(l9c.c, l9cVar.a.c());
            bundle3.putIntArray(l9c.d, kye.e(l9cVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, kye.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                o9c o9cVar = (o9c) obj;
                if (this.a == o9cVar.a && this.b == o9cVar.b && this.c == o9cVar.c && this.d == o9cVar.d && this.e == o9cVar.e && this.f == o9cVar.f && this.g == o9cVar.g && this.h == o9cVar.h && this.l == o9cVar.l && this.i == o9cVar.i && this.j == o9cVar.j && this.k == o9cVar.k && this.m.equals(o9cVar.m) && this.n.equals(o9cVar.n) && this.o.equals(o9cVar.o) && this.p == o9cVar.p && this.q.equals(o9cVar.q) && this.s == o9cVar.s && this.t == o9cVar.t && this.r.equals(o9cVar.r) && this.u == o9cVar.u && this.v.equals(o9cVar.v) && this.w.equals(o9cVar.w) && this.x == o9cVar.x && this.z.equals(o9cVar.z) && this.y.equals(o9cVar.y) && this.A == o9cVar.A && this.B == o9cVar.B && this.C == o9cVar.C && this.D == o9cVar.D && this.E == o9cVar.E && this.F == o9cVar.F && this.G == o9cVar.G && k1f.b(this.H, o9cVar.H) && this.I.equals(o9cVar.I)) {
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
