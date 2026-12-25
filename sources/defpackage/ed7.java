package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class ed7 extends c4 {
    public static final Parcelable.Creator<ed7> CREATOR;
    public String H;
    public JSONObject I;
    public int J;
    public boolean L;
    public ea M;
    public d0d N;
    public g67 O;
    public z67 P;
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
        rjf.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new q7e((byte) 16);
    }

    public ed7(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ea eaVar, d0d d0dVar, g67 g67Var, z67 z67Var) {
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
        this.N = d0dVar;
        this.O = g67Var;
        this.P = z67Var;
        boolean z3 = false;
        if (z67Var != null && z67Var.s) {
            z3 = true;
        }
        this.Q = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed7.b(org.json.JSONObject, int):int");
    }

    public final void d(ArrayList arrayList) {
        ArrayList arrayList2 = this.K;
        arrayList2.clear();
        SparseArray sparseArray = this.R;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            a77 a77Var = (a77) arrayList.get(i);
            arrayList2.add(a77Var);
            sparseArray.put(a77Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof ed7) {
                ed7 ed7Var = (ed7) obj;
                if (this.I != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (ed7Var.I != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != ed7Var.b || this.c != ed7Var.c || this.d != ed7Var.d || this.e != ed7Var.e || this.f != ed7Var.f || this.h != ed7Var.h || this.r != ed7Var.r || this.s != ed7Var.s || this.x != ed7Var.x || this.y != ed7Var.y || this.J != ed7Var.J || !Arrays.equals(this.w, ed7Var.w) || !tg1.d(Long.valueOf(this.n), Long.valueOf(ed7Var.n)) || !tg1.d(this.K, ed7Var.K) || !tg1.d(this.a, ed7Var.a) || (((jSONObject = this.I) != null && (jSONObject2 = ed7Var.I) != null && !y96.a(jSONObject, jSONObject2)) || this.L != ed7Var.L || !tg1.d(this.M, ed7Var.M) || !tg1.d(this.N, ed7Var.N) || !tg1.d(this.O, ed7Var.O) || !lif.a(this.P, ed7Var.P) || this.Q != ed7Var.Q)) {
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
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 2, this.a, i);
        long j = this.b;
        nlf.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        nlf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        nlf.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        nlf.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        nlf.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        nlf.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        nlf.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        nlf.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        nlf.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        nlf.j(parcel, 12, this.w);
        int i5 = this.x;
        nlf.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        nlf.q(parcel, 14, 4);
        parcel.writeInt(i6);
        nlf.l(parcel, 15, this.H);
        int i7 = this.J;
        nlf.q(parcel, 16, 4);
        parcel.writeInt(i7);
        nlf.p(parcel, 17, this.K);
        boolean z2 = this.L;
        nlf.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        nlf.k(parcel, 19, this.M, i);
        nlf.k(parcel, 20, this.N, i);
        nlf.k(parcel, 21, this.O, i);
        nlf.k(parcel, 22, this.P, i);
        nlf.s(parcel, r);
    }
}
