package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class o27 extends c4 {
    public static final Parcelable.Creator<o27> CREATOR;
    public String E;
    public JSONObject F;
    public int G;
    public boolean I;
    public ba J;
    public ajc K;
    public ov6 L;
    public kw6 M;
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
        r0f.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new opd((byte) 16);
    }

    public o27(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ba baVar, ajc ajcVar, ov6 ov6Var, kw6 kw6Var) {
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
        this.K = ajcVar;
        this.L = ov6Var;
        this.M = kw6Var;
        boolean z3 = false;
        if (kw6Var != null && kw6Var.s) {
            z3 = true;
        }
        this.N = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o27.b(org.json.JSONObject, int):int");
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        SparseArray sparseArray = this.O;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            lw6 lw6Var = (lw6) arrayList.get(i);
            arrayList2.add(lw6Var);
            sparseArray.put(lw6Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof o27) {
                o27 o27Var = (o27) obj;
                if (this.F != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (o27Var.F != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != o27Var.b || this.c != o27Var.c || this.d != o27Var.d || this.e != o27Var.e || this.f != o27Var.f || this.h != o27Var.h || this.r != o27Var.r || this.s != o27Var.s || this.x != o27Var.x || this.y != o27Var.y || this.G != o27Var.G || !Arrays.equals(this.w, o27Var.w) || !sd1.d(Long.valueOf(this.n), Long.valueOf(o27Var.n)) || !sd1.d(this.H, o27Var.H) || !sd1.d(this.a, o27Var.a) || (((jSONObject = this.F) != null && (jSONObject2 = o27Var.F) != null && !ez5.a(jSONObject, jSONObject2)) || this.I != o27Var.I || !sd1.d(this.J, o27Var.J) || !sd1.d(this.K, o27Var.K) || !sd1.d(this.L, o27Var.L) || !nze.a(this.M, o27Var.M) || this.N != o27Var.N)) {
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
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 2, this.a, i);
        long j = this.b;
        u2f.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        u2f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        u2f.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        u2f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        u2f.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        u2f.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        u2f.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        u2f.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        u2f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        u2f.j(parcel, 12, this.w);
        int i5 = this.x;
        u2f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        u2f.q(parcel, 14, 4);
        parcel.writeInt(i6);
        u2f.l(parcel, 15, this.E);
        int i7 = this.G;
        u2f.q(parcel, 16, 4);
        parcel.writeInt(i7);
        u2f.p(parcel, 17, this.H);
        boolean z2 = this.I;
        u2f.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u2f.k(parcel, 19, this.J, i);
        u2f.k(parcel, 20, this.K, i);
        u2f.k(parcel, 21, this.L, i);
        u2f.k(parcel, 22, this.M, i);
        u2f.s(parcel, r);
    }
}
