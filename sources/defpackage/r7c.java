package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class r7c {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final er4[] d;
    public int e;

    static {
        String str = hic.a;
        f = "0";
        g = "1";
    }

    public r7c(String str, er4... er4VarArr) {
        boolean z;
        int h;
        if (er4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        this.b = str;
        this.d = er4VarArr;
        this.a = er4VarArr.length;
        String str2 = er4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = jk7.h(er4VarArr[0].s);
        } else {
            h = jk7.h(str2);
        }
        this.c = h;
        String str3 = er4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = er4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < er4VarArr.length; i2++) {
            String str4 = er4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, er4VarArr[0].d, er4VarArr[i2].d);
                return;
            } else if (i != (er4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(er4VarArr[0].f), Integer.toBinaryString(er4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder l = zzb.l("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        l.append(str3);
        l.append("' (track ");
        l.append(i);
        l.append(")");
        amd.d("TrackGroup", "", new IllegalStateException(l.toString()));
    }

    public final int a(er4 er4Var) {
        int i = 0;
        while (true) {
            er4[] er4VarArr = this.d;
            if (i < er4VarArr.length) {
                if (er4Var == er4VarArr[i]) {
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
        er4[] er4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(er4VarArr.length);
        int length = er4VarArr.length;
        int i = 0;
        while (i < length) {
            er4 er4Var = er4VarArr[i];
            List list = er4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(er4.a0, er4Var.a);
            bundle2.putString(er4.b0, er4Var.b);
            String str = er4.F0;
            ks5 ks5Var = er4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(ks5Var.size());
            int size = ks5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = ks5Var.get(i2);
                i2++;
                v26 v26Var = (v26) obj;
                v26Var.getClass();
                Bundle bundle3 = new Bundle();
                er4[] er4VarArr2 = er4VarArr;
                String str2 = v26Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(v26.c, str2);
                }
                bundle3.putString(v26.d, v26Var.b);
                arrayList2.add(bundle3);
                er4VarArr = er4VarArr2;
                length = i3;
            }
            er4[] er4VarArr3 = er4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(er4.c0, er4Var.d);
            bundle2.putInt(er4.d0, er4Var.e);
            bundle2.putInt(er4.e0, er4Var.f);
            bundle2.putFloat(er4.O0, er4Var.g);
            int i5 = er4Var.h;
            if (i5 != er4.Z.h) {
                bundle2.putInt(er4.G0, i5);
            }
            bundle2.putInt(er4.f0, er4Var.i);
            bundle2.putInt(er4.g0, er4Var.j);
            bundle2.putString(er4.h0, er4Var.l);
            String str3 = er4Var.n;
            if (str3 != null) {
                bundle2.putString(er4.K0, str3);
            }
            bundle2.putString(er4.i0, er4Var.s);
            bundle2.putString(er4.j0, er4Var.t);
            bundle2.putInt(er4.k0, er4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(er4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(er4.m0, er4Var.x);
            bundle2.putLong(er4.n0, er4Var.y);
            bundle2.putInt(er4.o0, er4Var.A);
            bundle2.putInt(er4.p0, er4Var.B);
            bundle2.putInt(er4.N0, er4Var.C);
            bundle2.putInt(er4.I0, er4Var.D);
            bundle2.putInt(er4.J0, er4Var.E);
            bundle2.putFloat(er4.q0, er4Var.F);
            bundle2.putInt(er4.r0, er4Var.G);
            bundle2.putBoolean(er4.M0, er4Var.H);
            bundle2.putFloat(er4.s0, er4Var.I);
            bundle2.putByteArray(er4.t0, er4Var.J);
            bundle2.putInt(er4.u0, er4Var.K);
            tn2 tn2Var = er4Var.L;
            if (tn2Var != null) {
                String str4 = er4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(tn2.i, tn2Var.a);
                bundle4.putInt(tn2.j, tn2Var.b);
                bundle4.putInt(tn2.k, tn2Var.c);
                bundle4.putByteArray(tn2.l, tn2Var.d);
                bundle4.putInt(tn2.m, tn2Var.e);
                bundle4.putInt(tn2.n, tn2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(er4.H0, er4Var.M);
            bundle2.putInt(er4.w0, er4Var.N);
            bundle2.putInt(er4.L0, er4Var.O);
            bundle2.putInt(er4.x0, er4Var.P);
            bundle2.putInt(er4.y0, er4Var.Q);
            bundle2.putInt(er4.z0, er4Var.R);
            bundle2.putInt(er4.A0, er4Var.S);
            bundle2.putInt(er4.B0, er4Var.T);
            bundle2.putInt(er4.D0, er4Var.V);
            bundle2.putInt(er4.E0, er4Var.W);
            bundle2.putInt(er4.C0, er4Var.X);
            arrayList.add(bundle2);
            i++;
            er4VarArr = er4VarArr3;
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
        if (obj != null && r7c.class == obj.getClass()) {
            r7c r7cVar = (r7c) obj;
            if (this.b.equals(r7cVar.b) && Arrays.equals(this.d, r7cVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + zt2.i(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
