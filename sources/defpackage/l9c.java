package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class l9c {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final or4[] d;
    public int e;

    static {
        String str = dkc.a;
        f = "0";
        g = "1";
    }

    public l9c(String str, or4... or4VarArr) {
        boolean z;
        int h;
        if (or4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        this.b = str;
        this.d = or4VarArr;
        this.a = or4VarArr.length;
        String str2 = or4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = al7.h(or4VarArr[0].s);
        } else {
            h = al7.h(str2);
        }
        this.c = h;
        String str3 = or4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = or4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < or4VarArr.length; i2++) {
            String str4 = or4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, or4VarArr[0].d, or4VarArr[i2].d);
                return;
            } else if (i != (or4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(or4VarArr[0].f), Integer.toBinaryString(or4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder l = pvb.l("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        l.append(str3);
        l.append("' (track ");
        l.append(i);
        l.append(")");
        vnd.d("TrackGroup", "", new IllegalStateException(l.toString()));
    }

    public final int a(or4 or4Var) {
        int i = 0;
        while (true) {
            or4[] or4VarArr = this.d;
            if (i < or4VarArr.length) {
                if (or4Var == or4VarArr[i]) {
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
        or4[] or4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(or4VarArr.length);
        int length = or4VarArr.length;
        int i = 0;
        while (i < length) {
            or4 or4Var = or4VarArr[i];
            List list = or4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(or4.a0, or4Var.a);
            bundle2.putString(or4.b0, or4Var.b);
            String str = or4.F0;
            ys5 ys5Var = or4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(ys5Var.size());
            int size = ys5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = ys5Var.get(i2);
                i2++;
                j36 j36Var = (j36) obj;
                j36Var.getClass();
                Bundle bundle3 = new Bundle();
                or4[] or4VarArr2 = or4VarArr;
                String str2 = j36Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(j36.c, str2);
                }
                bundle3.putString(j36.d, j36Var.b);
                arrayList2.add(bundle3);
                or4VarArr = or4VarArr2;
                length = i3;
            }
            or4[] or4VarArr3 = or4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(or4.c0, or4Var.d);
            bundle2.putInt(or4.d0, or4Var.e);
            bundle2.putInt(or4.e0, or4Var.f);
            bundle2.putFloat(or4.O0, or4Var.g);
            int i5 = or4Var.h;
            if (i5 != or4.Z.h) {
                bundle2.putInt(or4.G0, i5);
            }
            bundle2.putInt(or4.f0, or4Var.i);
            bundle2.putInt(or4.g0, or4Var.j);
            bundle2.putString(or4.h0, or4Var.l);
            String str3 = or4Var.n;
            if (str3 != null) {
                bundle2.putString(or4.K0, str3);
            }
            bundle2.putString(or4.i0, or4Var.s);
            bundle2.putString(or4.j0, or4Var.t);
            bundle2.putInt(or4.k0, or4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(or4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(or4.m0, or4Var.x);
            bundle2.putLong(or4.n0, or4Var.y);
            bundle2.putInt(or4.o0, or4Var.A);
            bundle2.putInt(or4.p0, or4Var.B);
            bundle2.putInt(or4.N0, or4Var.C);
            bundle2.putInt(or4.I0, or4Var.D);
            bundle2.putInt(or4.J0, or4Var.E);
            bundle2.putFloat(or4.q0, or4Var.F);
            bundle2.putInt(or4.r0, or4Var.G);
            bundle2.putBoolean(or4.M0, or4Var.H);
            bundle2.putFloat(or4.s0, or4Var.I);
            bundle2.putByteArray(or4.t0, or4Var.J);
            bundle2.putInt(or4.u0, or4Var.K);
            wn2 wn2Var = or4Var.L;
            if (wn2Var != null) {
                String str4 = or4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(wn2.i, wn2Var.a);
                bundle4.putInt(wn2.j, wn2Var.b);
                bundle4.putInt(wn2.k, wn2Var.c);
                bundle4.putByteArray(wn2.l, wn2Var.d);
                bundle4.putInt(wn2.m, wn2Var.e);
                bundle4.putInt(wn2.n, wn2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(or4.H0, or4Var.M);
            bundle2.putInt(or4.w0, or4Var.N);
            bundle2.putInt(or4.L0, or4Var.O);
            bundle2.putInt(or4.x0, or4Var.P);
            bundle2.putInt(or4.y0, or4Var.Q);
            bundle2.putInt(or4.z0, or4Var.R);
            bundle2.putInt(or4.A0, or4Var.S);
            bundle2.putInt(or4.B0, or4Var.T);
            bundle2.putInt(or4.D0, or4Var.V);
            bundle2.putInt(or4.E0, or4Var.W);
            bundle2.putInt(or4.C0, or4Var.X);
            arrayList.add(bundle2);
            i++;
            or4VarArr = or4VarArr3;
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
        if (obj != null && l9c.class == obj.getClass()) {
            l9c l9cVar = (l9c) obj;
            if (this.b.equals(l9cVar.b) && Arrays.equals(this.d, l9cVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + gu2.i(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
