package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class v77 extends c4 {
    public static final Parcelable.Creator<v77> CREATOR;
    public String H;
    public JSONObject I;
    public int J;
    public boolean L;
    public ca M;
    public bff N;
    public x07 O;
    public r17 P;
    public boolean Q;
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
    public final ArrayList K = new ArrayList();
    public final SparseArray R = new SparseArray();

    static {
        ryh.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new img((byte) 16);
    }

    public v77(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ca caVar, bff bffVar, x07 x07Var, r17 r17Var) {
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
        this.H = str;
        if (str != null) {
            try {
                this.I = new JSONObject(this.H);
            } catch (JSONException unused) {
                this.I = null;
                this.H = null;
            }
        } else {
            this.I = null;
        }
        this.J = i6;
        if (arrayList != null && !arrayList.isEmpty()) {
            d(arrayList);
        }
        this.L = z2;
        this.M = caVar;
        this.N = bffVar;
        this.O = x07Var;
        this.P = r17Var;
        boolean z3 = false;
        if (r17Var != null && r17Var.s) {
            z3 = true;
        }
        this.Q = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v77.b(org.json.JSONObject, int):int");
    }

    public final void d(ArrayList arrayList) {
        ArrayList arrayList2 = this.K;
        arrayList2.clear();
        SparseArray sparseArray = this.R;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            s17 s17Var = (s17) arrayList.get(i);
            arrayList2.add(s17Var);
            sparseArray.put(s17Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof v77) {
                v77 v77Var = (v77) obj;
                if (this.I != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (v77Var.I != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != v77Var.b || this.c != v77Var.c || this.d != v77Var.d || this.e != v77Var.e || this.f != v77Var.f || this.h != v77Var.h || this.r != v77Var.r || this.s != v77Var.s || this.x != v77Var.x || this.y != v77Var.y || this.J != v77Var.J || !Arrays.equals(this.w, v77Var.w) || !hf1.d(Long.valueOf(this.n), Long.valueOf(v77Var.n)) || !hf1.d(this.K, v77Var.K) || !hf1.d(this.a, v77Var.a) || (((jSONObject = this.I) != null && (jSONObject2 = v77Var.I) != null && !x36.a(jSONObject, jSONObject2)) || this.L != v77Var.L || !hf1.d(this.M, v77Var.M) || !hf1.d(this.N, v77Var.N) || !hf1.d(this.O, v77Var.O) || !kxh.a(this.P, v77Var.P) || this.Q != v77Var.Q)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(this.b), Integer.valueOf(this.c), Double.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), Long.valueOf(this.h), Long.valueOf(this.n), Double.valueOf(this.r), Boolean.valueOf(this.s), Integer.valueOf(Arrays.hashCode(this.w)), Integer.valueOf(this.x), Integer.valueOf(this.y), String.valueOf(this.I), Integer.valueOf(this.J), this.K, Boolean.valueOf(this.L), this.M, this.N, this.O, this.P});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String jSONObject;
        JSONObject jSONObject2 = this.I;
        if (jSONObject2 == null) {
            jSONObject = null;
        } else {
            jSONObject = jSONObject2.toString();
        }
        this.H = jSONObject;
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 2, this.a, i);
        long j = this.b;
        n0i.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        n0i.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        n0i.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        n0i.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        n0i.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        n0i.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        n0i.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        n0i.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        n0i.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        n0i.j(parcel, 12, this.w);
        int i5 = this.x;
        n0i.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        n0i.q(parcel, 14, 4);
        parcel.writeInt(i6);
        n0i.l(parcel, 15, this.H);
        int i7 = this.J;
        n0i.q(parcel, 16, 4);
        parcel.writeInt(i7);
        n0i.p(parcel, 17, this.K);
        boolean z2 = this.L;
        n0i.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        n0i.k(parcel, 19, this.M, i);
        n0i.k(parcel, 20, this.N, i);
        n0i.k(parcel, 21, this.O, i);
        n0i.k(parcel, 22, this.P, i);
        n0i.s(parcel, r);
    }
}
