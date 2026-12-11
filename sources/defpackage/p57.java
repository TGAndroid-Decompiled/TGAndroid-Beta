package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class p57 extends c4 {
    public static final Parcelable.Creator<p57> CREATOR;
    public String E;
    public JSONObject F;
    public int G;
    public boolean I;
    public da J;
    public knc K;
    public py6 L;
    public kz6 M;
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
        f5f.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new ytd((byte) 16);
    }

    public p57(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, da daVar, knc kncVar, py6 py6Var, kz6 kz6Var) {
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
        this.K = kncVar;
        this.L = py6Var;
        this.M = kz6Var;
        boolean z3 = false;
        if (kz6Var != null && kz6Var.s) {
            z3 = true;
        }
        this.N = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p57.b(org.json.JSONObject, int):int");
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        SparseArray sparseArray = this.O;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            lz6 lz6Var = (lz6) arrayList.get(i);
            arrayList2.add(lz6Var);
            sparseArray.put(lz6Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof p57) {
                p57 p57Var = (p57) obj;
                if (this.F != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (p57Var.F != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != p57Var.b || this.c != p57Var.c || this.d != p57Var.d || this.e != p57Var.e || this.f != p57Var.f || this.h != p57Var.h || this.r != p57Var.r || this.s != p57Var.s || this.x != p57Var.x || this.y != p57Var.y || this.G != p57Var.G || !Arrays.equals(this.w, p57Var.w) || !af1.d(Long.valueOf(this.n), Long.valueOf(p57Var.n)) || !af1.d(this.H, p57Var.H) || !af1.d(this.a, p57Var.a) || (((jSONObject = this.F) != null && (jSONObject2 = p57Var.F) != null && !o26.a(jSONObject, jSONObject2)) || this.I != p57Var.I || !af1.d(this.J, p57Var.J) || !af1.d(this.K, p57Var.K) || !af1.d(this.L, p57Var.L) || !d4f.a(this.M, p57Var.M) || this.N != p57Var.N)) {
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
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 2, this.a, i);
        long j = this.b;
        i7f.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        i7f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        i7f.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        i7f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        i7f.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        i7f.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        i7f.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        i7f.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        i7f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        i7f.j(parcel, 12, this.w);
        int i5 = this.x;
        i7f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        i7f.q(parcel, 14, 4);
        parcel.writeInt(i6);
        i7f.l(parcel, 15, this.E);
        int i7 = this.G;
        i7f.q(parcel, 16, 4);
        parcel.writeInt(i7);
        i7f.p(parcel, 17, this.H);
        boolean z2 = this.I;
        i7f.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        i7f.k(parcel, 19, this.J, i);
        i7f.k(parcel, 20, this.K, i);
        i7f.k(parcel, 21, this.L, i);
        i7f.k(parcel, 22, this.M, i);
        i7f.s(parcel, r);
    }
}
