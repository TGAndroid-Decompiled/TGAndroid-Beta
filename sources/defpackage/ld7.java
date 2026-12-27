package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class ld7 extends c4 {
    public static final Parcelable.Creator<ld7> CREATOR;
    public String H;
    public JSONObject I;
    public int J;
    public boolean L;
    public ea M;
    public uke N;
    public o67 O;
    public h77 P;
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
        g4h.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new gsf((byte) 16);
    }

    public ld7(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ea eaVar, uke ukeVar, o67 o67Var, h77 h77Var) {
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
        this.N = ukeVar;
        this.O = o67Var;
        this.P = h77Var;
        boolean z3 = false;
        if (h77Var != null && h77Var.s) {
            z3 = true;
        }
        this.Q = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld7.b(org.json.JSONObject, int):int");
    }

    public final void d(ArrayList arrayList) {
        ArrayList arrayList2 = this.K;
        arrayList2.clear();
        SparseArray sparseArray = this.R;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            i77 i77Var = (i77) arrayList.get(i);
            arrayList2.add(i77Var);
            sparseArray.put(i77Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof ld7) {
                ld7 ld7Var = (ld7) obj;
                if (this.I != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (ld7Var.I != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != ld7Var.b || this.c != ld7Var.c || this.d != ld7Var.d || this.e != ld7Var.e || this.f != ld7Var.f || this.h != ld7Var.h || this.r != ld7Var.r || this.s != ld7Var.s || this.x != ld7Var.x || this.y != ld7Var.y || this.J != ld7Var.J || !Arrays.equals(this.w, ld7Var.w) || !pg1.d(Long.valueOf(this.n), Long.valueOf(ld7Var.n)) || !pg1.d(this.K, ld7Var.K) || !pg1.d(this.a, ld7Var.a) || (((jSONObject = this.I) != null && (jSONObject2 = ld7Var.I) != null && !t96.a(jSONObject, jSONObject2)) || this.L != ld7Var.L || !pg1.d(this.M, ld7Var.M) || !pg1.d(this.N, ld7Var.N) || !pg1.d(this.O, ld7Var.O) || !a3h.a(this.P, ld7Var.P) || this.Q != ld7Var.Q)) {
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
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 2, this.a, i);
        long j = this.b;
        g6h.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        g6h.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        g6h.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        g6h.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        g6h.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        g6h.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        g6h.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        g6h.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        g6h.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        g6h.j(parcel, 12, this.w);
        int i5 = this.x;
        g6h.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        g6h.q(parcel, 14, 4);
        parcel.writeInt(i6);
        g6h.l(parcel, 15, this.H);
        int i7 = this.J;
        g6h.q(parcel, 16, 4);
        parcel.writeInt(i7);
        g6h.p(parcel, 17, this.K);
        boolean z2 = this.L;
        g6h.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        g6h.k(parcel, 19, this.M, i);
        g6h.k(parcel, 20, this.N, i);
        g6h.k(parcel, 21, this.O, i);
        g6h.k(parcel, 22, this.P, i);
        g6h.s(parcel, r);
    }
}
