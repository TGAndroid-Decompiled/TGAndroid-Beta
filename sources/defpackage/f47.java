package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class f47 extends c4 {
    public static final Parcelable.Creator<f47> CREATOR;
    public String E;
    public JSONObject F;
    public int G;
    public boolean I;
    public ba J;
    public clc K;
    public ex6 L;
    public zx6 M;
    public boolean N;
    public MediaInfo a;
    public long b;
    public int c;
    public double d;
    public int e;
    public int f;
    public long h;
    public long n;
    public double r;
    public boolean s;
    public long[] w;
    public int x;
    public int y;
    public final ArrayList H = new ArrayList();
    public final SparseArray O = new SparseArray();

    static {
        u2f.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new rrd((byte) 16);
    }

    public f47(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ba baVar, clc clcVar, ex6 ex6Var, zx6 zx6Var) {
        this.a = mediaInfo;
        this.b = j;
        this.c = i;
        this.d = d;
        this.e = i2;
        this.f = i3;
        this.h = j2;
        this.n = j3;
        this.r = d2;
        this.s = z;
        this.w = jArr;
        this.x = i4;
        this.y = i5;
        this.E = str;
        if (str != null) {
            try {
                this.F = new JSONObject(this.E);
            } catch (JSONException unused) {
                this.F = null;
                this.E = null;
            }
        } else {
            this.F = null;
        }
        this.G = i6;
        if (arrayList != null && !arrayList.isEmpty()) {
            c(arrayList);
        }
        this.I = z2;
        this.J = baVar;
        this.K = clcVar;
        this.L = ex6Var;
        this.M = zx6Var;
        boolean z3 = false;
        if (zx6Var != null && zx6Var.s) {
            z3 = true;
        }
        this.N = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f47.b(org.json.JSONObject, int):int");
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        SparseArray sparseArray = this.O;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            ay6 ay6Var = (ay6) arrayList.get(i);
            arrayList2.add(ay6Var);
            sparseArray.put(ay6Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof f47) {
                f47 f47Var = (f47) obj;
                if (this.F != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (f47Var.F != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != f47Var.b || this.c != f47Var.c || this.d != f47Var.d || this.e != f47Var.e || this.f != f47Var.f || this.h != f47Var.h || this.r != f47Var.r || this.s != f47Var.s || this.x != f47Var.x || this.y != f47Var.y || this.G != f47Var.G || !Arrays.equals(this.w, f47Var.w) || !qe1.d(Long.valueOf(this.n), Long.valueOf(f47Var.n)) || !qe1.d(this.H, f47Var.H) || !qe1.d(this.a, f47Var.a) || (((jSONObject = this.F) != null && (jSONObject2 = f47Var.F) != null && !v06.a(jSONObject, jSONObject2)) || this.I != f47Var.I || !qe1.d(this.J, f47Var.J) || !qe1.d(this.K, f47Var.K) || !qe1.d(this.L, f47Var.L) || !p1f.a(this.M, f47Var.M) || this.N != f47Var.N)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(this.b), Integer.valueOf(this.c), Double.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), Long.valueOf(this.h), Long.valueOf(this.n), Double.valueOf(this.r), Boolean.valueOf(this.s), Integer.valueOf(Arrays.hashCode(this.w)), Integer.valueOf(this.x), Integer.valueOf(this.y), String.valueOf(this.F), Integer.valueOf(this.G), this.H, Boolean.valueOf(this.I), this.J, this.K, this.L, this.M});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String jSONObject;
        JSONObject jSONObject2 = this.F;
        if (jSONObject2 == null) {
            jSONObject = null;
        } else {
            jSONObject = jSONObject2.toString();
        }
        this.E = jSONObject;
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 2, this.a, i);
        long j = this.b;
        v4f.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        v4f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        v4f.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        v4f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        v4f.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        v4f.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        v4f.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        v4f.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        v4f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        v4f.j(parcel, 12, this.w);
        int i5 = this.x;
        v4f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        v4f.q(parcel, 14, 4);
        parcel.writeInt(i6);
        v4f.l(parcel, 15, this.E);
        int i7 = this.G;
        v4f.q(parcel, 16, 4);
        parcel.writeInt(i7);
        v4f.p(parcel, 17, this.H);
        boolean z2 = this.I;
        v4f.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        v4f.k(parcel, 19, this.J, i);
        v4f.k(parcel, 20, this.K, i);
        v4f.k(parcel, 21, this.L, i);
        v4f.k(parcel, 22, this.M, i);
        v4f.s(parcel, r);
    }
}
