package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class t4c {
    public static final t4c J = new t4c(new s4c());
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
    public final sp5 H;
    public final aq5 I;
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
    public final rb9 m;
    public final rb9 n;
    public final rb9 o;
    public final int p;
    public final rb9 q;
    public final rb9 r;
    public final int s;
    public final int t;
    public final int u;
    public final rb9 v;
    public final r4c w;
    public final boolean x;
    public final rb9 y;
    public final rb9 z;

    static {
        String str = xec.a;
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

    public t4c(s4c s4cVar) {
        this.a = s4cVar.a;
        this.b = s4cVar.b;
        this.c = s4cVar.c;
        this.d = s4cVar.d;
        this.e = s4cVar.e;
        this.f = s4cVar.f;
        this.g = s4cVar.g;
        this.h = s4cVar.h;
        this.i = s4cVar.i;
        this.j = s4cVar.j;
        this.k = s4cVar.k;
        this.l = s4cVar.l;
        this.m = s4cVar.m;
        this.n = s4cVar.n;
        this.o = s4cVar.o;
        this.p = s4cVar.p;
        this.q = s4cVar.q;
        this.s = s4cVar.s;
        this.t = s4cVar.t;
        this.r = s4cVar.r;
        this.u = s4cVar.u;
        this.v = s4cVar.v;
        this.w = s4cVar.w;
        this.x = s4cVar.x;
        this.y = s4cVar.y;
        this.A = s4cVar.z;
        this.B = s4cVar.A;
        this.z = s4cVar.B;
        this.C = s4cVar.C;
        this.D = s4cVar.D;
        this.E = s4cVar.E;
        this.F = s4cVar.F;
        this.G = s4cVar.G;
        this.H = sp5.b(s4cVar.H);
        this.I = aq5.q(s4cVar.I);
    }

    public static t4c b(Bundle bundle) {
        boolean z;
        r4c r4cVar;
        rb9 b;
        ?? obj = new Object();
        t4c t4cVar = J;
        obj.a = bundle.getInt(P, t4cVar.a);
        obj.b = bundle.getInt(Q, t4cVar.b);
        obj.c = bundle.getInt(R, t4cVar.c);
        obj.d = bundle.getInt(S, t4cVar.d);
        obj.e = bundle.getInt(T, t4cVar.e);
        obj.f = bundle.getInt(U, t4cVar.f);
        obj.g = bundle.getInt(V, t4cVar.g);
        obj.h = bundle.getInt(W, t4cVar.h);
        obj.i = bundle.getInt(X, t4cVar.i);
        int i = bundle.getInt(Y, t4cVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, t4cVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, t4cVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = op5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = op5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = op5.r(stringArray3);
        obj.p = bundle.getInt(i0, t4cVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = s4c.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = op5.r(stringArray5);
        obj.s = bundle.getInt(L, t4cVar.s);
        obj.t = bundle.getInt(b0, t4cVar.t);
        obj.u = bundle.getInt(c0, t4cVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = op5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            xz1 xz1Var = new xz1();
            String str = r4c.e;
            r4c r4cVar2 = r4c.d;
            xz1Var.a = bundle2.getInt(str, r4cVar2.a);
            xz1Var.b = bundle2.getBoolean(r4c.f, r4cVar2.b);
            xz1Var.c = bundle2.getBoolean(r4c.g, r4cVar2.c);
            r4cVar = new r4c(xz1Var);
        } else {
            xz1 xz1Var2 = new xz1();
            r4c r4cVar3 = r4c.d;
            xz1Var2.a = bundle.getInt(k0, r4cVar3.a);
            xz1Var2.b = bundle.getBoolean(l0, r4cVar3.b);
            xz1Var2.c = bundle.getBoolean(m0, r4cVar3.c);
            r4cVar = new r4c(xz1Var2);
        }
        obj.w = r4cVar;
        obj.x = bundle.getBoolean(s0, t4cVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = s4c.e(stringArray7);
        obj.z = bundle.getInt(N, t4cVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, t4cVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, t4cVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = op5.r(stringArray8);
        obj.D = bundle.getBoolean(O, t4cVar.D);
        obj.E = bundle.getBoolean(o0, t4cVar.E);
        obj.F = bundle.getBoolean(e0, t4cVar.F);
        obj.G = bundle.getBoolean(f0, t4cVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = rb9.e;
        } else {
            b = f31.b(new q31((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            q4c q4cVar = (q4c) b.get(i2);
            obj.H.put(q4cVar.a, q4cVar);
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
        return new t4c(obj);
    }

    public s4c a() {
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
        rb9 rb9Var = this.m;
        bundle.putStringArray(a0, (String[]) rb9Var.toArray(new String[0]));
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
        r4c r4cVar = this.w;
        bundle.putInt(k0, r4cVar.a);
        boolean z = r4cVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = r4cVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(r4c.e, r4cVar.a);
        bundle2.putBoolean(r4c.f, z);
        bundle2.putBoolean(r4c.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        ip5<q4c> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (q4c q4cVar : values) {
            q4cVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(q4c.c, q4cVar.a.c());
            bundle3.putIntArray(q4c.d, vse.e(q4cVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, vse.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                t4c t4cVar = (t4c) obj;
                if (this.a == t4cVar.a && this.b == t4cVar.b && this.c == t4cVar.c && this.d == t4cVar.d && this.e == t4cVar.e && this.f == t4cVar.f && this.g == t4cVar.g && this.h == t4cVar.h && this.l == t4cVar.l && this.i == t4cVar.i && this.j == t4cVar.j && this.k == t4cVar.k && this.m.equals(t4cVar.m) && this.n.equals(t4cVar.n) && this.o.equals(t4cVar.o) && this.p == t4cVar.p && this.q.equals(t4cVar.q) && this.s == t4cVar.s && this.t == t4cVar.t && this.r.equals(t4cVar.r) && this.u == t4cVar.u && this.v.equals(t4cVar.v) && this.w.equals(t4cVar.w) && this.x == t4cVar.x && this.z.equals(t4cVar.z) && this.y.equals(t4cVar.y) && this.A == t4cVar.A && this.B == t4cVar.B && this.C == t4cVar.C && this.D == t4cVar.D && this.E == t4cVar.E && this.F == t4cVar.F && this.G == t4cVar.G && rve.b(this.H, t4cVar.H) && this.I.equals(t4cVar.I)) {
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
