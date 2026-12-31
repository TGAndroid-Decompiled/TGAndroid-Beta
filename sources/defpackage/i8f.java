package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class i8f {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final qq4[] d;
    public int e;

    static {
        String str = pjf.a;
        f = "0";
        g = "1";
    }

    public i8f(String str, qq4... qq4VarArr) {
        boolean z;
        int h;
        if (qq4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        this.b = str;
        this.d = qq4VarArr;
        this.a = qq4VarArr.length;
        String str2 = qq4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = rj7.h(qq4VarArr[0].s);
        } else {
            h = rj7.h(str2);
        }
        this.c = h;
        String str3 = qq4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = qq4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < qq4VarArr.length; i2++) {
            String str4 = qq4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, qq4VarArr[0].d, qq4VarArr[i2].d);
                return;
            } else if (i != (qq4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(qq4VarArr[0].f), Integer.toBinaryString(qq4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder o = loa.o("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        o.append(str3);
        o.append("' (track ");
        o.append(i);
        o.append(")");
        log.e("TrackGroup", "", new IllegalStateException(o.toString()));
    }

    public final int a(qq4 qq4Var) {
        int i = 0;
        while (true) {
            qq4[] qq4VarArr = this.d;
            if (i < qq4VarArr.length) {
                if (qq4Var == qq4VarArr[i]) {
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
        qq4[] qq4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(qq4VarArr.length);
        int length = qq4VarArr.length;
        int i = 0;
        while (i < length) {
            qq4 qq4Var = qq4VarArr[i];
            List list = qq4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(qq4.a0, qq4Var.a);
            bundle2.putString(qq4.b0, qq4Var.b);
            String str = qq4.F0;
            vr5 vr5Var = qq4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(vr5Var.size());
            int size = vr5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = vr5Var.get(i2);
                i2++;
                k26 k26Var = (k26) obj;
                k26Var.getClass();
                Bundle bundle3 = new Bundle();
                qq4[] qq4VarArr2 = qq4VarArr;
                String str2 = k26Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(k26.c, str2);
                }
                bundle3.putString(k26.d, k26Var.b);
                arrayList2.add(bundle3);
                qq4VarArr = qq4VarArr2;
                length = i3;
            }
            qq4[] qq4VarArr3 = qq4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(qq4.c0, qq4Var.d);
            bundle2.putInt(qq4.d0, qq4Var.e);
            bundle2.putInt(qq4.e0, qq4Var.f);
            bundle2.putFloat(qq4.O0, qq4Var.g);
            int i5 = qq4Var.h;
            if (i5 != qq4.Z.h) {
                bundle2.putInt(qq4.G0, i5);
            }
            bundle2.putInt(qq4.f0, qq4Var.i);
            bundle2.putInt(qq4.g0, qq4Var.j);
            bundle2.putString(qq4.h0, qq4Var.l);
            String str3 = qq4Var.n;
            if (str3 != null) {
                bundle2.putString(qq4.K0, str3);
            }
            bundle2.putString(qq4.i0, qq4Var.s);
            bundle2.putString(qq4.j0, qq4Var.t);
            bundle2.putInt(qq4.k0, qq4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(qq4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(qq4.m0, qq4Var.x);
            bundle2.putLong(qq4.n0, qq4Var.y);
            bundle2.putInt(qq4.o0, qq4Var.A);
            bundle2.putInt(qq4.p0, qq4Var.B);
            bundle2.putInt(qq4.N0, qq4Var.C);
            bundle2.putInt(qq4.I0, qq4Var.D);
            bundle2.putInt(qq4.J0, qq4Var.E);
            bundle2.putFloat(qq4.q0, qq4Var.F);
            bundle2.putInt(qq4.r0, qq4Var.G);
            bundle2.putBoolean(qq4.M0, qq4Var.H);
            bundle2.putFloat(qq4.s0, qq4Var.I);
            bundle2.putByteArray(qq4.t0, qq4Var.J);
            bundle2.putInt(qq4.u0, qq4Var.K);
            jm2 jm2Var = qq4Var.L;
            if (jm2Var != null) {
                String str4 = qq4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(jm2.j, jm2Var.a);
                bundle4.putInt(jm2.k, jm2Var.b);
                bundle4.putInt(jm2.l, jm2Var.c);
                bundle4.putByteArray(jm2.m, jm2Var.d);
                bundle4.putInt(jm2.n, jm2Var.e);
                bundle4.putInt(jm2.o, jm2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(qq4.H0, qq4Var.M);
            bundle2.putInt(qq4.w0, qq4Var.N);
            bundle2.putInt(qq4.L0, qq4Var.O);
            bundle2.putInt(qq4.x0, qq4Var.P);
            bundle2.putInt(qq4.y0, qq4Var.Q);
            bundle2.putInt(qq4.z0, qq4Var.R);
            bundle2.putInt(qq4.A0, qq4Var.S);
            bundle2.putInt(qq4.B0, qq4Var.T);
            bundle2.putInt(qq4.D0, qq4Var.V);
            bundle2.putInt(qq4.E0, qq4Var.W);
            bundle2.putInt(qq4.C0, qq4Var.X);
            arrayList.add(bundle2);
            i++;
            qq4VarArr = qq4VarArr3;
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
        if (obj != null && i8f.class == obj.getClass()) {
            i8f i8fVar = (i8f) obj;
            if (this.b.equals(i8fVar.b) && Arrays.equals(this.d, i8fVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + os2.k(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
