package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class g47 extends c4 {
    public static final Parcelable.Creator<g47> CREATOR;
    public String E;
    public JSONObject F;
    public int G;
    public boolean I;
    public ba J;
    public dlc K;
    public fx6 L;
    public ay6 M;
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
        v2f.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new srd((byte) 16);
    }

    public g47(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ba baVar, dlc dlcVar, fx6 fx6Var, ay6 ay6Var) {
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
        this.K = dlcVar;
        this.L = fx6Var;
        this.M = ay6Var;
        boolean z3 = false;
        if (ay6Var != null && ay6Var.s) {
            z3 = true;
        }
        this.N = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g47.b(org.json.JSONObject, int):int");
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        SparseArray sparseArray = this.O;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            by6 by6Var = (by6) arrayList.get(i);
            arrayList2.add(by6Var);
            sparseArray.put(by6Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof g47) {
                g47 g47Var = (g47) obj;
                if (this.F != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (g47Var.F != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != g47Var.b || this.c != g47Var.c || this.d != g47Var.d || this.e != g47Var.e || this.f != g47Var.f || this.h != g47Var.h || this.r != g47Var.r || this.s != g47Var.s || this.x != g47Var.x || this.y != g47Var.y || this.G != g47Var.G || !Arrays.equals(this.w, g47Var.w) || !qe1.d(Long.valueOf(this.n), Long.valueOf(g47Var.n)) || !qe1.d(this.H, g47Var.H) || !qe1.d(this.a, g47Var.a) || (((jSONObject = this.F) != null && (jSONObject2 = g47Var.F) != null && !w06.a(jSONObject, jSONObject2)) || this.I != g47Var.I || !qe1.d(this.J, g47Var.J) || !qe1.d(this.K, g47Var.K) || !qe1.d(this.L, g47Var.L) || !q1f.a(this.M, g47Var.M) || this.N != g47Var.N)) {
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
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 2, this.a, i);
        long j = this.b;
        w4f.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        w4f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        w4f.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        w4f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        w4f.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        w4f.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        w4f.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        w4f.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        w4f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        w4f.j(parcel, 12, this.w);
        int i5 = this.x;
        w4f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        w4f.q(parcel, 14, 4);
        parcel.writeInt(i6);
        w4f.l(parcel, 15, this.E);
        int i7 = this.G;
        w4f.q(parcel, 16, 4);
        parcel.writeInt(i7);
        w4f.p(parcel, 17, this.H);
        boolean z2 = this.I;
        w4f.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        w4f.k(parcel, 19, this.J, i);
        w4f.k(parcel, 20, this.K, i);
        w4f.k(parcel, 21, this.L, i);
        w4f.k(parcel, 22, this.M, i);
        w4f.s(parcel, r);
    }
}
