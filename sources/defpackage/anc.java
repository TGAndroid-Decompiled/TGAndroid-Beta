package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class anc {
    public static final anc J = new anc(new zmc());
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
    public final f16 H;
    public final n16 I;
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
    public final zq9 m;
    public final zq9 n;
    public final zq9 o;
    public final int p;
    public final zq9 q;
    public final zq9 r;
    public final int s;
    public final int t;
    public final int u;
    public final zq9 v;
    public final ymc w;
    public final boolean x;
    public final zq9 y;
    public final zq9 z;

    static {
        String str = ayc.a;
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

    public anc(zmc zmcVar) {
        this.a = zmcVar.a;
        this.b = zmcVar.b;
        this.c = zmcVar.c;
        this.d = zmcVar.d;
        this.e = zmcVar.e;
        this.f = zmcVar.f;
        this.g = zmcVar.g;
        this.h = zmcVar.h;
        this.i = zmcVar.i;
        this.j = zmcVar.j;
        this.k = zmcVar.k;
        this.l = zmcVar.l;
        this.m = zmcVar.m;
        this.n = zmcVar.n;
        this.o = zmcVar.o;
        this.p = zmcVar.p;
        this.q = zmcVar.q;
        this.s = zmcVar.s;
        this.t = zmcVar.t;
        this.r = zmcVar.r;
        this.u = zmcVar.u;
        this.v = zmcVar.v;
        this.w = zmcVar.w;
        this.x = zmcVar.x;
        this.y = zmcVar.y;
        this.A = zmcVar.z;
        this.B = zmcVar.A;
        this.z = zmcVar.B;
        this.C = zmcVar.C;
        this.D = zmcVar.D;
        this.E = zmcVar.E;
        this.F = zmcVar.F;
        this.G = zmcVar.G;
        this.H = f16.b(zmcVar.H);
        this.I = n16.q(zmcVar.I);
    }

    public static anc b(Bundle bundle) {
        boolean z;
        ymc ymcVar;
        zq9 b;
        ?? obj = new Object();
        anc ancVar = J;
        obj.a = bundle.getInt(P, ancVar.a);
        obj.b = bundle.getInt(Q, ancVar.b);
        obj.c = bundle.getInt(R, ancVar.c);
        obj.d = bundle.getInt(S, ancVar.d);
        obj.e = bundle.getInt(T, ancVar.e);
        obj.f = bundle.getInt(U, ancVar.f);
        obj.g = bundle.getInt(V, ancVar.g);
        obj.h = bundle.getInt(W, ancVar.h);
        obj.i = bundle.getInt(X, ancVar.i);
        int i = bundle.getInt(Y, ancVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, ancVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, ancVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = b16.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = b16.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = b16.r(stringArray3);
        obj.p = bundle.getInt(i0, ancVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = zmc.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = b16.r(stringArray5);
        obj.s = bundle.getInt(L, ancVar.s);
        obj.t = bundle.getInt(b0, ancVar.t);
        obj.u = bundle.getInt(c0, ancVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = b16.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            a32 a32Var = new a32();
            String str = ymc.e;
            ymc ymcVar2 = ymc.d;
            a32Var.a = bundle2.getInt(str, ymcVar2.a);
            a32Var.b = bundle2.getBoolean(ymc.f, ymcVar2.b);
            a32Var.c = bundle2.getBoolean(ymc.g, ymcVar2.c);
            ymcVar = new ymc(a32Var);
        } else {
            a32 a32Var2 = new a32();
            ymc ymcVar3 = ymc.d;
            a32Var2.a = bundle.getInt(k0, ymcVar3.a);
            a32Var2.b = bundle.getBoolean(l0, ymcVar3.b);
            a32Var2.c = bundle.getBoolean(m0, ymcVar3.c);
            ymcVar = new ymc(a32Var2);
        }
        obj.w = ymcVar;
        obj.x = bundle.getBoolean(s0, ancVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = zmc.e(stringArray7);
        obj.z = bundle.getInt(N, ancVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, ancVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, ancVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = b16.r(stringArray8);
        obj.D = bundle.getBoolean(O, ancVar.D);
        obj.E = bundle.getBoolean(o0, ancVar.E);
        obj.F = bundle.getBoolean(e0, ancVar.F);
        obj.G = bundle.getBoolean(f0, ancVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = zq9.e;
        } else {
            b = e61.b(new p61((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            xmc xmcVar = (xmc) b.get(i2);
            obj.H.put(xmcVar.a, xmcVar);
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
        return new anc(obj);
    }

    public zmc a() {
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
        zq9 zq9Var = this.m;
        bundle.putStringArray(a0, (String[]) zq9Var.toArray(new String[0]));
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
        ymc ymcVar = this.w;
        bundle.putInt(k0, ymcVar.a);
        boolean z = ymcVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = ymcVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(ymc.e, ymcVar.a);
        bundle2.putBoolean(ymc.f, z);
        bundle2.putBoolean(ymc.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        w06<xmc> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (xmc xmcVar : values) {
            xmcVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(xmc.c, xmcVar.a.c());
            bundle3.putIntArray(xmc.d, oef.f(xmcVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, oef.f(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                anc ancVar = (anc) obj;
                if (this.a == ancVar.a && this.b == ancVar.b && this.c == ancVar.c && this.d == ancVar.d && this.e == ancVar.e && this.f == ancVar.f && this.g == ancVar.g && this.h == ancVar.h && this.l == ancVar.l && this.i == ancVar.i && this.j == ancVar.j && this.k == ancVar.k && this.m.equals(ancVar.m) && this.n.equals(ancVar.n) && this.o.equals(ancVar.o) && this.p == ancVar.p && this.q.equals(ancVar.q) && this.s == ancVar.s && this.t == ancVar.t && this.r.equals(ancVar.r) && this.u == ancVar.u && this.v.equals(ancVar.v) && this.w.equals(ancVar.w) && this.x == ancVar.x && this.z.equals(ancVar.z) && this.y.equals(ancVar.y) && this.A == ancVar.A && this.B == ancVar.B && this.C == ancVar.C && this.D == ancVar.D && this.E == ancVar.E && this.F == ancVar.F && this.G == ancVar.G && khf.b(this.H, ancVar.H) && this.I.equals(ancVar.I)) {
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
