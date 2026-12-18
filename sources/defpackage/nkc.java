package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class nkc {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final ew4[] d;
    public int e;

    static {
        String str = ovc.a;
        f = "0";
        g = "1";
    }

    public nkc(String str, ew4... ew4VarArr) {
        boolean z;
        int h;
        if (ew4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        this.b = str;
        this.d = ew4VarArr;
        this.a = ew4VarArr.length;
        String str2 = ew4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = ns7.h(ew4VarArr[0].s);
        } else {
            h = ns7.h(str2);
        }
        this.c = h;
        String str3 = ew4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = ew4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < ew4VarArr.length; i2++) {
            String str4 = ew4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, ew4VarArr[0].d, ew4VarArr[i2].d);
                return;
            } else if (i != (ew4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(ew4VarArr[0].f), Integer.toBinaryString(ew4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder j = cyb.j("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        j.append(str3);
        j.append("' (track ");
        j.append(i);
        j.append(")");
        v0e.e("TrackGroup", "", new IllegalStateException(j.toString()));
    }

    public final int a(ew4 ew4Var) {
        int i = 0;
        while (true) {
            ew4[] ew4VarArr = this.d;
            if (i < ew4VarArr.length) {
                if (ew4Var == ew4VarArr[i]) {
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
        ew4[] ew4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ew4VarArr.length);
        int length = ew4VarArr.length;
        int i = 0;
        while (i < length) {
            ew4 ew4Var = ew4VarArr[i];
            List list = ew4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(ew4.a0, ew4Var.a);
            bundle2.putString(ew4.b0, ew4Var.b);
            String str = ew4.F0;
            uz5 uz5Var = ew4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(uz5Var.size());
            int size = uz5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = uz5Var.get(i2);
                i2++;
                sa6 sa6Var = (sa6) obj;
                sa6Var.getClass();
                Bundle bundle3 = new Bundle();
                ew4[] ew4VarArr2 = ew4VarArr;
                String str2 = sa6Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(sa6.c, str2);
                }
                bundle3.putString(sa6.d, sa6Var.b);
                arrayList2.add(bundle3);
                ew4VarArr = ew4VarArr2;
                length = i3;
            }
            ew4[] ew4VarArr3 = ew4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(ew4.c0, ew4Var.d);
            bundle2.putInt(ew4.d0, ew4Var.e);
            bundle2.putInt(ew4.e0, ew4Var.f);
            bundle2.putFloat(ew4.O0, ew4Var.g);
            int i5 = ew4Var.h;
            if (i5 != ew4.Z.h) {
                bundle2.putInt(ew4.G0, i5);
            }
            bundle2.putInt(ew4.f0, ew4Var.i);
            bundle2.putInt(ew4.g0, ew4Var.j);
            bundle2.putString(ew4.h0, ew4Var.l);
            String str3 = ew4Var.n;
            if (str3 != null) {
                bundle2.putString(ew4.K0, str3);
            }
            bundle2.putString(ew4.i0, ew4Var.s);
            bundle2.putString(ew4.j0, ew4Var.t);
            bundle2.putInt(ew4.k0, ew4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(ew4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(ew4.m0, ew4Var.x);
            bundle2.putLong(ew4.n0, ew4Var.y);
            bundle2.putInt(ew4.o0, ew4Var.A);
            bundle2.putInt(ew4.p0, ew4Var.B);
            bundle2.putInt(ew4.N0, ew4Var.C);
            bundle2.putInt(ew4.I0, ew4Var.D);
            bundle2.putInt(ew4.J0, ew4Var.E);
            bundle2.putFloat(ew4.q0, ew4Var.F);
            bundle2.putInt(ew4.r0, ew4Var.G);
            bundle2.putBoolean(ew4.M0, ew4Var.H);
            bundle2.putFloat(ew4.s0, ew4Var.I);
            bundle2.putByteArray(ew4.t0, ew4Var.J);
            bundle2.putInt(ew4.u0, ew4Var.K);
            rp2 rp2Var = ew4Var.L;
            if (rp2Var != null) {
                String str4 = ew4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(rp2.j, rp2Var.a);
                bundle4.putInt(rp2.k, rp2Var.b);
                bundle4.putInt(rp2.l, rp2Var.c);
                bundle4.putByteArray(rp2.m, rp2Var.d);
                bundle4.putInt(rp2.n, rp2Var.e);
                bundle4.putInt(rp2.o, rp2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(ew4.H0, ew4Var.M);
            bundle2.putInt(ew4.w0, ew4Var.N);
            bundle2.putInt(ew4.L0, ew4Var.O);
            bundle2.putInt(ew4.x0, ew4Var.P);
            bundle2.putInt(ew4.y0, ew4Var.Q);
            bundle2.putInt(ew4.z0, ew4Var.R);
            bundle2.putInt(ew4.A0, ew4Var.S);
            bundle2.putInt(ew4.B0, ew4Var.T);
            bundle2.putInt(ew4.D0, ew4Var.V);
            bundle2.putInt(ew4.E0, ew4Var.W);
            bundle2.putInt(ew4.C0, ew4Var.X);
            arrayList.add(bundle2);
            i++;
            ew4VarArr = ew4VarArr3;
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
        if (obj != null && nkc.class == obj.getClass()) {
            nkc nkcVar = (nkc) obj;
            if (this.b.equals(nkcVar.b) && Arrays.equals(this.d, nkcVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + xv2.k(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
