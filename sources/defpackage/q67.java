package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class q67 extends c4 {
    public static final Parcelable.Creator<q67> CREATOR;
    public String E;
    public JSONObject F;
    public int G;
    public boolean I;
    public ea J;
    public opc K;
    public qz6 L;
    public l07 M;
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
        n7f.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new dwd((byte) 16);
    }

    public q67(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ea eaVar, opc opcVar, qz6 qz6Var, l07 l07Var) {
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
        this.K = opcVar;
        this.L = qz6Var;
        this.M = l07Var;
        boolean z3 = false;
        if (l07Var != null && l07Var.s) {
            z3 = true;
        }
        this.N = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q67.b(org.json.JSONObject, int):int");
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        SparseArray sparseArray = this.O;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            m07 m07Var = (m07) arrayList.get(i);
            arrayList2.add(m07Var);
            sparseArray.put(m07Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof q67) {
                q67 q67Var = (q67) obj;
                if (this.F != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (q67Var.F != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != q67Var.b || this.c != q67Var.c || this.d != q67Var.d || this.e != q67Var.e || this.f != q67Var.f || this.h != q67Var.h || this.r != q67Var.r || this.s != q67Var.s || this.x != q67Var.x || this.y != q67Var.y || this.G != q67Var.G || !Arrays.equals(this.w, q67Var.w) || !ef1.d(Long.valueOf(this.n), Long.valueOf(q67Var.n)) || !ef1.d(this.H, q67Var.H) || !ef1.d(this.a, q67Var.a) || (((jSONObject = this.F) != null && (jSONObject2 = q67Var.F) != null && !p36.a(jSONObject, jSONObject2)) || this.I != q67Var.I || !ef1.d(this.J, q67Var.J) || !ef1.d(this.K, q67Var.K) || !ef1.d(this.L, q67Var.L) || !l6f.a(this.M, q67Var.M) || this.N != q67Var.N)) {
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
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 2, this.a, i);
        long j = this.b;
        q9f.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        q9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        q9f.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        q9f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        q9f.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        q9f.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        q9f.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        q9f.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        q9f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        q9f.j(parcel, 12, this.w);
        int i5 = this.x;
        q9f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        q9f.q(parcel, 14, 4);
        parcel.writeInt(i6);
        q9f.l(parcel, 15, this.E);
        int i7 = this.G;
        q9f.q(parcel, 16, 4);
        parcel.writeInt(i7);
        q9f.p(parcel, 17, this.H);
        boolean z2 = this.I;
        q9f.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        q9f.k(parcel, 19, this.J, i);
        q9f.k(parcel, 20, this.K, i);
        q9f.k(parcel, 21, this.L, i);
        q9f.k(parcel, 22, this.M, i);
        q9f.s(parcel, r);
    }
}
