package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class v5e {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final cx4[] d;
    public int e;

    static {
        String str = ghe.a;
        f = "0";
        g = "1";
    }

    public v5e(String str, cx4... cx4VarArr) {
        boolean z;
        int h;
        if (cx4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        this.b = str;
        this.d = cx4VarArr;
        this.a = cx4VarArr.length;
        String str2 = cx4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = vt7.h(cx4VarArr[0].s);
        } else {
            h = vt7.h(str2);
        }
        this.c = h;
        String str3 = cx4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = cx4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < cx4VarArr.length; i2++) {
            String str4 = cx4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, cx4VarArr[0].d, cx4VarArr[i2].d);
                return;
            } else if (i != (cx4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(cx4VarArr[0].f), Integer.toBinaryString(cx4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder m = ayb.m("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        m.append(str3);
        m.append("' (track ");
        m.append(i);
        m.append(")");
        rmf.e("TrackGroup", "", new IllegalStateException(m.toString()));
    }

    public final int a(cx4 cx4Var) {
        int i = 0;
        while (true) {
            cx4[] cx4VarArr = this.d;
            if (i < cx4VarArr.length) {
                if (cx4Var == cx4VarArr[i]) {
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
        cx4[] cx4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(cx4VarArr.length);
        int length = cx4VarArr.length;
        int i = 0;
        while (i < length) {
            cx4 cx4Var = cx4VarArr[i];
            List list = cx4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(cx4.a0, cx4Var.a);
            bundle2.putString(cx4.b0, cx4Var.b);
            String str = cx4.F0;
            t06 t06Var = cx4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(t06Var.size());
            int size = t06Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = t06Var.get(i2);
                i2++;
                sb6 sb6Var = (sb6) obj;
                sb6Var.getClass();
                Bundle bundle3 = new Bundle();
                cx4[] cx4VarArr2 = cx4VarArr;
                String str2 = sb6Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(sb6.c, str2);
                }
                bundle3.putString(sb6.d, sb6Var.b);
                arrayList2.add(bundle3);
                cx4VarArr = cx4VarArr2;
                length = i3;
            }
            cx4[] cx4VarArr3 = cx4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(cx4.c0, cx4Var.d);
            bundle2.putInt(cx4.d0, cx4Var.e);
            bundle2.putInt(cx4.e0, cx4Var.f);
            bundle2.putFloat(cx4.O0, cx4Var.g);
            int i5 = cx4Var.h;
            if (i5 != cx4.Z.h) {
                bundle2.putInt(cx4.G0, i5);
            }
            bundle2.putInt(cx4.f0, cx4Var.i);
            bundle2.putInt(cx4.g0, cx4Var.j);
            bundle2.putString(cx4.h0, cx4Var.l);
            String str3 = cx4Var.n;
            if (str3 != null) {
                bundle2.putString(cx4.K0, str3);
            }
            bundle2.putString(cx4.i0, cx4Var.s);
            bundle2.putString(cx4.j0, cx4Var.t);
            bundle2.putInt(cx4.k0, cx4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(cx4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(cx4.m0, cx4Var.x);
            bundle2.putLong(cx4.n0, cx4Var.y);
            bundle2.putInt(cx4.o0, cx4Var.A);
            bundle2.putInt(cx4.p0, cx4Var.B);
            bundle2.putInt(cx4.N0, cx4Var.C);
            bundle2.putInt(cx4.I0, cx4Var.D);
            bundle2.putInt(cx4.J0, cx4Var.E);
            bundle2.putFloat(cx4.q0, cx4Var.F);
            bundle2.putInt(cx4.r0, cx4Var.G);
            bundle2.putBoolean(cx4.M0, cx4Var.H);
            bundle2.putFloat(cx4.s0, cx4Var.I);
            bundle2.putByteArray(cx4.t0, cx4Var.J);
            bundle2.putInt(cx4.u0, cx4Var.K);
            lq2 lq2Var = cx4Var.L;
            if (lq2Var != null) {
                String str4 = cx4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(lq2.j, lq2Var.a);
                bundle4.putInt(lq2.k, lq2Var.b);
                bundle4.putInt(lq2.l, lq2Var.c);
                bundle4.putByteArray(lq2.m, lq2Var.d);
                bundle4.putInt(lq2.n, lq2Var.e);
                bundle4.putInt(lq2.o, lq2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(cx4.H0, cx4Var.M);
            bundle2.putInt(cx4.w0, cx4Var.N);
            bundle2.putInt(cx4.L0, cx4Var.O);
            bundle2.putInt(cx4.x0, cx4Var.P);
            bundle2.putInt(cx4.y0, cx4Var.Q);
            bundle2.putInt(cx4.z0, cx4Var.R);
            bundle2.putInt(cx4.A0, cx4Var.S);
            bundle2.putInt(cx4.B0, cx4Var.T);
            bundle2.putInt(cx4.D0, cx4Var.V);
            bundle2.putInt(cx4.E0, cx4Var.W);
            bundle2.putInt(cx4.C0, cx4Var.X);
            arrayList.add(bundle2);
            i++;
            cx4VarArr = cx4VarArr3;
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
        if (obj != null && v5e.class == obj.getClass()) {
            v5e v5eVar = (v5e) obj;
            if (this.b.equals(v5eVar.b) && Arrays.equals(this.d, v5eVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + sw2.k(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
