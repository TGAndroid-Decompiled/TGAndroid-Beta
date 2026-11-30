package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class a6c {
    public static final a6c J = new a6c(new z5c());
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
    public final wq5 H;
    public final er5 I;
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
    public final yc9 m;
    public final yc9 n;
    public final yc9 o;
    public final int p;
    public final yc9 q;
    public final yc9 r;
    public final int s;
    public final int t;
    public final int u;
    public final yc9 v;
    public final y5c w;
    public final boolean x;
    public final yc9 y;
    public final yc9 z;

    static {
        String str = egc.a;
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

    public a6c(z5c z5cVar) {
        this.a = z5cVar.a;
        this.b = z5cVar.b;
        this.c = z5cVar.c;
        this.d = z5cVar.d;
        this.e = z5cVar.e;
        this.f = z5cVar.f;
        this.g = z5cVar.g;
        this.h = z5cVar.h;
        this.i = z5cVar.i;
        this.j = z5cVar.j;
        this.k = z5cVar.k;
        this.l = z5cVar.l;
        this.m = z5cVar.m;
        this.n = z5cVar.n;
        this.o = z5cVar.o;
        this.p = z5cVar.p;
        this.q = z5cVar.q;
        this.s = z5cVar.s;
        this.t = z5cVar.t;
        this.r = z5cVar.r;
        this.u = z5cVar.u;
        this.v = z5cVar.v;
        this.w = z5cVar.w;
        this.x = z5cVar.x;
        this.y = z5cVar.y;
        this.A = z5cVar.z;
        this.B = z5cVar.A;
        this.z = z5cVar.B;
        this.C = z5cVar.C;
        this.D = z5cVar.D;
        this.E = z5cVar.E;
        this.F = z5cVar.F;
        this.G = z5cVar.G;
        this.H = wq5.b(z5cVar.H);
        this.I = er5.q(z5cVar.I);
    }

    public static a6c b(Bundle bundle) {
        boolean z;
        y5c y5cVar;
        yc9 b;
        ?? obj = new Object();
        a6c a6cVar = J;
        obj.a = bundle.getInt(P, a6cVar.a);
        obj.b = bundle.getInt(Q, a6cVar.b);
        obj.c = bundle.getInt(R, a6cVar.c);
        obj.d = bundle.getInt(S, a6cVar.d);
        obj.e = bundle.getInt(T, a6cVar.e);
        obj.f = bundle.getInt(U, a6cVar.f);
        obj.g = bundle.getInt(V, a6cVar.g);
        obj.h = bundle.getInt(W, a6cVar.h);
        obj.i = bundle.getInt(X, a6cVar.i);
        int i = bundle.getInt(Y, a6cVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, a6cVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, a6cVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = sq5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = sq5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = sq5.r(stringArray3);
        obj.p = bundle.getInt(i0, a6cVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = z5c.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = sq5.r(stringArray5);
        obj.s = bundle.getInt(L, a6cVar.s);
        obj.t = bundle.getInt(b0, a6cVar.t);
        obj.u = bundle.getInt(c0, a6cVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = sq5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            xz1 xz1Var = new xz1();
            String str = y5c.e;
            y5c y5cVar2 = y5c.d;
            xz1Var.a = bundle2.getInt(str, y5cVar2.a);
            xz1Var.b = bundle2.getBoolean(y5c.f, y5cVar2.b);
            xz1Var.c = bundle2.getBoolean(y5c.g, y5cVar2.c);
            y5cVar = new y5c(xz1Var);
        } else {
            xz1 xz1Var2 = new xz1();
            y5c y5cVar3 = y5c.d;
            xz1Var2.a = bundle.getInt(k0, y5cVar3.a);
            xz1Var2.b = bundle.getBoolean(l0, y5cVar3.b);
            xz1Var2.c = bundle.getBoolean(m0, y5cVar3.c);
            y5cVar = new y5c(xz1Var2);
        }
        obj.w = y5cVar;
        obj.x = bundle.getBoolean(s0, a6cVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = z5c.e(stringArray7);
        obj.z = bundle.getInt(N, a6cVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, a6cVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, a6cVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = sq5.r(stringArray8);
        obj.D = bundle.getBoolean(O, a6cVar.D);
        obj.E = bundle.getBoolean(o0, a6cVar.E);
        obj.F = bundle.getBoolean(e0, a6cVar.F);
        obj.G = bundle.getBoolean(f0, a6cVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = yc9.e;
        } else {
            b = f31.b(new q31((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            x5c x5cVar = (x5c) b.get(i2);
            obj.H.put(x5cVar.a, x5cVar);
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
        return new a6c(obj);
    }

    public z5c a() {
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
        yc9 yc9Var = this.m;
        bundle.putStringArray(a0, (String[]) yc9Var.toArray(new String[0]));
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
        y5c y5cVar = this.w;
        bundle.putInt(k0, y5cVar.a);
        boolean z = y5cVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = y5cVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(y5c.e, y5cVar.a);
        bundle2.putBoolean(y5c.f, z);
        bundle2.putBoolean(y5c.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        mq5<x5c> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (x5c x5cVar : values) {
            x5cVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(x5c.c, x5cVar.a.c());
            bundle3.putIntArray(x5c.d, que.e(x5cVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, que.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                a6c a6cVar = (a6c) obj;
                if (this.a == a6cVar.a && this.b == a6cVar.b && this.c == a6cVar.c && this.d == a6cVar.d && this.e == a6cVar.e && this.f == a6cVar.f && this.g == a6cVar.g && this.h == a6cVar.h && this.l == a6cVar.l && this.i == a6cVar.i && this.j == a6cVar.j && this.k == a6cVar.k && this.m.equals(a6cVar.m) && this.n.equals(a6cVar.n) && this.o.equals(a6cVar.o) && this.p == a6cVar.p && this.q.equals(a6cVar.q) && this.s == a6cVar.s && this.t == a6cVar.t && this.r.equals(a6cVar.r) && this.u == a6cVar.u && this.v.equals(a6cVar.v) && this.w.equals(a6cVar.w) && this.x == a6cVar.x && this.z.equals(a6cVar.z) && this.y.equals(a6cVar.y) && this.A == a6cVar.A && this.B == a6cVar.B && this.C == a6cVar.C && this.D == a6cVar.D && this.E == a6cVar.E && this.F == a6cVar.F && this.G == a6cVar.G && qxe.b(this.H, a6cVar.H) && this.I.equals(a6cVar.I)) {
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
