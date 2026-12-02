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
    public final dr4[] d;
    public int e;

    static {
        String str = hic.a;
        f = "0";
        g = "1";
    }

    public r7c(String str, dr4... dr4VarArr) {
        boolean z;
        int h;
        if (dr4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        w2f.f(z);
        this.b = str;
        this.d = dr4VarArr;
        this.a = dr4VarArr.length;
        String str2 = dr4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = jk7.h(dr4VarArr[0].s);
        } else {
            h = jk7.h(str2);
        }
        this.c = h;
        String str3 = dr4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = dr4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < dr4VarArr.length; i2++) {
            String str4 = dr4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, dr4VarArr[0].d, dr4VarArr[i2].d);
                return;
            } else if (i != (dr4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(dr4VarArr[0].f), Integer.toBinaryString(dr4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder l = utb.l("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        l.append(str3);
        l.append("' (track ");
        l.append(i);
        l.append(")");
        bmd.d("TrackGroup", "", new IllegalStateException(l.toString()));
    }

    public final int a(dr4 dr4Var) {
        int i = 0;
        while (true) {
            dr4[] dr4VarArr = this.d;
            if (i < dr4VarArr.length) {
                if (dr4Var == dr4VarArr[i]) {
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
        dr4[] dr4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(dr4VarArr.length);
        int length = dr4VarArr.length;
        int i = 0;
        while (i < length) {
            dr4 dr4Var = dr4VarArr[i];
            List list = dr4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(dr4.a0, dr4Var.a);
            bundle2.putString(dr4.b0, dr4Var.b);
            String str = dr4.F0;
            js5 js5Var = dr4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(js5Var.size());
            int size = js5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = js5Var.get(i2);
                i2++;
                u26 u26Var = (u26) obj;
                u26Var.getClass();
                Bundle bundle3 = new Bundle();
                dr4[] dr4VarArr2 = dr4VarArr;
                String str2 = u26Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(u26.c, str2);
                }
                bundle3.putString(u26.d, u26Var.b);
                arrayList2.add(bundle3);
                dr4VarArr = dr4VarArr2;
                length = i3;
            }
            dr4[] dr4VarArr3 = dr4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(dr4.c0, dr4Var.d);
            bundle2.putInt(dr4.d0, dr4Var.e);
            bundle2.putInt(dr4.e0, dr4Var.f);
            bundle2.putFloat(dr4.O0, dr4Var.g);
            int i5 = dr4Var.h;
            if (i5 != dr4.Z.h) {
                bundle2.putInt(dr4.G0, i5);
            }
            bundle2.putInt(dr4.f0, dr4Var.i);
            bundle2.putInt(dr4.g0, dr4Var.j);
            bundle2.putString(dr4.h0, dr4Var.l);
            String str3 = dr4Var.n;
            if (str3 != null) {
                bundle2.putString(dr4.K0, str3);
            }
            bundle2.putString(dr4.i0, dr4Var.s);
            bundle2.putString(dr4.j0, dr4Var.t);
            bundle2.putInt(dr4.k0, dr4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(dr4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(dr4.m0, dr4Var.x);
            bundle2.putLong(dr4.n0, dr4Var.y);
            bundle2.putInt(dr4.o0, dr4Var.A);
            bundle2.putInt(dr4.p0, dr4Var.B);
            bundle2.putInt(dr4.N0, dr4Var.C);
            bundle2.putInt(dr4.I0, dr4Var.D);
            bundle2.putInt(dr4.J0, dr4Var.E);
            bundle2.putFloat(dr4.q0, dr4Var.F);
            bundle2.putInt(dr4.r0, dr4Var.G);
            bundle2.putBoolean(dr4.M0, dr4Var.H);
            bundle2.putFloat(dr4.s0, dr4Var.I);
            bundle2.putByteArray(dr4.t0, dr4Var.J);
            bundle2.putInt(dr4.u0, dr4Var.K);
            sn2 sn2Var = dr4Var.L;
            if (sn2Var != null) {
                String str4 = dr4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(sn2.i, sn2Var.a);
                bundle4.putInt(sn2.j, sn2Var.b);
                bundle4.putInt(sn2.k, sn2Var.c);
                bundle4.putByteArray(sn2.l, sn2Var.d);
                bundle4.putInt(sn2.m, sn2Var.e);
                bundle4.putInt(sn2.n, sn2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(dr4.H0, dr4Var.M);
            bundle2.putInt(dr4.w0, dr4Var.N);
            bundle2.putInt(dr4.L0, dr4Var.O);
            bundle2.putInt(dr4.x0, dr4Var.P);
            bundle2.putInt(dr4.y0, dr4Var.Q);
            bundle2.putInt(dr4.z0, dr4Var.R);
            bundle2.putInt(dr4.A0, dr4Var.S);
            bundle2.putInt(dr4.B0, dr4Var.T);
            bundle2.putInt(dr4.D0, dr4Var.V);
            bundle2.putInt(dr4.E0, dr4Var.W);
            bundle2.putInt(dr4.C0, dr4Var.X);
            arrayList.add(bundle2);
            i++;
            dr4VarArr = dr4VarArr3;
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
            int hashCode = Arrays.hashCode(this.d) + wt2.j(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
