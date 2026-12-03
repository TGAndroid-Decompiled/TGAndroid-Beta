package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class q7c {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final cr4[] d;
    public int e;

    static {
        String str = gic.a;
        f = "0";
        g = "1";
    }

    public q7c(String str, cr4... cr4VarArr) {
        boolean z;
        int h;
        if (cr4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        this.b = str;
        this.d = cr4VarArr;
        this.a = cr4VarArr.length;
        String str2 = cr4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = ik7.h(cr4VarArr[0].s);
        } else {
            h = ik7.h(str2);
        }
        this.c = h;
        String str3 = cr4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = cr4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < cr4VarArr.length; i2++) {
            String str4 = cr4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, cr4VarArr[0].d, cr4VarArr[i2].d);
                return;
            } else if (i != (cr4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(cr4VarArr[0].f), Integer.toBinaryString(cr4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder l = ttb.l("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        l.append(str3);
        l.append("' (track ");
        l.append(i);
        l.append(")");
        amd.d("TrackGroup", "", new IllegalStateException(l.toString()));
    }

    public final int a(cr4 cr4Var) {
        int i = 0;
        while (true) {
            cr4[] cr4VarArr = this.d;
            if (i < cr4VarArr.length) {
                if (cr4Var == cr4VarArr[i]) {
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
        cr4[] cr4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(cr4VarArr.length);
        int length = cr4VarArr.length;
        int i = 0;
        while (i < length) {
            cr4 cr4Var = cr4VarArr[i];
            List list = cr4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(cr4.a0, cr4Var.a);
            bundle2.putString(cr4.b0, cr4Var.b);
            String str = cr4.F0;
            is5 is5Var = cr4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(is5Var.size());
            int size = is5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = is5Var.get(i2);
                i2++;
                t26 t26Var = (t26) obj;
                t26Var.getClass();
                Bundle bundle3 = new Bundle();
                cr4[] cr4VarArr2 = cr4VarArr;
                String str2 = t26Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(t26.c, str2);
                }
                bundle3.putString(t26.d, t26Var.b);
                arrayList2.add(bundle3);
                cr4VarArr = cr4VarArr2;
                length = i3;
            }
            cr4[] cr4VarArr3 = cr4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(cr4.c0, cr4Var.d);
            bundle2.putInt(cr4.d0, cr4Var.e);
            bundle2.putInt(cr4.e0, cr4Var.f);
            bundle2.putFloat(cr4.O0, cr4Var.g);
            int i5 = cr4Var.h;
            if (i5 != cr4.Z.h) {
                bundle2.putInt(cr4.G0, i5);
            }
            bundle2.putInt(cr4.f0, cr4Var.i);
            bundle2.putInt(cr4.g0, cr4Var.j);
            bundle2.putString(cr4.h0, cr4Var.l);
            String str3 = cr4Var.n;
            if (str3 != null) {
                bundle2.putString(cr4.K0, str3);
            }
            bundle2.putString(cr4.i0, cr4Var.s);
            bundle2.putString(cr4.j0, cr4Var.t);
            bundle2.putInt(cr4.k0, cr4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(cr4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(cr4.m0, cr4Var.x);
            bundle2.putLong(cr4.n0, cr4Var.y);
            bundle2.putInt(cr4.o0, cr4Var.A);
            bundle2.putInt(cr4.p0, cr4Var.B);
            bundle2.putInt(cr4.N0, cr4Var.C);
            bundle2.putInt(cr4.I0, cr4Var.D);
            bundle2.putInt(cr4.J0, cr4Var.E);
            bundle2.putFloat(cr4.q0, cr4Var.F);
            bundle2.putInt(cr4.r0, cr4Var.G);
            bundle2.putBoolean(cr4.M0, cr4Var.H);
            bundle2.putFloat(cr4.s0, cr4Var.I);
            bundle2.putByteArray(cr4.t0, cr4Var.J);
            bundle2.putInt(cr4.u0, cr4Var.K);
            sn2 sn2Var = cr4Var.L;
            if (sn2Var != null) {
                String str4 = cr4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(sn2.i, sn2Var.a);
                bundle4.putInt(sn2.j, sn2Var.b);
                bundle4.putInt(sn2.k, sn2Var.c);
                bundle4.putByteArray(sn2.l, sn2Var.d);
                bundle4.putInt(sn2.m, sn2Var.e);
                bundle4.putInt(sn2.n, sn2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(cr4.H0, cr4Var.M);
            bundle2.putInt(cr4.w0, cr4Var.N);
            bundle2.putInt(cr4.L0, cr4Var.O);
            bundle2.putInt(cr4.x0, cr4Var.P);
            bundle2.putInt(cr4.y0, cr4Var.Q);
            bundle2.putInt(cr4.z0, cr4Var.R);
            bundle2.putInt(cr4.A0, cr4Var.S);
            bundle2.putInt(cr4.B0, cr4Var.T);
            bundle2.putInt(cr4.D0, cr4Var.V);
            bundle2.putInt(cr4.E0, cr4Var.W);
            bundle2.putInt(cr4.C0, cr4Var.X);
            arrayList.add(bundle2);
            i++;
            cr4VarArr = cr4VarArr3;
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
        if (obj != null && q7c.class == obj.getClass()) {
            q7c q7cVar = (q7c) obj;
            if (this.b.equals(q7cVar.b) && Arrays.equals(this.d, q7cVar.d)) {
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
