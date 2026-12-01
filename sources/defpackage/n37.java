package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class n37 extends c4 {
    public static final Parcelable.Creator<n37> CREATOR;
    public String E;
    public JSONObject F;
    public int G;
    public boolean I;
    public aa J;
    public fkc K;
    public mw6 L;
    public ix6 M;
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
        w1f.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new rqd((byte) 16);
    }

    public n37(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, aa aaVar, fkc fkcVar, mw6 mw6Var, ix6 ix6Var) {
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
        this.J = aaVar;
        this.K = fkcVar;
        this.L = mw6Var;
        this.M = ix6Var;
        boolean z3 = false;
        if (ix6Var != null && ix6Var.s) {
            z3 = true;
        }
        this.N = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n37.b(org.json.JSONObject, int):int");
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        SparseArray sparseArray = this.O;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            jx6 jx6Var = (jx6) arrayList.get(i);
            arrayList2.add(jx6Var);
            sparseArray.put(jx6Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof n37) {
                n37 n37Var = (n37) obj;
                if (this.F != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (n37Var.F != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != n37Var.b || this.c != n37Var.c || this.d != n37Var.d || this.e != n37Var.e || this.f != n37Var.f || this.h != n37Var.h || this.r != n37Var.r || this.s != n37Var.s || this.x != n37Var.x || this.y != n37Var.y || this.G != n37Var.G || !Arrays.equals(this.w, n37Var.w) || !ee1.d(Long.valueOf(this.n), Long.valueOf(n37Var.n)) || !ee1.d(this.H, n37Var.H) || !ee1.d(this.a, n37Var.a) || (((jSONObject = this.F) != null && (jSONObject2 = n37Var.F) != null && !c06.a(jSONObject, jSONObject2)) || this.I != n37Var.I || !ee1.d(this.J, n37Var.J) || !ee1.d(this.K, n37Var.K) || !ee1.d(this.L, n37Var.L) || !r0f.a(this.M, n37Var.M) || this.N != n37Var.N)) {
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
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 2, this.a, i);
        long j = this.b;
        x3f.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        x3f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        x3f.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        x3f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        x3f.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        x3f.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        x3f.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        x3f.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        x3f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        x3f.j(parcel, 12, this.w);
        int i5 = this.x;
        x3f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        x3f.q(parcel, 14, 4);
        parcel.writeInt(i6);
        x3f.l(parcel, 15, this.E);
        int i7 = this.G;
        x3f.q(parcel, 16, 4);
        parcel.writeInt(i7);
        x3f.p(parcel, 17, this.H);
        boolean z2 = this.I;
        x3f.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        x3f.k(parcel, 19, this.J, i);
        x3f.k(parcel, 20, this.K, i);
        x3f.k(parcel, 21, this.L, i);
        x3f.k(parcel, 22, this.M, i);
        x3f.s(parcel, r);
    }
}
