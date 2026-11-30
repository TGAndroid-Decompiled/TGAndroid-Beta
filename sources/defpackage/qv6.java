package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class qv6 extends c4 {
    public final MediaInfo a;
    public final kw6 b;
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
    public static final rg6 E = new rg6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<qv6> CREATOR = new opd((byte) 9);

    public qv6(MediaInfo mediaInfo, kw6 kw6Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = kw6Var;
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
        if (!(obj instanceof qv6)) {
            return false;
        }
        qv6 qv6Var = (qv6) obj;
        if (ez5.a(this.n, qv6Var.n) && nze.a(this.a, qv6Var.a) && nze.a(this.b, qv6Var.b) && nze.a(this.c, qv6Var.c) && this.d == qv6Var.d && this.e == qv6Var.e && Arrays.equals(this.f, qv6Var.f) && nze.a(this.r, qv6Var.r) && nze.a(this.s, qv6Var.s) && nze.a(this.w, qv6Var.w) && nze.a(this.x, qv6Var.x) && this.y == qv6Var.y) {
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
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 2, this.a, i);
        u2f.k(parcel, 3, this.b, i);
        u2f.a(parcel, 4, this.c);
        u2f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        u2f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        u2f.j(parcel, 7, this.f);
        u2f.l(parcel, 8, this.h);
        u2f.l(parcel, 9, this.r);
        u2f.l(parcel, 10, this.s);
        u2f.l(parcel, 11, this.w);
        u2f.l(parcel, 12, this.x);
        u2f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        u2f.s(parcel, r);
    }
}
