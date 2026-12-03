package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class gx6 extends c4 {
    public final MediaInfo a;
    public final zx6 b;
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
    public static final ii6 E = new ii6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<gx6> CREATOR = new rrd((byte) 9);

    public gx6(MediaInfo mediaInfo, zx6 zx6Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = zx6Var;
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
        if (!(obj instanceof gx6)) {
            return false;
        }
        gx6 gx6Var = (gx6) obj;
        if (v06.a(this.n, gx6Var.n) && p1f.a(this.a, gx6Var.a) && p1f.a(this.b, gx6Var.b) && p1f.a(this.c, gx6Var.c) && this.d == gx6Var.d && this.e == gx6Var.e && Arrays.equals(this.f, gx6Var.f) && p1f.a(this.r, gx6Var.r) && p1f.a(this.s, gx6Var.s) && p1f.a(this.w, gx6Var.w) && p1f.a(this.x, gx6Var.x) && this.y == gx6Var.y) {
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
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 2, this.a, i);
        v4f.k(parcel, 3, this.b, i);
        v4f.a(parcel, 4, this.c);
        v4f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        v4f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        v4f.j(parcel, 7, this.f);
        v4f.l(parcel, 8, this.h);
        v4f.l(parcel, 9, this.r);
        v4f.l(parcel, 10, this.s);
        v4f.l(parcel, 11, this.w);
        v4f.l(parcel, 12, this.x);
        v4f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        v4f.s(parcel, r);
    }
}
