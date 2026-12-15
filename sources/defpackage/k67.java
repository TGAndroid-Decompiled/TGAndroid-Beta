package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class k67 extends c4 {
    public static final Parcelable.Creator<k67> CREATOR;
    public String E;
    public JSONObject F;
    public int G;
    public boolean I;
    public ea J;
    public dpc K;
    public kz6 L;
    public f07 M;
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
        z6f.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new pvd((byte) 16);
    }

    public k67(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ea eaVar, dpc dpcVar, kz6 kz6Var, f07 f07Var) {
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
        this.J = eaVar;
        this.K = dpcVar;
        this.L = kz6Var;
        this.M = f07Var;
        boolean z3 = false;
        if (f07Var != null && f07Var.s) {
            z3 = true;
        }
        this.N = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k67.b(org.json.JSONObject, int):int");
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        SparseArray sparseArray = this.O;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            g07 g07Var = (g07) arrayList.get(i);
            arrayList2.add(g07Var);
            sparseArray.put(g07Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof k67) {
                k67 k67Var = (k67) obj;
                if (this.F != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (k67Var.F != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != k67Var.b || this.c != k67Var.c || this.d != k67Var.d || this.e != k67Var.e || this.f != k67Var.f || this.h != k67Var.h || this.r != k67Var.r || this.s != k67Var.s || this.x != k67Var.x || this.y != k67Var.y || this.G != k67Var.G || !Arrays.equals(this.w, k67Var.w) || !ef1.d(Long.valueOf(this.n), Long.valueOf(k67Var.n)) || !ef1.d(this.H, k67Var.H) || !ef1.d(this.a, k67Var.a) || (((jSONObject = this.F) != null && (jSONObject2 = k67Var.F) != null && !k36.a(jSONObject, jSONObject2)) || this.I != k67Var.I || !ef1.d(this.J, k67Var.J) || !ef1.d(this.K, k67Var.K) || !ef1.d(this.L, k67Var.L) || !x5f.a(this.M, k67Var.M) || this.N != k67Var.N)) {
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
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 2, this.a, i);
        long j = this.b;
        c9f.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        c9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        c9f.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        c9f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        c9f.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        c9f.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        c9f.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        c9f.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        c9f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        c9f.j(parcel, 12, this.w);
        int i5 = this.x;
        c9f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        c9f.q(parcel, 14, 4);
        parcel.writeInt(i6);
        c9f.l(parcel, 15, this.E);
        int i7 = this.G;
        c9f.q(parcel, 16, 4);
        parcel.writeInt(i7);
        c9f.p(parcel, 17, this.H);
        boolean z2 = this.I;
        c9f.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        c9f.k(parcel, 19, this.J, i);
        c9f.k(parcel, 20, this.K, i);
        c9f.k(parcel, 21, this.L, i);
        c9f.k(parcel, 22, this.M, i);
        c9f.s(parcel, r);
    }
}
