package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class gc7 extends c4 {
    public static final Parcelable.Creator<gc7> CREATOR;
    public String H;
    public JSONObject I;
    public int J;
    public boolean L;
    public ea M;
    public ezc N;
    public j57 O;
    public c67 P;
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
        mif.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new k6e((byte) 16);
    }

    public gc7(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ea eaVar, ezc ezcVar, j57 j57Var, c67 c67Var) {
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
            c(arrayList);
        }
        this.L = z2;
        this.M = eaVar;
        this.N = ezcVar;
        this.O = j57Var;
        this.P = c67Var;
        boolean z3 = false;
        if (c67Var != null && c67Var.s) {
            z3 = true;
        }
        this.Q = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc7.b(org.json.JSONObject, int):int");
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.K;
        arrayList2.clear();
        SparseArray sparseArray = this.R;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            d67 d67Var = (d67) arrayList.get(i);
            arrayList2.add(d67Var);
            sparseArray.put(d67Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof gc7) {
                gc7 gc7Var = (gc7) obj;
                if (this.I != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (gc7Var.I != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != gc7Var.b || this.c != gc7Var.c || this.d != gc7Var.d || this.e != gc7Var.e || this.f != gc7Var.f || this.h != gc7Var.h || this.r != gc7Var.r || this.s != gc7Var.s || this.x != gc7Var.x || this.y != gc7Var.y || this.J != gc7Var.J || !Arrays.equals(this.w, gc7Var.w) || !vf1.d(Long.valueOf(this.n), Long.valueOf(gc7Var.n)) || !vf1.d(this.K, gc7Var.K) || !vf1.d(this.a, gc7Var.a) || (((jSONObject = this.I) != null && (jSONObject2 = gc7Var.I) != null && !t86.a(jSONObject, jSONObject2)) || this.L != gc7Var.L || !vf1.d(this.M, gc7Var.M) || !vf1.d(this.N, gc7Var.N) || !vf1.d(this.O, gc7Var.O) || !ghf.a(this.P, gc7Var.P) || this.Q != gc7Var.Q)) {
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
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 2, this.a, i);
        long j = this.b;
        hkf.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        hkf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        hkf.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        hkf.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        hkf.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        hkf.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        hkf.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        hkf.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        hkf.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        hkf.j(parcel, 12, this.w);
        int i5 = this.x;
        hkf.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        hkf.q(parcel, 14, 4);
        parcel.writeInt(i6);
        hkf.l(parcel, 15, this.H);
        int i7 = this.J;
        hkf.q(parcel, 16, 4);
        parcel.writeInt(i7);
        hkf.p(parcel, 17, this.K);
        boolean z2 = this.L;
        hkf.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        hkf.k(parcel, 19, this.M, i);
        hkf.k(parcel, 20, this.N, i);
        hkf.k(parcel, 21, this.O, i);
        hkf.k(parcel, 22, this.P, i);
        hkf.s(parcel, r);
    }
}
