package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class iv6 extends c4 {
    public final MediaInfo a;
    public final bw6 b;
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
    public static final hg6 E = new hg6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<iv6> CREATOR = new iod((byte) 9);

    public iv6(MediaInfo mediaInfo, bw6 bw6Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = bw6Var;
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
        if (!(obj instanceof iv6)) {
            return false;
        }
        iv6 iv6Var = (iv6) obj;
        if (wy5.a(this.n, iv6Var.n) && fye.a(this.a, iv6Var.a) && fye.a(this.b, iv6Var.b) && fye.a(this.c, iv6Var.c) && this.d == iv6Var.d && this.e == iv6Var.e && Arrays.equals(this.f, iv6Var.f) && fye.a(this.r, iv6Var.r) && fye.a(this.s, iv6Var.s) && fye.a(this.w, iv6Var.w) && fye.a(this.x, iv6Var.x) && this.y == iv6Var.y) {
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
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 2, this.a, i);
        m1f.k(parcel, 3, this.b, i);
        m1f.a(parcel, 4, this.c);
        m1f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        m1f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        m1f.j(parcel, 7, this.f);
        m1f.l(parcel, 8, this.h);
        m1f.l(parcel, 9, this.r);
        m1f.l(parcel, 10, this.s);
        m1f.l(parcel, 11, this.w);
        m1f.l(parcel, 12, this.x);
        m1f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        m1f.s(parcel, r);
    }
}
