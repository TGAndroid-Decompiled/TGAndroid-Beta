package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class b67 extends c4 {
    public static final Parcelable.Creator<b67> CREATOR;
    public String E;
    public JSONObject F;
    public int G;
    public boolean I;
    public da J;
    public unc K;
    public bz6 L;
    public wz6 M;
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
        o5f.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new eud((byte) 16);
    }

    public b67(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, da daVar, unc uncVar, bz6 bz6Var, wz6 wz6Var) {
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
        this.J = daVar;
        this.K = uncVar;
        this.L = bz6Var;
        this.M = wz6Var;
        boolean z3 = false;
        if (wz6Var != null && wz6Var.s) {
            z3 = true;
        }
        this.N = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b67.b(org.json.JSONObject, int):int");
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        SparseArray sparseArray = this.O;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            xz6 xz6Var = (xz6) arrayList.get(i);
            arrayList2.add(xz6Var);
            sparseArray.put(xz6Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof b67) {
                b67 b67Var = (b67) obj;
                if (this.F != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (b67Var.F != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != b67Var.b || this.c != b67Var.c || this.d != b67Var.d || this.e != b67Var.e || this.f != b67Var.f || this.h != b67Var.h || this.r != b67Var.r || this.s != b67Var.s || this.x != b67Var.x || this.y != b67Var.y || this.G != b67Var.G || !Arrays.equals(this.w, b67Var.w) || !bf1.d(Long.valueOf(this.n), Long.valueOf(b67Var.n)) || !bf1.d(this.H, b67Var.H) || !bf1.d(this.a, b67Var.a) || (((jSONObject = this.F) != null && (jSONObject2 = b67Var.F) != null && !q26.a(jSONObject, jSONObject2)) || this.I != b67Var.I || !bf1.d(this.J, b67Var.J) || !bf1.d(this.K, b67Var.K) || !bf1.d(this.L, b67Var.L) || !m4f.a(this.M, b67Var.M) || this.N != b67Var.N)) {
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
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 2, this.a, i);
        long j = this.b;
        r7f.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        r7f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        r7f.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        r7f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        r7f.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        r7f.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        r7f.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        r7f.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        r7f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        r7f.j(parcel, 12, this.w);
        int i5 = this.x;
        r7f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        r7f.q(parcel, 14, 4);
        parcel.writeInt(i6);
        r7f.l(parcel, 15, this.E);
        int i7 = this.G;
        r7f.q(parcel, 16, 4);
        parcel.writeInt(i7);
        r7f.p(parcel, 17, this.H);
        boolean z2 = this.I;
        r7f.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        r7f.k(parcel, 19, this.J, i);
        r7f.k(parcel, 20, this.K, i);
        r7f.k(parcel, 21, this.L, i);
        r7f.k(parcel, 22, this.M, i);
        r7f.s(parcel, r);
    }
}
