package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class u4c {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final np4[] d;
    public int e;

    static {
        String str = ifc.a;
        f = "0";
        g = "1";
    }

    public u4c(String str, np4... np4VarArr) {
        boolean z;
        int h;
        if (np4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        this.b = str;
        this.d = np4VarArr;
        this.a = np4VarArr.length;
        String str2 = np4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = hi7.h(np4VarArr[0].s);
        } else {
            h = hi7.h(str2);
        }
        this.c = h;
        String str3 = np4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = np4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < np4VarArr.length; i2++) {
            String str4 = np4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, np4VarArr[0].d, np4VarArr[i2].d);
                return;
            } else if (i != (np4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(np4VarArr[0].f), Integer.toBinaryString(np4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder l = yqb.l("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        l.append(str3);
        l.append("' (track ");
        l.append(i);
        l.append(")");
        rid.d("TrackGroup", "", new IllegalStateException(l.toString()));
    }

    public final int a(np4 np4Var) {
        int i = 0;
        while (true) {
            np4[] np4VarArr = this.d;
            if (i < np4VarArr.length) {
                if (np4Var == np4VarArr[i]) {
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
        np4[] np4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(np4VarArr.length);
        int length = np4VarArr.length;
        int i = 0;
        while (i < length) {
            np4 np4Var = np4VarArr[i];
            List list = np4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(np4.a0, np4Var.a);
            bundle2.putString(np4.b0, np4Var.b);
            String str = np4.F0;
            kq5 kq5Var = np4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(kq5Var.size());
            int size = kq5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = kq5Var.get(i2);
                i2++;
                u06 u06Var = (u06) obj;
                u06Var.getClass();
                Bundle bundle3 = new Bundle();
                np4[] np4VarArr2 = np4VarArr;
                String str2 = u06Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(u06.c, str2);
                }
                bundle3.putString(u06.d, u06Var.b);
                arrayList2.add(bundle3);
                np4VarArr = np4VarArr2;
                length = i3;
            }
            np4[] np4VarArr3 = np4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(np4.c0, np4Var.d);
            bundle2.putInt(np4.d0, np4Var.e);
            bundle2.putInt(np4.e0, np4Var.f);
            bundle2.putFloat(np4.O0, np4Var.g);
            int i5 = np4Var.h;
            if (i5 != np4.Z.h) {
                bundle2.putInt(np4.G0, i5);
            }
            bundle2.putInt(np4.f0, np4Var.i);
            bundle2.putInt(np4.g0, np4Var.j);
            bundle2.putString(np4.h0, np4Var.l);
            String str3 = np4Var.n;
            if (str3 != null) {
                bundle2.putString(np4.K0, str3);
            }
            bundle2.putString(np4.i0, np4Var.s);
            bundle2.putString(np4.j0, np4Var.t);
            bundle2.putInt(np4.k0, np4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(np4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(np4.m0, np4Var.x);
            bundle2.putLong(np4.n0, np4Var.y);
            bundle2.putInt(np4.o0, np4Var.A);
            bundle2.putInt(np4.p0, np4Var.B);
            bundle2.putInt(np4.N0, np4Var.C);
            bundle2.putInt(np4.I0, np4Var.D);
            bundle2.putInt(np4.J0, np4Var.E);
            bundle2.putFloat(np4.q0, np4Var.F);
            bundle2.putInt(np4.r0, np4Var.G);
            bundle2.putBoolean(np4.M0, np4Var.H);
            bundle2.putFloat(np4.s0, np4Var.I);
            bundle2.putByteArray(np4.t0, np4Var.J);
            bundle2.putInt(np4.u0, np4Var.K);
            in2 in2Var = np4Var.L;
            if (in2Var != null) {
                String str4 = np4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(in2.i, in2Var.a);
                bundle4.putInt(in2.j, in2Var.b);
                bundle4.putInt(in2.k, in2Var.c);
                bundle4.putByteArray(in2.l, in2Var.d);
                bundle4.putInt(in2.m, in2Var.e);
                bundle4.putInt(in2.n, in2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(np4.H0, np4Var.M);
            bundle2.putInt(np4.w0, np4Var.N);
            bundle2.putInt(np4.L0, np4Var.O);
            bundle2.putInt(np4.x0, np4Var.P);
            bundle2.putInt(np4.y0, np4Var.Q);
            bundle2.putInt(np4.z0, np4Var.R);
            bundle2.putInt(np4.A0, np4Var.S);
            bundle2.putInt(np4.B0, np4Var.T);
            bundle2.putInt(np4.D0, np4Var.V);
            bundle2.putInt(np4.E0, np4Var.W);
            bundle2.putInt(np4.C0, np4Var.X);
            arrayList.add(bundle2);
            i++;
            np4VarArr = np4VarArr3;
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
        if (obj != null && u4c.class == obj.getClass()) {
            u4c u4cVar = (u4c) obj;
            if (this.b.equals(u4cVar.b) && Arrays.equals(this.d, u4cVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + ht2.j(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
