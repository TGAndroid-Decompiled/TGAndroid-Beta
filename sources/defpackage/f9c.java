package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class f9c {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final mr4[] d;
    public int e;

    static {
        String str = wjc.a;
        f = "0";
        g = "1";
    }

    public f9c(String str, mr4... mr4VarArr) {
        boolean z;
        int h;
        if (mr4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        q4f.f(z);
        this.b = str;
        this.d = mr4VarArr;
        this.a = mr4VarArr.length;
        String str2 = mr4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = uk7.h(mr4VarArr[0].s);
        } else {
            h = uk7.h(str2);
        }
        this.c = h;
        String str3 = mr4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = mr4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < mr4VarArr.length; i2++) {
            String str4 = mr4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, mr4VarArr[0].d, mr4VarArr[i2].d);
                return;
            } else if (i != (mr4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(mr4VarArr[0].f), Integer.toBinaryString(mr4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder m = wub.m("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        m.append(str3);
        m.append("' (track ");
        m.append(i);
        m.append(")");
        qnd.d("TrackGroup", "", new IllegalStateException(m.toString()));
    }

    public final int a(mr4 mr4Var) {
        int i = 0;
        while (true) {
            mr4[] mr4VarArr = this.d;
            if (i < mr4VarArr.length) {
                if (mr4Var == mr4VarArr[i]) {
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
        mr4[] mr4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(mr4VarArr.length);
        int length = mr4VarArr.length;
        int i = 0;
        while (i < length) {
            mr4 mr4Var = mr4VarArr[i];
            List list = mr4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(mr4.a0, mr4Var.a);
            bundle2.putString(mr4.b0, mr4Var.b);
            String str = mr4.F0;
            rs5 rs5Var = mr4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(rs5Var.size());
            int size = rs5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = rs5Var.get(i2);
                i2++;
                e36 e36Var = (e36) obj;
                e36Var.getClass();
                Bundle bundle3 = new Bundle();
                mr4[] mr4VarArr2 = mr4VarArr;
                String str2 = e36Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(e36.c, str2);
                }
                bundle3.putString(e36.d, e36Var.b);
                arrayList2.add(bundle3);
                mr4VarArr = mr4VarArr2;
                length = i3;
            }
            mr4[] mr4VarArr3 = mr4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(mr4.c0, mr4Var.d);
            bundle2.putInt(mr4.d0, mr4Var.e);
            bundle2.putInt(mr4.e0, mr4Var.f);
            bundle2.putFloat(mr4.O0, mr4Var.g);
            int i5 = mr4Var.h;
            if (i5 != mr4.Z.h) {
                bundle2.putInt(mr4.G0, i5);
            }
            bundle2.putInt(mr4.f0, mr4Var.i);
            bundle2.putInt(mr4.g0, mr4Var.j);
            bundle2.putString(mr4.h0, mr4Var.l);
            String str3 = mr4Var.n;
            if (str3 != null) {
                bundle2.putString(mr4.K0, str3);
            }
            bundle2.putString(mr4.i0, mr4Var.s);
            bundle2.putString(mr4.j0, mr4Var.t);
            bundle2.putInt(mr4.k0, mr4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(mr4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(mr4.m0, mr4Var.x);
            bundle2.putLong(mr4.n0, mr4Var.y);
            bundle2.putInt(mr4.o0, mr4Var.A);
            bundle2.putInt(mr4.p0, mr4Var.B);
            bundle2.putInt(mr4.N0, mr4Var.C);
            bundle2.putInt(mr4.I0, mr4Var.D);
            bundle2.putInt(mr4.J0, mr4Var.E);
            bundle2.putFloat(mr4.q0, mr4Var.F);
            bundle2.putInt(mr4.r0, mr4Var.G);
            bundle2.putBoolean(mr4.M0, mr4Var.H);
            bundle2.putFloat(mr4.s0, mr4Var.I);
            bundle2.putByteArray(mr4.t0, mr4Var.J);
            bundle2.putInt(mr4.u0, mr4Var.K);
            sn2 sn2Var = mr4Var.L;
            if (sn2Var != null) {
                String str4 = mr4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(sn2.i, sn2Var.a);
                bundle4.putInt(sn2.j, sn2Var.b);
                bundle4.putInt(sn2.k, sn2Var.c);
                bundle4.putByteArray(sn2.l, sn2Var.d);
                bundle4.putInt(sn2.m, sn2Var.e);
                bundle4.putInt(sn2.n, sn2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(mr4.H0, mr4Var.M);
            bundle2.putInt(mr4.w0, mr4Var.N);
            bundle2.putInt(mr4.L0, mr4Var.O);
            bundle2.putInt(mr4.x0, mr4Var.P);
            bundle2.putInt(mr4.y0, mr4Var.Q);
            bundle2.putInt(mr4.z0, mr4Var.R);
            bundle2.putInt(mr4.A0, mr4Var.S);
            bundle2.putInt(mr4.B0, mr4Var.T);
            bundle2.putInt(mr4.D0, mr4Var.V);
            bundle2.putInt(mr4.E0, mr4Var.W);
            bundle2.putInt(mr4.C0, mr4Var.X);
            arrayList.add(bundle2);
            i++;
            mr4VarArr = mr4VarArr3;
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
        if (obj != null && f9c.class == obj.getClass()) {
            f9c f9cVar = (f9c) obj;
            if (this.b.equals(f9cVar.b) && Arrays.equals(this.d, f9cVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + zt2.j(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
