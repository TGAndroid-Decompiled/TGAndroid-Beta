package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class hx6 extends c4 {
    public final MediaInfo a;
    public final ay6 b;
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
    public static final ji6 E = new ji6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<hx6> CREATOR = new srd((byte) 9);

    public hx6(MediaInfo mediaInfo, ay6 ay6Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = ay6Var;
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
        if (!(obj instanceof hx6)) {
            return false;
        }
        hx6 hx6Var = (hx6) obj;
        if (w06.a(this.n, hx6Var.n) && q1f.a(this.a, hx6Var.a) && q1f.a(this.b, hx6Var.b) && q1f.a(this.c, hx6Var.c) && this.d == hx6Var.d && this.e == hx6Var.e && Arrays.equals(this.f, hx6Var.f) && q1f.a(this.r, hx6Var.r) && q1f.a(this.s, hx6Var.s) && q1f.a(this.w, hx6Var.w) && q1f.a(this.x, hx6Var.x) && this.y == hx6Var.y) {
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
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 2, this.a, i);
        w4f.k(parcel, 3, this.b, i);
        w4f.a(parcel, 4, this.c);
        w4f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        w4f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        w4f.j(parcel, 7, this.f);
        w4f.l(parcel, 8, this.h);
        w4f.l(parcel, 9, this.r);
        w4f.l(parcel, 10, this.s);
        w4f.l(parcel, 11, this.w);
        w4f.l(parcel, 12, this.x);
        w4f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        w4f.s(parcel, r);
    }
}
