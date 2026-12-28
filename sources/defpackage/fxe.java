package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class fxe {
    public static final fxe J = new fxe(new exe());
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
    public final hv5 H;
    public final pv5 I;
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
    public final oh9 m;
    public final oh9 n;
    public final oh9 o;
    public final int p;
    public final oh9 q;
    public final oh9 r;
    public final int s;
    public final int t;
    public final int u;
    public final oh9 v;
    public final dxe w;
    public final boolean x;
    public final oh9 y;
    public final oh9 z;

    static {
        String str = t7f.a;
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

    public fxe(exe exeVar) {
        this.a = exeVar.a;
        this.b = exeVar.b;
        this.c = exeVar.c;
        this.d = exeVar.d;
        this.e = exeVar.e;
        this.f = exeVar.f;
        this.g = exeVar.g;
        this.h = exeVar.h;
        this.i = exeVar.i;
        this.j = exeVar.j;
        this.k = exeVar.k;
        this.l = exeVar.l;
        this.m = exeVar.m;
        this.n = exeVar.n;
        this.o = exeVar.o;
        this.p = exeVar.p;
        this.q = exeVar.q;
        this.s = exeVar.s;
        this.t = exeVar.t;
        this.r = exeVar.r;
        this.u = exeVar.u;
        this.v = exeVar.v;
        this.w = exeVar.w;
        this.x = exeVar.x;
        this.y = exeVar.y;
        this.A = exeVar.z;
        this.B = exeVar.A;
        this.z = exeVar.B;
        this.C = exeVar.C;
        this.D = exeVar.D;
        this.E = exeVar.E;
        this.F = exeVar.F;
        this.G = exeVar.G;
        this.H = hv5.b(exeVar.H);
        this.I = pv5.q(exeVar.I);
    }

    public static fxe b(Bundle bundle) {
        boolean z;
        dxe dxeVar;
        oh9 b;
        ?? obj = new Object();
        fxe fxeVar = J;
        obj.a = bundle.getInt(P, fxeVar.a);
        obj.b = bundle.getInt(Q, fxeVar.b);
        obj.c = bundle.getInt(R, fxeVar.c);
        obj.d = bundle.getInt(S, fxeVar.d);
        obj.e = bundle.getInt(T, fxeVar.e);
        obj.f = bundle.getInt(U, fxeVar.f);
        obj.g = bundle.getInt(V, fxeVar.g);
        obj.h = bundle.getInt(W, fxeVar.h);
        obj.i = bundle.getInt(X, fxeVar.i);
        int i = bundle.getInt(Y, fxeVar.j);
        obj.j = i;
        boolean z2 = true;
        if (obj.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, fxeVar.k)) {
            z = true;
        } else {
            z = false;
        }
        obj.k = z;
        obj.l = bundle.getBoolean(Z, fxeVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        obj.m = dv5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        obj.n = dv5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        obj.o = dv5.r(stringArray3);
        obj.p = bundle.getInt(i0, fxeVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        obj.q = exe.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        obj.r = dv5.r(stringArray5);
        obj.s = bundle.getInt(L, fxeVar.s);
        obj.t = bundle.getInt(b0, fxeVar.t);
        obj.u = bundle.getInt(c0, fxeVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        obj.v = dv5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            y02 y02Var = new y02();
            String str = dxe.e;
            dxe dxeVar2 = dxe.d;
            y02Var.a = bundle2.getInt(str, dxeVar2.a);
            y02Var.b = bundle2.getBoolean(dxe.f, dxeVar2.b);
            y02Var.c = bundle2.getBoolean(dxe.g, dxeVar2.c);
            dxeVar = new dxe(y02Var);
        } else {
            y02 y02Var2 = new y02();
            dxe dxeVar3 = dxe.d;
            y02Var2.a = bundle.getInt(k0, dxeVar3.a);
            y02Var2.b = bundle.getBoolean(l0, dxeVar3.b);
            y02Var2.c = bundle.getBoolean(m0, dxeVar3.c);
            dxeVar = new dxe(y02Var2);
        }
        obj.w = dxeVar;
        obj.x = bundle.getBoolean(s0, fxeVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        obj.y = exe.e(stringArray7);
        obj.z = bundle.getInt(N, fxeVar.A);
        obj.A = (obj.y.isEmpty() && obj.z == 0 && bundle.getBoolean(r0, fxeVar.B)) ? false : false;
        obj.C = bundle.getInt(j0, fxeVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        obj.B = dv5.r(stringArray8);
        obj.D = bundle.getBoolean(O, fxeVar.D);
        obj.E = bundle.getBoolean(o0, fxeVar.E);
        obj.F = bundle.getBoolean(e0, fxeVar.F);
        obj.G = bundle.getBoolean(f0, fxeVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        if (parcelableArrayList == null) {
            b = oh9.e;
        } else {
            b = v41.b(new g51((byte) 19), parcelableArrayList);
        }
        obj.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            cxe cxeVar = (cxe) b.get(i2);
            obj.H.put(cxeVar.a, cxeVar);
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
        return new fxe(obj);
    }

    public exe a() {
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
        oh9 oh9Var = this.m;
        bundle.putStringArray(a0, (String[]) oh9Var.toArray(new String[0]));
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
        dxe dxeVar = this.w;
        bundle.putInt(k0, dxeVar.a);
        boolean z = dxeVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = dxeVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(dxe.e, dxeVar.a);
        bundle2.putBoolean(dxe.f, z);
        bundle2.putBoolean(dxe.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        yu5<cxe> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (cxe cxeVar : values) {
            cxeVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(cxe.c, cxeVar.a.c());
            bundle3.putIntArray(cxe.d, eph.f(cxeVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, eph.f(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                fxe fxeVar = (fxe) obj;
                if (this.a == fxeVar.a && this.b == fxeVar.b && this.c == fxeVar.c && this.d == fxeVar.d && this.e == fxeVar.e && this.f == fxeVar.f && this.g == fxeVar.g && this.h == fxeVar.h && this.l == fxeVar.l && this.i == fxeVar.i && this.j == fxeVar.j && this.k == fxeVar.k && this.m.equals(fxeVar.m) && this.n.equals(fxeVar.n) && this.o.equals(fxeVar.o) && this.p == fxeVar.p && this.q.equals(fxeVar.q) && this.s == fxeVar.s && this.t == fxeVar.t && this.r.equals(fxeVar.r) && this.u == fxeVar.u && this.v.equals(fxeVar.v) && this.w.equals(fxeVar.w) && this.x == fxeVar.x && this.z.equals(fxeVar.z) && this.y.equals(fxeVar.y) && this.A == fxeVar.A && this.B == fxeVar.B && this.C == fxeVar.C && this.D == fxeVar.D && this.E == fxeVar.E && this.F == fxeVar.F && this.G == fxeVar.G && irh.b(this.H, fxeVar.H) && this.I.equals(fxeVar.I)) {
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
