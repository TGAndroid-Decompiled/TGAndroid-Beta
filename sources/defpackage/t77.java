package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class t77 extends c4 {
    public static final Parcelable.Creator<t77> CREATOR;
    public String E;
    public JSONObject F;
    public int G;
    public boolean I;
    public ea J;
    public tsc K;
    public s07 L;
    public n17 M;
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
        saf.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new nzd((byte) 16);
    }

    public t77(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ea eaVar, tsc tscVar, s07 s07Var, n17 n17Var) {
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
            d(arrayList);
        }
        this.I = z2;
        this.J = eaVar;
        this.K = tscVar;
        this.L = s07Var;
        this.M = n17Var;
        boolean z3 = false;
        if (n17Var != null && n17Var.s) {
            z3 = true;
        }
        this.N = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t77.b(org.json.JSONObject, int):int");
    }

    public final void d(ArrayList arrayList) {
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        SparseArray sparseArray = this.O;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            o17 o17Var = (o17) arrayList.get(i);
            arrayList2.add(o17Var);
            sparseArray.put(o17Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof t77) {
                t77 t77Var = (t77) obj;
                if (this.F != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (t77Var.F != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != t77Var.b || this.c != t77Var.c || this.d != t77Var.d || this.e != t77Var.e || this.f != t77Var.f || this.h != t77Var.h || this.r != t77Var.r || this.s != t77Var.s || this.x != t77Var.x || this.y != t77Var.y || this.G != t77Var.G || !Arrays.equals(this.w, t77Var.w) || !af1.d(Long.valueOf(this.n), Long.valueOf(t77Var.n)) || !af1.d(this.H, t77Var.H) || !af1.d(this.a, t77Var.a) || (((jSONObject = this.F) != null && (jSONObject2 = t77Var.F) != null && !a46.a(jSONObject, jSONObject2)) || this.I != t77Var.I || !af1.d(this.J, t77Var.J) || !af1.d(this.K, t77Var.K) || !af1.d(this.L, t77Var.L) || !p9f.a(this.M, t77Var.M) || this.N != t77Var.N)) {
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
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 2, this.a, i);
        long j = this.b;
        vcf.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        vcf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        vcf.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        vcf.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        vcf.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        vcf.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        vcf.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        vcf.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        vcf.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        vcf.j(parcel, 12, this.w);
        int i5 = this.x;
        vcf.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        vcf.q(parcel, 14, 4);
        parcel.writeInt(i6);
        vcf.l(parcel, 15, this.E);
        int i7 = this.G;
        vcf.q(parcel, 16, 4);
        parcel.writeInt(i7);
        vcf.p(parcel, 17, this.H);
        boolean z2 = this.I;
        vcf.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        vcf.k(parcel, 19, this.J, i);
        vcf.k(parcel, 20, this.K, i);
        vcf.k(parcel, 21, this.L, i);
        vcf.k(parcel, 22, this.M, i);
        vcf.s(parcel, r);
    }
}
