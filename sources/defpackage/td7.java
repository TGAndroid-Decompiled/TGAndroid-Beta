package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class td7 extends c4 {
    public static final Parcelable.Creator<td7> CREATOR;
    public String H;
    public JSONObject I;
    public int J;
    public boolean L;
    public ea M;
    public p1d N;
    public v67 O;
    public o77 P;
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
        zkf.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new z8e((byte) 16);
    }

    public td7(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ea eaVar, p1d p1dVar, v67 v67Var, o77 o77Var) {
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
        this.M = eaVar;
        this.N = p1dVar;
        this.O = v67Var;
        this.P = o77Var;
        boolean z3 = false;
        if (o77Var != null && o77Var.s) {
            z3 = true;
        }
        this.Q = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td7.b(org.json.JSONObject, int):int");
    }

    public final void d(ArrayList arrayList) {
        ArrayList arrayList2 = this.K;
        arrayList2.clear();
        SparseArray sparseArray = this.R;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            p77 p77Var = (p77) arrayList.get(i);
            arrayList2.add(p77Var);
            sparseArray.put(p77Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof td7) {
                td7 td7Var = (td7) obj;
                if (this.I != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (td7Var.I != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != td7Var.b || this.c != td7Var.c || this.d != td7Var.d || this.e != td7Var.e || this.f != td7Var.f || this.h != td7Var.h || this.r != td7Var.r || this.s != td7Var.s || this.x != td7Var.x || this.y != td7Var.y || this.J != td7Var.J || !Arrays.equals(this.w, td7Var.w) || !vg1.d(Long.valueOf(this.n), Long.valueOf(td7Var.n)) || !vg1.d(this.K, td7Var.K) || !vg1.d(this.a, td7Var.a) || (((jSONObject = this.I) != null && (jSONObject2 = td7Var.I) != null && !ba6.a(jSONObject, jSONObject2)) || this.L != td7Var.L || !vg1.d(this.M, td7Var.M) || !vg1.d(this.N, td7Var.N) || !vg1.d(this.O, td7Var.O) || !tjf.a(this.P, td7Var.P) || this.Q != td7Var.Q)) {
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
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        long j = this.b;
        umf.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        umf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        umf.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        umf.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        umf.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        umf.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        umf.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        umf.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        umf.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        umf.j(parcel, 12, this.w);
        int i5 = this.x;
        umf.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        umf.q(parcel, 14, 4);
        parcel.writeInt(i6);
        umf.l(parcel, 15, this.H);
        int i7 = this.J;
        umf.q(parcel, 16, 4);
        parcel.writeInt(i7);
        umf.p(parcel, 17, this.K);
        boolean z2 = this.L;
        umf.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        umf.k(parcel, 19, this.M, i);
        umf.k(parcel, 20, this.N, i);
        umf.k(parcel, 21, this.O, i);
        umf.k(parcel, 22, this.P, i);
        umf.s(parcel, r);
    }
}
