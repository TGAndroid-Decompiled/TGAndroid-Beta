package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class r47 extends c4 {
    public static final Parcelable.Creator<r47> CREATOR;
    public String E;
    public JSONObject F;
    public int G;
    public boolean I;
    public ba J;
    public rmc K;
    public qx6 L;
    public my6 M;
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
        n4f.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new htd((byte) 16);
    }

    public r47(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ba baVar, rmc rmcVar, qx6 qx6Var, my6 my6Var) {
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
        this.K = rmcVar;
        this.L = qx6Var;
        this.M = my6Var;
        boolean z3 = false;
        if (my6Var != null && my6Var.s) {
            z3 = true;
        }
        this.N = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r47.b(org.json.JSONObject, int):int");
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        SparseArray sparseArray = this.O;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            ny6 ny6Var = (ny6) arrayList.get(i);
            arrayList2.add(ny6Var);
            sparseArray.put(ny6Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof r47) {
                r47 r47Var = (r47) obj;
                if (this.F != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (r47Var.F != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != r47Var.b || this.c != r47Var.c || this.d != r47Var.d || this.e != r47Var.e || this.f != r47Var.f || this.h != r47Var.h || this.r != r47Var.r || this.s != r47Var.s || this.x != r47Var.x || this.y != r47Var.y || this.G != r47Var.G || !Arrays.equals(this.w, r47Var.w) || !re1.d(Long.valueOf(this.n), Long.valueOf(r47Var.n)) || !re1.d(this.H, r47Var.H) || !re1.d(this.a, r47Var.a) || (((jSONObject = this.F) != null && (jSONObject2 = r47Var.F) != null && !g16.a(jSONObject, jSONObject2)) || this.I != r47Var.I || !re1.d(this.J, r47Var.J) || !re1.d(this.K, r47Var.K) || !re1.d(this.L, r47Var.L) || !k3f.a(this.M, r47Var.M) || this.N != r47Var.N)) {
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
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        long j = this.b;
        q6f.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        q6f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        q6f.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        q6f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        q6f.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        q6f.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        q6f.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        q6f.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        q6f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        q6f.j(parcel, 12, this.w);
        int i5 = this.x;
        q6f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        q6f.q(parcel, 14, 4);
        parcel.writeInt(i6);
        q6f.l(parcel, 15, this.E);
        int i7 = this.G;
        q6f.q(parcel, 16, 4);
        parcel.writeInt(i7);
        q6f.p(parcel, 17, this.H);
        boolean z2 = this.I;
        q6f.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        q6f.k(parcel, 19, this.J, i);
        q6f.k(parcel, 20, this.K, i);
        q6f.k(parcel, 21, this.L, i);
        q6f.k(parcel, 22, this.M, i);
        q6f.s(parcel, r);
    }
}
