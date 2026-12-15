package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class sbc {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final fs4[] d;
    public int e;

    static {
        String str = gmc.a;
        f = "0";
        g = "1";
    }

    public sbc(String str, fs4... fs4VarArr) {
        boolean z;
        int h;
        if (fs4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        a7f.f(z);
        this.b = str;
        this.d = fs4VarArr;
        this.a = fs4VarArr.length;
        String str2 = fs4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = qm7.h(fs4VarArr[0].s);
        } else {
            h = qm7.h(str2);
        }
        this.c = h;
        String str3 = fs4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = fs4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < fs4VarArr.length; i2++) {
            String str4 = fs4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, fs4VarArr[0].d, fs4VarArr[i2].d);
                return;
            } else if (i != (fs4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(fs4VarArr[0].f), Integer.toBinaryString(fs4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder l = c4c.l("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        l.append(str3);
        l.append("' (track ");
        l.append(i);
        l.append(")");
        zpd.d("TrackGroup", "", new IllegalStateException(l.toString()));
    }

    public final int a(fs4 fs4Var) {
        int i = 0;
        while (true) {
            fs4[] fs4VarArr = this.d;
            if (i < fs4VarArr.length) {
                if (fs4Var == fs4VarArr[i]) {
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
        fs4[] fs4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(fs4VarArr.length);
        int length = fs4VarArr.length;
        int i = 0;
        while (i < length) {
            fs4 fs4Var = fs4VarArr[i];
            List list = fs4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(fs4.a0, fs4Var.a);
            bundle2.putString(fs4.b0, fs4Var.b);
            String str = fs4.F0;
            wu5 wu5Var = fs4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(wu5Var.size());
            int size = wu5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = wu5Var.get(i2);
                i2++;
                i56 i56Var = (i56) obj;
                i56Var.getClass();
                Bundle bundle3 = new Bundle();
                fs4[] fs4VarArr2 = fs4VarArr;
                String str2 = i56Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(i56.c, str2);
                }
                bundle3.putString(i56.d, i56Var.b);
                arrayList2.add(bundle3);
                fs4VarArr = fs4VarArr2;
                length = i3;
            }
            fs4[] fs4VarArr3 = fs4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(fs4.c0, fs4Var.d);
            bundle2.putInt(fs4.d0, fs4Var.e);
            bundle2.putInt(fs4.e0, fs4Var.f);
            bundle2.putFloat(fs4.O0, fs4Var.g);
            int i5 = fs4Var.h;
            if (i5 != fs4.Z.h) {
                bundle2.putInt(fs4.G0, i5);
            }
            bundle2.putInt(fs4.f0, fs4Var.i);
            bundle2.putInt(fs4.g0, fs4Var.j);
            bundle2.putString(fs4.h0, fs4Var.l);
            String str3 = fs4Var.n;
            if (str3 != null) {
                bundle2.putString(fs4.K0, str3);
            }
            bundle2.putString(fs4.i0, fs4Var.s);
            bundle2.putString(fs4.j0, fs4Var.t);
            bundle2.putInt(fs4.k0, fs4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(fs4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(fs4.m0, fs4Var.x);
            bundle2.putLong(fs4.n0, fs4Var.y);
            bundle2.putInt(fs4.o0, fs4Var.A);
            bundle2.putInt(fs4.p0, fs4Var.B);
            bundle2.putInt(fs4.N0, fs4Var.C);
            bundle2.putInt(fs4.I0, fs4Var.D);
            bundle2.putInt(fs4.J0, fs4Var.E);
            bundle2.putFloat(fs4.q0, fs4Var.F);
            bundle2.putInt(fs4.r0, fs4Var.G);
            bundle2.putBoolean(fs4.M0, fs4Var.H);
            bundle2.putFloat(fs4.s0, fs4Var.I);
            bundle2.putByteArray(fs4.t0, fs4Var.J);
            bundle2.putInt(fs4.u0, fs4Var.K);
            no2 no2Var = fs4Var.L;
            if (no2Var != null) {
                String str4 = fs4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(no2.i, no2Var.a);
                bundle4.putInt(no2.j, no2Var.b);
                bundle4.putInt(no2.k, no2Var.c);
                bundle4.putByteArray(no2.l, no2Var.d);
                bundle4.putInt(no2.m, no2Var.e);
                bundle4.putInt(no2.n, no2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(fs4.H0, fs4Var.M);
            bundle2.putInt(fs4.w0, fs4Var.N);
            bundle2.putInt(fs4.L0, fs4Var.O);
            bundle2.putInt(fs4.x0, fs4Var.P);
            bundle2.putInt(fs4.y0, fs4Var.Q);
            bundle2.putInt(fs4.z0, fs4Var.R);
            bundle2.putInt(fs4.A0, fs4Var.S);
            bundle2.putInt(fs4.B0, fs4Var.T);
            bundle2.putInt(fs4.D0, fs4Var.V);
            bundle2.putInt(fs4.E0, fs4Var.W);
            bundle2.putInt(fs4.C0, fs4Var.X);
            arrayList.add(bundle2);
            i++;
            fs4VarArr = fs4VarArr3;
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
        if (obj != null && sbc.class == obj.getClass()) {
            sbc sbcVar = (sbc) obj;
            if (this.b.equals(sbcVar.b) && Arrays.equals(this.d, sbcVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + zu2.h(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
