package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class hlc {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final gx4[] d;
    public int e;

    static {
        String str = swc.a;
        f = "0";
        g = "1";
    }

    public hlc(String str, gx4... gx4VarArr) {
        boolean z;
        int h;
        if (gx4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        this.b = str;
        this.d = gx4VarArr;
        this.a = gx4VarArr.length;
        String str2 = gx4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = lt7.h(gx4VarArr[0].s);
        } else {
            h = lt7.h(str2);
        }
        this.c = h;
        String str3 = gx4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = gx4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < gx4VarArr.length; i2++) {
            String str4 = gx4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, gx4VarArr[0].d, gx4VarArr[i2].d);
                return;
            } else if (i != (gx4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(gx4VarArr[0].f), Integer.toBinaryString(gx4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder m = bxb.m("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        m.append(str3);
        m.append("' (track ");
        m.append(i);
        m.append(")");
        b2e.e("TrackGroup", "", new IllegalStateException(m.toString()));
    }

    public final int a(gx4 gx4Var) {
        int i = 0;
        while (true) {
            gx4[] gx4VarArr = this.d;
            if (i < gx4VarArr.length) {
                if (gx4Var == gx4VarArr[i]) {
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
        gx4[] gx4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(gx4VarArr.length);
        int length = gx4VarArr.length;
        int i = 0;
        while (i < length) {
            gx4 gx4Var = gx4VarArr[i];
            List list = gx4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(gx4.a0, gx4Var.a);
            bundle2.putString(gx4.b0, gx4Var.b);
            String str = gx4.F0;
            x06 x06Var = gx4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(x06Var.size());
            int size = x06Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = x06Var.get(i2);
                i2++;
                xb6 xb6Var = (xb6) obj;
                xb6Var.getClass();
                Bundle bundle3 = new Bundle();
                gx4[] gx4VarArr2 = gx4VarArr;
                String str2 = xb6Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(xb6.c, str2);
                }
                bundle3.putString(xb6.d, xb6Var.b);
                arrayList2.add(bundle3);
                gx4VarArr = gx4VarArr2;
                length = i3;
            }
            gx4[] gx4VarArr3 = gx4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(gx4.c0, gx4Var.d);
            bundle2.putInt(gx4.d0, gx4Var.e);
            bundle2.putInt(gx4.e0, gx4Var.f);
            bundle2.putFloat(gx4.O0, gx4Var.g);
            int i5 = gx4Var.h;
            if (i5 != gx4.Z.h) {
                bundle2.putInt(gx4.G0, i5);
            }
            bundle2.putInt(gx4.f0, gx4Var.i);
            bundle2.putInt(gx4.g0, gx4Var.j);
            bundle2.putString(gx4.h0, gx4Var.l);
            String str3 = gx4Var.n;
            if (str3 != null) {
                bundle2.putString(gx4.K0, str3);
            }
            bundle2.putString(gx4.i0, gx4Var.s);
            bundle2.putString(gx4.j0, gx4Var.t);
            bundle2.putInt(gx4.k0, gx4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(gx4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(gx4.m0, gx4Var.x);
            bundle2.putLong(gx4.n0, gx4Var.y);
            bundle2.putInt(gx4.o0, gx4Var.A);
            bundle2.putInt(gx4.p0, gx4Var.B);
            bundle2.putInt(gx4.N0, gx4Var.C);
            bundle2.putInt(gx4.I0, gx4Var.D);
            bundle2.putInt(gx4.J0, gx4Var.E);
            bundle2.putFloat(gx4.q0, gx4Var.F);
            bundle2.putInt(gx4.r0, gx4Var.G);
            bundle2.putBoolean(gx4.M0, gx4Var.H);
            bundle2.putFloat(gx4.s0, gx4Var.I);
            bundle2.putByteArray(gx4.t0, gx4Var.J);
            bundle2.putInt(gx4.u0, gx4Var.K);
            rq2 rq2Var = gx4Var.L;
            if (rq2Var != null) {
                String str4 = gx4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(rq2.j, rq2Var.a);
                bundle4.putInt(rq2.k, rq2Var.b);
                bundle4.putInt(rq2.l, rq2Var.c);
                bundle4.putByteArray(rq2.m, rq2Var.d);
                bundle4.putInt(rq2.n, rq2Var.e);
                bundle4.putInt(rq2.o, rq2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(gx4.H0, gx4Var.M);
            bundle2.putInt(gx4.w0, gx4Var.N);
            bundle2.putInt(gx4.L0, gx4Var.O);
            bundle2.putInt(gx4.x0, gx4Var.P);
            bundle2.putInt(gx4.y0, gx4Var.Q);
            bundle2.putInt(gx4.z0, gx4Var.R);
            bundle2.putInt(gx4.A0, gx4Var.S);
            bundle2.putInt(gx4.B0, gx4Var.T);
            bundle2.putInt(gx4.D0, gx4Var.V);
            bundle2.putInt(gx4.E0, gx4Var.W);
            bundle2.putInt(gx4.C0, gx4Var.X);
            arrayList.add(bundle2);
            i++;
            gx4VarArr = gx4VarArr3;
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
        if (obj != null && hlc.class == obj.getClass()) {
            hlc hlcVar = (hlc) obj;
            if (this.b.equals(hlcVar.b) && Arrays.equals(this.d, hlcVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + yw2.k(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
