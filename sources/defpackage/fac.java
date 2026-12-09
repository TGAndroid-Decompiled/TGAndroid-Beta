package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class fac {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final ur4[] d;
    public int e;

    static {
        String str = wkc.a;
        f = "0";
        g = "1";
    }

    public fac(String str, ur4... ur4VarArr) {
        boolean z;
        int h;
        if (ur4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        this.b = str;
        this.d = ur4VarArr;
        this.a = ur4VarArr.length;
        String str2 = ur4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = gm7.h(ur4VarArr[0].s);
        } else {
            h = gm7.h(str2);
        }
        this.c = h;
        String str3 = ur4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = ur4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < ur4VarArr.length; i2++) {
            String str4 = ur4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, ur4VarArr[0].d, ur4VarArr[i2].d);
                return;
            } else if (i != (ur4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(ur4VarArr[0].f), Integer.toBinaryString(ur4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder l = kwb.l("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        l.append(str3);
        l.append("' (track ");
        l.append(i);
        l.append(")");
        ood.d("TrackGroup", "", new IllegalStateException(l.toString()));
    }

    public final int a(ur4 ur4Var) {
        int i = 0;
        while (true) {
            ur4[] ur4VarArr = this.d;
            if (i < ur4VarArr.length) {
                if (ur4Var == ur4VarArr[i]) {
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
        ur4[] ur4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ur4VarArr.length);
        int length = ur4VarArr.length;
        int i = 0;
        while (i < length) {
            ur4 ur4Var = ur4VarArr[i];
            List list = ur4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(ur4.a0, ur4Var.a);
            bundle2.putString(ur4.b0, ur4Var.b);
            String str = ur4.F0;
            cu5 cu5Var = ur4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(cu5Var.size());
            int size = cu5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = cu5Var.get(i2);
                i2++;
                p46 p46Var = (p46) obj;
                p46Var.getClass();
                Bundle bundle3 = new Bundle();
                ur4[] ur4VarArr2 = ur4VarArr;
                String str2 = p46Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(p46.c, str2);
                }
                bundle3.putString(p46.d, p46Var.b);
                arrayList2.add(bundle3);
                ur4VarArr = ur4VarArr2;
                length = i3;
            }
            ur4[] ur4VarArr3 = ur4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(ur4.c0, ur4Var.d);
            bundle2.putInt(ur4.d0, ur4Var.e);
            bundle2.putInt(ur4.e0, ur4Var.f);
            bundle2.putFloat(ur4.O0, ur4Var.g);
            int i5 = ur4Var.h;
            if (i5 != ur4.Z.h) {
                bundle2.putInt(ur4.G0, i5);
            }
            bundle2.putInt(ur4.f0, ur4Var.i);
            bundle2.putInt(ur4.g0, ur4Var.j);
            bundle2.putString(ur4.h0, ur4Var.l);
            String str3 = ur4Var.n;
            if (str3 != null) {
                bundle2.putString(ur4.K0, str3);
            }
            bundle2.putString(ur4.i0, ur4Var.s);
            bundle2.putString(ur4.j0, ur4Var.t);
            bundle2.putInt(ur4.k0, ur4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(ur4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(ur4.m0, ur4Var.x);
            bundle2.putLong(ur4.n0, ur4Var.y);
            bundle2.putInt(ur4.o0, ur4Var.A);
            bundle2.putInt(ur4.p0, ur4Var.B);
            bundle2.putInt(ur4.N0, ur4Var.C);
            bundle2.putInt(ur4.I0, ur4Var.D);
            bundle2.putInt(ur4.J0, ur4Var.E);
            bundle2.putFloat(ur4.q0, ur4Var.F);
            bundle2.putInt(ur4.r0, ur4Var.G);
            bundle2.putBoolean(ur4.M0, ur4Var.H);
            bundle2.putFloat(ur4.s0, ur4Var.I);
            bundle2.putByteArray(ur4.t0, ur4Var.J);
            bundle2.putInt(ur4.u0, ur4Var.K);
            bo2 bo2Var = ur4Var.L;
            if (bo2Var != null) {
                String str4 = ur4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(bo2.i, bo2Var.a);
                bundle4.putInt(bo2.j, bo2Var.b);
                bundle4.putInt(bo2.k, bo2Var.c);
                bundle4.putByteArray(bo2.l, bo2Var.d);
                bundle4.putInt(bo2.m, bo2Var.e);
                bundle4.putInt(bo2.n, bo2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(ur4.H0, ur4Var.M);
            bundle2.putInt(ur4.w0, ur4Var.N);
            bundle2.putInt(ur4.L0, ur4Var.O);
            bundle2.putInt(ur4.x0, ur4Var.P);
            bundle2.putInt(ur4.y0, ur4Var.Q);
            bundle2.putInt(ur4.z0, ur4Var.R);
            bundle2.putInt(ur4.A0, ur4Var.S);
            bundle2.putInt(ur4.B0, ur4Var.T);
            bundle2.putInt(ur4.D0, ur4Var.V);
            bundle2.putInt(ur4.E0, ur4Var.W);
            bundle2.putInt(ur4.C0, ur4Var.X);
            arrayList.add(bundle2);
            i++;
            ur4VarArr = ur4VarArr3;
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
        if (obj != null && fac.class == obj.getClass()) {
            fac facVar = (fac) obj;
            if (this.b.equals(facVar.b) && Arrays.equals(this.d, facVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + lu2.i(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
