package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class mz6 extends c4 {
    public final MediaInfo a;
    public final f07 b;
    public final Boolean c;
    public final long d;
    public final double e;
    public final long[] f;
    public String h;
    public final JSONObject n;
    public final String r;
    public final String s;
    public final String w;
    public final String x;
    public final long y;
    public static final zk6 E = new zk6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<mz6> CREATOR = new pvd((byte) 9);

    public mz6(MediaInfo mediaInfo, f07 f07Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = f07Var;
        this.c = bool;
        this.d = j;
        this.e = d;
        this.f = jArr;
        this.n = jSONObject;
        this.r = str;
        this.s = str2;
        this.w = str3;
        this.x = str4;
        this.y = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mz6)) {
            return false;
        }
        mz6 mz6Var = (mz6) obj;
        if (k36.a(this.n, mz6Var.n) && x5f.a(this.a, mz6Var.a) && x5f.a(this.b, mz6Var.b) && x5f.a(this.c, mz6Var.c) && this.d == mz6Var.d && this.e == mz6Var.e && Arrays.equals(this.f, mz6Var.f) && x5f.a(this.r, mz6Var.r) && x5f.a(this.s, mz6Var.s) && x5f.a(this.w, mz6Var.w) && x5f.a(this.x, mz6Var.x) && this.y == mz6Var.y) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Long.valueOf(this.d), Double.valueOf(this.e), this.f, String.valueOf(this.n), this.r, this.s, this.w, this.x, Long.valueOf(this.y)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String jSONObject;
        JSONObject jSONObject2 = this.n;
        if (jSONObject2 == null) {
            jSONObject = null;
        } else {
            jSONObject = jSONObject2.toString();
        }
        this.h = jSONObject;
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 2, this.a, i);
        c9f.k(parcel, 3, this.b, i);
        c9f.a(parcel, 4, this.c);
        c9f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        c9f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        c9f.j(parcel, 7, this.f);
        c9f.l(parcel, 8, this.h);
        c9f.l(parcel, 9, this.r);
        c9f.l(parcel, 10, this.s);
        c9f.l(parcel, 11, this.w);
        c9f.l(parcel, 12, this.x);
        c9f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        c9f.s(parcel, r);
    }
}
