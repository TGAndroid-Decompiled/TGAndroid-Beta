package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class k4c {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final ip4[] d;
    public int e;

    static {
        String str = xec.a;
        f = "0";
        g = "1";
    }

    public k4c(String str, ip4... ip4VarArr) {
        boolean z;
        int h;
        if (ip4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        yye.f(z);
        this.b = str;
        this.d = ip4VarArr;
        this.a = ip4VarArr.length;
        String str2 = ip4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = lh7.h(ip4VarArr[0].s);
        } else {
            h = lh7.h(str2);
        }
        this.c = h;
        String str3 = ip4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = ip4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < ip4VarArr.length; i2++) {
            String str4 = ip4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, ip4VarArr[0].d, ip4VarArr[i2].d);
                return;
            } else if (i != (ip4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(ip4VarArr[0].f), Integer.toBinaryString(ip4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder l = mqb.l("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        l.append(str3);
        l.append("' (track ");
        l.append(i);
        l.append(")");
        bid.d("TrackGroup", "", new IllegalStateException(l.toString()));
    }

    public final int a(ip4 ip4Var) {
        int i = 0;
        while (true) {
            ip4[] ip4VarArr = this.d;
            if (i < ip4VarArr.length) {
                if (ip4Var == ip4VarArr[i]) {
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
        ip4[] ip4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ip4VarArr.length);
        int length = ip4VarArr.length;
        int i = 0;
        while (i < length) {
            ip4 ip4Var = ip4VarArr[i];
            List list = ip4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(ip4.a0, ip4Var.a);
            bundle2.putString(ip4.b0, ip4Var.b);
            String str = ip4.F0;
            op5 op5Var = ip4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(op5Var.size());
            int size = op5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = op5Var.get(i2);
                i2++;
                zz5 zz5Var = (zz5) obj;
                zz5Var.getClass();
                Bundle bundle3 = new Bundle();
                ip4[] ip4VarArr2 = ip4VarArr;
                String str2 = zz5Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(zz5.c, str2);
                }
                bundle3.putString(zz5.d, zz5Var.b);
                arrayList2.add(bundle3);
                ip4VarArr = ip4VarArr2;
                length = i3;
            }
            ip4[] ip4VarArr3 = ip4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(ip4.c0, ip4Var.d);
            bundle2.putInt(ip4.d0, ip4Var.e);
            bundle2.putInt(ip4.e0, ip4Var.f);
            bundle2.putFloat(ip4.O0, ip4Var.g);
            int i5 = ip4Var.h;
            if (i5 != ip4.Z.h) {
                bundle2.putInt(ip4.G0, i5);
            }
            bundle2.putInt(ip4.f0, ip4Var.i);
            bundle2.putInt(ip4.g0, ip4Var.j);
            bundle2.putString(ip4.h0, ip4Var.l);
            String str3 = ip4Var.n;
            if (str3 != null) {
                bundle2.putString(ip4.K0, str3);
            }
            bundle2.putString(ip4.i0, ip4Var.s);
            bundle2.putString(ip4.j0, ip4Var.t);
            bundle2.putInt(ip4.k0, ip4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(ip4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(ip4.m0, ip4Var.x);
            bundle2.putLong(ip4.n0, ip4Var.y);
            bundle2.putInt(ip4.o0, ip4Var.A);
            bundle2.putInt(ip4.p0, ip4Var.B);
            bundle2.putInt(ip4.N0, ip4Var.C);
            bundle2.putInt(ip4.I0, ip4Var.D);
            bundle2.putInt(ip4.J0, ip4Var.E);
            bundle2.putFloat(ip4.q0, ip4Var.F);
            bundle2.putInt(ip4.r0, ip4Var.G);
            bundle2.putBoolean(ip4.M0, ip4Var.H);
            bundle2.putFloat(ip4.s0, ip4Var.I);
            bundle2.putByteArray(ip4.t0, ip4Var.J);
            bundle2.putInt(ip4.u0, ip4Var.K);
            km2 km2Var = ip4Var.L;
            if (km2Var != null) {
                String str4 = ip4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(km2.i, km2Var.a);
                bundle4.putInt(km2.j, km2Var.b);
                bundle4.putInt(km2.k, km2Var.c);
                bundle4.putByteArray(km2.l, km2Var.d);
                bundle4.putInt(km2.m, km2Var.e);
                bundle4.putInt(km2.n, km2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(ip4.H0, ip4Var.M);
            bundle2.putInt(ip4.w0, ip4Var.N);
            bundle2.putInt(ip4.L0, ip4Var.O);
            bundle2.putInt(ip4.x0, ip4Var.P);
            bundle2.putInt(ip4.y0, ip4Var.Q);
            bundle2.putInt(ip4.z0, ip4Var.R);
            bundle2.putInt(ip4.A0, ip4Var.S);
            bundle2.putInt(ip4.B0, ip4Var.T);
            bundle2.putInt(ip4.D0, ip4Var.V);
            bundle2.putInt(ip4.E0, ip4Var.W);
            bundle2.putInt(ip4.C0, ip4Var.X);
            arrayList.add(bundle2);
            i++;
            ip4VarArr = ip4VarArr3;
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
        if (obj != null && k4c.class == obj.getClass()) {
            k4c k4cVar = (k4c) obj;
            if (this.b.equals(k4cVar.b) && Arrays.equals(this.d, k4cVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + ks2.j(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
