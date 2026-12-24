package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class rmc {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final ix4[] d;
    public int e;

    static {
        String str = ayc.a;
        f = "0";
        g = "1";
    }

    public rmc(String str, ix4... ix4VarArr) {
        boolean z;
        int h;
        if (ix4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        this.b = str;
        this.d = ix4VarArr;
        this.a = ix4VarArr.length;
        String str2 = ix4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = zt7.h(ix4VarArr[0].s);
        } else {
            h = zt7.h(str2);
        }
        this.c = h;
        String str3 = ix4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = ix4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < ix4VarArr.length; i2++) {
            String str4 = ix4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, ix4VarArr[0].d, ix4VarArr[i2].d);
                return;
            } else if (i != (ix4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(ix4VarArr[0].f), Integer.toBinaryString(ix4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder l = xyb.l("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        l.append(str3);
        l.append("' (track ");
        l.append(i);
        l.append(")");
        j3e.e("TrackGroup", "", new IllegalStateException(l.toString()));
    }

    public final int a(ix4 ix4Var) {
        int i = 0;
        while (true) {
            ix4[] ix4VarArr = this.d;
            if (i < ix4VarArr.length) {
                if (ix4Var == ix4VarArr[i]) {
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
        ix4[] ix4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ix4VarArr.length);
        int length = ix4VarArr.length;
        int i = 0;
        while (i < length) {
            ix4 ix4Var = ix4VarArr[i];
            List list = ix4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(ix4.a0, ix4Var.a);
            bundle2.putString(ix4.b0, ix4Var.b);
            String str = ix4.F0;
            b16 b16Var = ix4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(b16Var.size());
            int size = b16Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = b16Var.get(i2);
                i2++;
                ac6 ac6Var = (ac6) obj;
                ac6Var.getClass();
                Bundle bundle3 = new Bundle();
                ix4[] ix4VarArr2 = ix4VarArr;
                String str2 = ac6Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(ac6.c, str2);
                }
                bundle3.putString(ac6.d, ac6Var.b);
                arrayList2.add(bundle3);
                ix4VarArr = ix4VarArr2;
                length = i3;
            }
            ix4[] ix4VarArr3 = ix4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(ix4.c0, ix4Var.d);
            bundle2.putInt(ix4.d0, ix4Var.e);
            bundle2.putInt(ix4.e0, ix4Var.f);
            bundle2.putFloat(ix4.O0, ix4Var.g);
            int i5 = ix4Var.h;
            if (i5 != ix4.Z.h) {
                bundle2.putInt(ix4.G0, i5);
            }
            bundle2.putInt(ix4.f0, ix4Var.i);
            bundle2.putInt(ix4.g0, ix4Var.j);
            bundle2.putString(ix4.h0, ix4Var.l);
            String str3 = ix4Var.n;
            if (str3 != null) {
                bundle2.putString(ix4.K0, str3);
            }
            bundle2.putString(ix4.i0, ix4Var.s);
            bundle2.putString(ix4.j0, ix4Var.t);
            bundle2.putInt(ix4.k0, ix4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(ix4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(ix4.m0, ix4Var.x);
            bundle2.putLong(ix4.n0, ix4Var.y);
            bundle2.putInt(ix4.o0, ix4Var.A);
            bundle2.putInt(ix4.p0, ix4Var.B);
            bundle2.putInt(ix4.N0, ix4Var.C);
            bundle2.putInt(ix4.I0, ix4Var.D);
            bundle2.putInt(ix4.J0, ix4Var.E);
            bundle2.putFloat(ix4.q0, ix4Var.F);
            bundle2.putInt(ix4.r0, ix4Var.G);
            bundle2.putBoolean(ix4.M0, ix4Var.H);
            bundle2.putFloat(ix4.s0, ix4Var.I);
            bundle2.putByteArray(ix4.t0, ix4Var.J);
            bundle2.putInt(ix4.u0, ix4Var.K);
            tq2 tq2Var = ix4Var.L;
            if (tq2Var != null) {
                String str4 = ix4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(tq2.j, tq2Var.a);
                bundle4.putInt(tq2.k, tq2Var.b);
                bundle4.putInt(tq2.l, tq2Var.c);
                bundle4.putByteArray(tq2.m, tq2Var.d);
                bundle4.putInt(tq2.n, tq2Var.e);
                bundle4.putInt(tq2.o, tq2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(ix4.H0, ix4Var.M);
            bundle2.putInt(ix4.w0, ix4Var.N);
            bundle2.putInt(ix4.L0, ix4Var.O);
            bundle2.putInt(ix4.x0, ix4Var.P);
            bundle2.putInt(ix4.y0, ix4Var.Q);
            bundle2.putInt(ix4.z0, ix4Var.R);
            bundle2.putInt(ix4.A0, ix4Var.S);
            bundle2.putInt(ix4.B0, ix4Var.T);
            bundle2.putInt(ix4.D0, ix4Var.V);
            bundle2.putInt(ix4.E0, ix4Var.W);
            bundle2.putInt(ix4.C0, ix4Var.X);
            arrayList.add(bundle2);
            i++;
            ix4VarArr = ix4VarArr3;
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
        if (obj != null && rmc.class == obj.getClass()) {
            rmc rmcVar = (rmc) obj;
            if (this.b.equals(rmcVar.b) && Arrays.equals(this.d, rmcVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + ax2.k(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
