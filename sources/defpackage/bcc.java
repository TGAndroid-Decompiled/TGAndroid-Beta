package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class bcc {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final is4[] d;
    public int e;

    static {
        String str = pmc.a;
        f = "0";
        g = "1";
    }

    public bcc(String str, is4... is4VarArr) {
        boolean z;
        int h;
        if (is4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        m7f.f(z);
        this.b = str;
        this.d = is4VarArr;
        this.a = is4VarArr.length;
        String str2 = is4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = um7.h(is4VarArr[0].s);
        } else {
            h = um7.h(str2);
        }
        this.c = h;
        String str3 = is4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = is4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < is4VarArr.length; i2++) {
            String str4 = is4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, is4VarArr[0].d, is4VarArr[i2].d);
                return;
            } else if (i != (is4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(is4VarArr[0].f), Integer.toBinaryString(is4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder l = l4c.l("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        l.append(str3);
        l.append("' (track ");
        l.append(i);
        l.append(")");
        lqd.d("TrackGroup", "", new IllegalStateException(l.toString()));
    }

    public final int a(is4 is4Var) {
        int i = 0;
        while (true) {
            is4[] is4VarArr = this.d;
            if (i < is4VarArr.length) {
                if (is4Var == is4VarArr[i]) {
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
        is4[] is4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(is4VarArr.length);
        int length = is4VarArr.length;
        int i = 0;
        while (i < length) {
            is4 is4Var = is4VarArr[i];
            List list = is4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(is4.a0, is4Var.a);
            bundle2.putString(is4.b0, is4Var.b);
            String str = is4.F0;
            zu5 zu5Var = is4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(zu5Var.size());
            int size = zu5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = zu5Var.get(i2);
                i2++;
                l56 l56Var = (l56) obj;
                l56Var.getClass();
                Bundle bundle3 = new Bundle();
                is4[] is4VarArr2 = is4VarArr;
                String str2 = l56Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(l56.c, str2);
                }
                bundle3.putString(l56.d, l56Var.b);
                arrayList2.add(bundle3);
                is4VarArr = is4VarArr2;
                length = i3;
            }
            is4[] is4VarArr3 = is4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(is4.c0, is4Var.d);
            bundle2.putInt(is4.d0, is4Var.e);
            bundle2.putInt(is4.e0, is4Var.f);
            bundle2.putFloat(is4.O0, is4Var.g);
            int i5 = is4Var.h;
            if (i5 != is4.Z.h) {
                bundle2.putInt(is4.G0, i5);
            }
            bundle2.putInt(is4.f0, is4Var.i);
            bundle2.putInt(is4.g0, is4Var.j);
            bundle2.putString(is4.h0, is4Var.l);
            String str3 = is4Var.n;
            if (str3 != null) {
                bundle2.putString(is4.K0, str3);
            }
            bundle2.putString(is4.i0, is4Var.s);
            bundle2.putString(is4.j0, is4Var.t);
            bundle2.putInt(is4.k0, is4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(is4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(is4.m0, is4Var.x);
            bundle2.putLong(is4.n0, is4Var.y);
            bundle2.putInt(is4.o0, is4Var.A);
            bundle2.putInt(is4.p0, is4Var.B);
            bundle2.putInt(is4.N0, is4Var.C);
            bundle2.putInt(is4.I0, is4Var.D);
            bundle2.putInt(is4.J0, is4Var.E);
            bundle2.putFloat(is4.q0, is4Var.F);
            bundle2.putInt(is4.r0, is4Var.G);
            bundle2.putBoolean(is4.M0, is4Var.H);
            bundle2.putFloat(is4.s0, is4Var.I);
            bundle2.putByteArray(is4.t0, is4Var.J);
            bundle2.putInt(is4.u0, is4Var.K);
            no2 no2Var = is4Var.L;
            if (no2Var != null) {
                String str4 = is4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(no2.i, no2Var.a);
                bundle4.putInt(no2.j, no2Var.b);
                bundle4.putInt(no2.k, no2Var.c);
                bundle4.putByteArray(no2.l, no2Var.d);
                bundle4.putInt(no2.m, no2Var.e);
                bundle4.putInt(no2.n, no2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(is4.H0, is4Var.M);
            bundle2.putInt(is4.w0, is4Var.N);
            bundle2.putInt(is4.L0, is4Var.O);
            bundle2.putInt(is4.x0, is4Var.P);
            bundle2.putInt(is4.y0, is4Var.Q);
            bundle2.putInt(is4.z0, is4Var.R);
            bundle2.putInt(is4.A0, is4Var.S);
            bundle2.putInt(is4.B0, is4Var.T);
            bundle2.putInt(is4.D0, is4Var.V);
            bundle2.putInt(is4.E0, is4Var.W);
            bundle2.putInt(is4.C0, is4Var.X);
            arrayList.add(bundle2);
            i++;
            is4VarArr = is4VarArr3;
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
        if (obj != null && bcc.class == obj.getClass()) {
            bcc bccVar = (bcc) obj;
            if (this.b.equals(bccVar.b) && Arrays.equals(this.d, bccVar.d)) {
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
