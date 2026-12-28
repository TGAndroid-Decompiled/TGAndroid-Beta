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
    public String H;
    public JSONObject I;
    public int J;
    public boolean L;
    public ca M;
    public fbf N;
    public qz6 O;
    public k07 P;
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
        dvh.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new oig((byte) 16);
    }

    public o67(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ca caVar, fbf fbfVar, qz6 qz6Var, k07 k07Var) {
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
        this.N = fbfVar;
        this.O = qz6Var;
        this.P = k07Var;
        boolean z3 = false;
        if (k07Var != null && k07Var.s) {
            z3 = true;
        }
        this.Q = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o67.b(org.json.JSONObject, int):int");
    }

    public final void d(ArrayList arrayList) {
        ArrayList arrayList2 = this.K;
        arrayList2.clear();
        SparseArray sparseArray = this.R;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            l07 l07Var = (l07) arrayList.get(i);
            arrayList2.add(l07Var);
            sparseArray.put(l07Var.b, Integer.valueOf(i));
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
                if (this.I != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (o67Var.I != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != o67Var.b || this.c != o67Var.c || this.d != o67Var.d || this.e != o67Var.e || this.f != o67Var.f || this.h != o67Var.h || this.r != o67Var.r || this.s != o67Var.s || this.x != o67Var.x || this.y != o67Var.y || this.J != o67Var.J || !Arrays.equals(this.w, o67Var.w) || !gf1.d(Long.valueOf(this.n), Long.valueOf(o67Var.n)) || !gf1.d(this.K, o67Var.K) || !gf1.d(this.a, o67Var.a) || (((jSONObject = this.I) != null && (jSONObject2 = o67Var.I) != null && !w36.a(jSONObject, jSONObject2)) || this.L != o67Var.L || !gf1.d(this.M, o67Var.M) || !gf1.d(this.N, o67Var.N) || !gf1.d(this.O, o67Var.O) || !tth.a(this.P, o67Var.P) || this.Q != o67Var.Q)) {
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
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 2, this.a, i);
        long j = this.b;
        wwh.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        wwh.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        wwh.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        wwh.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        wwh.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        wwh.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        wwh.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        wwh.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        wwh.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        wwh.j(parcel, 12, this.w);
        int i5 = this.x;
        wwh.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        wwh.q(parcel, 14, 4);
        parcel.writeInt(i6);
        wwh.l(parcel, 15, this.H);
        int i7 = this.J;
        wwh.q(parcel, 16, 4);
        parcel.writeInt(i7);
        wwh.p(parcel, 17, this.K);
        boolean z2 = this.L;
        wwh.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        wwh.k(parcel, 19, this.M, i);
        wwh.k(parcel, 20, this.N, i);
        wwh.k(parcel, 21, this.O, i);
        wwh.k(parcel, 22, this.P, i);
        wwh.s(parcel, r);
    }
}
