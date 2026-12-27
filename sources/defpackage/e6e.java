package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class e6e {
    public static final e6e J = new e6e(new d6e());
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
    public final x06 H;
    public final f16 I;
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
    public final tq9 m;
    public final tq9 n;
    public final tq9 o;
    public final int p;
    public final tq9 q;
    public final tq9 r;
    public final int s;
    public final int t;
    public final int u;
    public final tq9 v;
    public final c6e w;
    public final boolean x;
    public final tq9 y;
    public final tq9 z;

    static {
        String str = ghe.a;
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

    public e6e(d6e d6eVar) {
        this.a = d6eVar.a;
        this.b = d6eVar.b;
        this.c = d6eVar.c;
        this.d = d6eVar.d;
        this.e = d6eVar.e;
        this.f = d6eVar.f;
        this.g = d6eVar.g;
        this.h = d6eVar.h;
        this.i = d6eVar.i;
        this.j = d6eVar.j;
        this.k = d6eVar.k;
        this.l = d6eVar.l;
        this.m = d6eVar.m;
        this.n = d6eVar.n;
        this.o = d6eVar.o;
        this.p = d6eVar.p;
        this.q = d6eVar.q;
        this.s = d6eVar.s;
        this.t = d6eVar.t;
        this.r = d6eVar.r;
        this.u = d6eVar.u;
        this.v = d6eVar.v;
        this.w = d6eVar.w;
        this.x = d6eVar.x;
        this.y = d6eVar.y;
        this.A = d6eVar.z;
        this.B = d6eVar.A;
        this.z = d6eVar.B;
        this.C = d6eVar.C;
        this.D = d6eVar.D;
        this.E = d6eVar.E;
        this.F = d6eVar.F;
        this.G = d6eVar.G;
        this.H = x06.b(d6eVar.H);
        this.I = f16.q(d6eVar.I);
    }

    public static e6e b(Bundle bundle) {
        boolean z;
        c6e c6eVar;
        tq9 b;
        ?? obj = new Object();
        e6e e6eVar = J;
        obj.a = bundle.getInt(P, e6eVar.a);
        obj.b = bundle.getInt(Q, e6eVar.b);
        obj.c = bundle.getInt(R, e6eVar.c);
        obj.d = bundle.getInt(S, e6eVar.d);
        obj.e = bundle.getInt(T, e6eVar.e);
        obj.f = bundle.getInt(U, e6eVar.f);
        obj.g = bundle.getInt(V, e6eVar.g);
        obj.h = bundle.getInt(W, e6eVar.h);
        obj.i = bundle.getInt(X, e6eVar.i);
        int i = bundle.getInt(Y, e6eVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, e6eVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, e6eVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = t06.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = t06.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = t06.r(stringArray3);
        obj.p = bundle.getInt(i0, e6eVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = d6e.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = t06.r(stringArray5);
        obj.s = bundle.getInt(L, e6eVar.s);
        obj.t = bundle.getInt(b0, e6eVar.t);
        obj.u = bundle.getInt(c0, e6eVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = t06.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            t22 t22Var = new t22();
            String str = c6e.e;
            c6e c6eVar2 = c6e.d;
            t22Var.a = bundle2.getInt(str, c6eVar2.a);
            t22Var.b = bundle2.getBoolean(c6e.f, c6eVar2.b);
            t22Var.c = bundle2.getBoolean(c6e.g, c6eVar2.c);
            c6eVar = new c6e(t22Var);
        } else {
            t22 t22Var2 = new t22();
            c6e c6eVar3 = c6e.d;
            t22Var2.a = bundle.getInt(k0, c6eVar3.a);
            t22Var2.b = bundle.getBoolean(l0, c6eVar3.b);
            t22Var2.c = bundle.getBoolean(m0, c6eVar3.c);
            c6eVar = new c6e(t22Var2);
        }
        obj.w = c6eVar;
        obj.x = bundle.getBoolean(s0, e6eVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = d6e.e(stringArray7);
        obj.z = bundle.getInt(N, e6eVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, e6eVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, e6eVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = t06.r(stringArray8);
        obj.D = bundle.getBoolean(O, e6eVar.D);
        obj.E = bundle.getBoolean(o0, e6eVar.E);
        obj.F = bundle.getBoolean(e0, e6eVar.F);
        obj.G = bundle.getBoolean(f0, e6eVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = tq9.e;
        } else {
            b = y51.b(new j61((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            b6e b6eVar = (b6e) b.get(i2);
            obj.H.put(b6eVar.a, b6eVar);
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
        return new e6e(obj);
    }

    public d6e a() {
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
        tq9 tq9Var = this.m;
        bundle.putStringArray(a0, (String[]) tq9Var.toArray(new String[0]));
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
        c6e c6eVar = this.w;
        bundle.putInt(k0, c6eVar.a);
        boolean z = c6eVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = c6eVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(c6e.e, c6eVar.a);
        bundle2.putBoolean(c6e.f, z);
        bundle2.putBoolean(c6e.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        o06<b6e> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (b6e b6eVar : values) {
            b6eVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(b6e.c, b6eVar.a.c());
            bundle3.putIntArray(b6e.d, wxg.f(b6eVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, wxg.f(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                e6e e6eVar = (e6e) obj;
                if (this.a == e6eVar.a && this.b == e6eVar.b && this.c == e6eVar.c && this.d == e6eVar.d && this.e == e6eVar.e && this.f == e6eVar.f && this.g == e6eVar.g && this.h == e6eVar.h && this.l == e6eVar.l && this.i == e6eVar.i && this.j == e6eVar.j && this.k == e6eVar.k && this.m.equals(e6eVar.m) && this.n.equals(e6eVar.n) && this.o.equals(e6eVar.o) && this.p == e6eVar.p && this.q.equals(e6eVar.q) && this.s == e6eVar.s && this.t == e6eVar.t && this.r.equals(e6eVar.r) && this.u == e6eVar.u && this.v.equals(e6eVar.v) && this.w.equals(e6eVar.w) && this.x == e6eVar.x && this.z.equals(e6eVar.z) && this.y.equals(e6eVar.y) && this.A == e6eVar.A && this.B == e6eVar.B && this.C == e6eVar.C && this.D == e6eVar.D && this.E == e6eVar.E && this.F == e6eVar.F && this.G == e6eVar.G && r0h.b(this.H, e6eVar.H) && this.I.equals(e6eVar.I)) {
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
