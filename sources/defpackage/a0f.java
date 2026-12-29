package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class a0f {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final et4[] d;
    public int e;

    static {
        String str = lbf.a;
        f = "0";
        g = "1";
    }

    public a0f(String str, et4... et4VarArr) {
        boolean z;
        int h;
        if (et4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        this.b = str;
        this.d = et4VarArr;
        this.a = et4VarArr.length;
        String str2 = et4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = xn7.h(et4VarArr[0].s);
        } else {
            h = xn7.h(str2);
        }
        this.c = h;
        String str3 = et4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = et4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < et4VarArr.length; i2++) {
            String str4 = et4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, et4VarArr[0].d, et4VarArr[i2].d);
                return;
            } else if (i != (et4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(et4VarArr[0].f), Integer.toBinaryString(et4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder n = mob.n("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        n.append(str3);
        n.append("' (track ");
        n.append(i);
        n.append(")");
        tgg.e("TrackGroup", "", new IllegalStateException(n.toString()));
    }

    public final int a(et4 et4Var) {
        int i = 0;
        while (true) {
            et4[] et4VarArr = this.d;
            if (i < et4VarArr.length) {
                if (et4Var == et4VarArr[i]) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        et4[] et4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(et4VarArr.length);
        int length = et4VarArr.length;
        int i = 0;
        while (i < length) {
            et4 et4Var = et4VarArr[i];
            List list = et4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(et4.a0, et4Var.a);
            bundle2.putString(et4.b0, et4Var.b);
            String str = et4.F0;
            fv5 fv5Var = et4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(fv5Var.size());
            int size = fv5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = fv5Var.get(i2);
                i2++;
                v56 v56Var = (v56) obj;
                v56Var.getClass();
                Bundle bundle3 = new Bundle();
                et4[] et4VarArr2 = et4VarArr;
                String str2 = v56Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(v56.c, str2);
                }
                bundle3.putString(v56.d, v56Var.b);
                arrayList2.add(bundle3);
                et4VarArr = et4VarArr2;
                length = i3;
            }
            et4[] et4VarArr3 = et4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(et4.c0, et4Var.d);
            bundle2.putInt(et4.d0, et4Var.e);
            bundle2.putInt(et4.e0, et4Var.f);
            bundle2.putFloat(et4.O0, et4Var.g);
            int i5 = et4Var.h;
            if (i5 != et4.Z.h) {
                bundle2.putInt(et4.G0, i5);
            }
            bundle2.putInt(et4.f0, et4Var.i);
            bundle2.putInt(et4.g0, et4Var.j);
            bundle2.putString(et4.h0, et4Var.l);
            String str3 = et4Var.n;
            if (str3 != null) {
                bundle2.putString(et4.K0, str3);
            }
            bundle2.putString(et4.i0, et4Var.s);
            bundle2.putString(et4.j0, et4Var.t);
            bundle2.putInt(et4.k0, et4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(et4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(et4.m0, et4Var.x);
            bundle2.putLong(et4.n0, et4Var.y);
            bundle2.putInt(et4.o0, et4Var.A);
            bundle2.putInt(et4.p0, et4Var.B);
            bundle2.putInt(et4.N0, et4Var.C);
            bundle2.putInt(et4.I0, et4Var.D);
            bundle2.putInt(et4.J0, et4Var.E);
            bundle2.putFloat(et4.q0, et4Var.F);
            bundle2.putInt(et4.r0, et4Var.G);
            bundle2.putBoolean(et4.M0, et4Var.H);
            bundle2.putFloat(et4.s0, et4Var.I);
            bundle2.putByteArray(et4.t0, et4Var.J);
            bundle2.putInt(et4.u0, et4Var.K);
            xn2 xn2Var = et4Var.L;
            if (xn2Var != null) {
                String str4 = et4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(xn2.j, xn2Var.a);
                bundle4.putInt(xn2.k, xn2Var.b);
                bundle4.putInt(xn2.l, xn2Var.c);
                bundle4.putByteArray(xn2.m, xn2Var.d);
                bundle4.putInt(xn2.n, xn2Var.e);
                bundle4.putInt(xn2.o, xn2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(et4.H0, et4Var.M);
            bundle2.putInt(et4.w0, et4Var.N);
            bundle2.putInt(et4.L0, et4Var.O);
            bundle2.putInt(et4.x0, et4Var.P);
            bundle2.putInt(et4.y0, et4Var.Q);
            bundle2.putInt(et4.z0, et4Var.R);
            bundle2.putInt(et4.A0, et4Var.S);
            bundle2.putInt(et4.B0, et4Var.T);
            bundle2.putInt(et4.D0, et4Var.V);
            bundle2.putInt(et4.E0, et4Var.W);
            bundle2.putInt(et4.C0, et4Var.X);
            arrayList.add(bundle2);
            i++;
            et4VarArr = et4VarArr3;
            length = i4;
        }
        bundle.putParcelableArrayList(f, arrayList);
        bundle.putString(g, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a0f.class == obj.getClass()) {
            a0f a0fVar = (a0f) obj;
            if (this.b.equals(a0fVar.b) && Arrays.equals(this.d, a0fVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + eu2.k(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
