package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class o67 extends c4 {
    public static final Parcelable.Creator<o67> CREATOR;
    public String E;
    public JSONObject F;
    public int G;
    public boolean I;
    public ea J;
    public mpc K;
    public oz6 L;
    public j07 M;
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
        l7f.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new bwd((byte) 16);
    }

    public o67(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ea eaVar, mpc mpcVar, oz6 oz6Var, j07 j07Var) {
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
        this.K = mpcVar;
        this.L = oz6Var;
        this.M = j07Var;
        boolean z3 = false;
        if (j07Var != null && j07Var.s) {
            z3 = true;
        }
        this.N = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o67.b(org.json.JSONObject, int):int");
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        SparseArray sparseArray = this.O;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            k07 k07Var = (k07) arrayList.get(i);
            arrayList2.add(k07Var);
            sparseArray.put(k07Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof o67) {
                o67 o67Var = (o67) obj;
                if (this.F != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (o67Var.F != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != o67Var.b || this.c != o67Var.c || this.d != o67Var.d || this.e != o67Var.e || this.f != o67Var.f || this.h != o67Var.h || this.r != o67Var.r || this.s != o67Var.s || this.x != o67Var.x || this.y != o67Var.y || this.G != o67Var.G || !Arrays.equals(this.w, o67Var.w) || !ef1.d(Long.valueOf(this.n), Long.valueOf(o67Var.n)) || !ef1.d(this.H, o67Var.H) || !ef1.d(this.a, o67Var.a) || (((jSONObject = this.F) != null && (jSONObject2 = o67Var.F) != null && !n36.a(jSONObject, jSONObject2)) || this.I != o67Var.I || !ef1.d(this.J, o67Var.J) || !ef1.d(this.K, o67Var.K) || !ef1.d(this.L, o67Var.L) || !j6f.a(this.M, o67Var.M) || this.N != o67Var.N)) {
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
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 2, this.a, i);
        long j = this.b;
        o9f.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        o9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        o9f.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        o9f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        o9f.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        o9f.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        o9f.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        o9f.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        o9f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        o9f.j(parcel, 12, this.w);
        int i5 = this.x;
        o9f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        o9f.q(parcel, 14, 4);
        parcel.writeInt(i6);
        o9f.l(parcel, 15, this.E);
        int i7 = this.G;
        o9f.q(parcel, 16, 4);
        parcel.writeInt(i7);
        o9f.p(parcel, 17, this.H);
        boolean z2 = this.I;
        o9f.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        o9f.k(parcel, 19, this.J, i);
        o9f.k(parcel, 20, this.K, i);
        o9f.k(parcel, 21, this.L, i);
        o9f.k(parcel, 22, this.M, i);
        o9f.s(parcel, r);
    }
}
