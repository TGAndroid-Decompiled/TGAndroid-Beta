package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class ou6 extends c4 {
    public final MediaInfo a;
    public final hv6 b;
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
    public static final mf6 E = new mf6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<ou6> CREATOR = new wnd((byte) 9);

    public ou6(MediaInfo mediaInfo, hv6 hv6Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = hv6Var;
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
        if (!(obj instanceof ou6)) {
            return false;
        }
        ou6 ou6Var = (ou6) obj;
        if (by5.a(this.n, ou6Var.n) && txe.a(this.a, ou6Var.a) && txe.a(this.b, ou6Var.b) && txe.a(this.c, ou6Var.c) && this.d == ou6Var.d && this.e == ou6Var.e && Arrays.equals(this.f, ou6Var.f) && txe.a(this.r, ou6Var.r) && txe.a(this.s, ou6Var.s) && txe.a(this.w, ou6Var.w) && txe.a(this.x, ou6Var.x) && this.y == ou6Var.y) {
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
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 2, this.a, i);
        a1f.k(parcel, 3, this.b, i);
        a1f.a(parcel, 4, this.c);
        a1f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        a1f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        a1f.j(parcel, 7, this.f);
        a1f.l(parcel, 8, this.h);
        a1f.l(parcel, 9, this.r);
        a1f.l(parcel, 10, this.s);
        a1f.l(parcel, 11, this.w);
        a1f.l(parcel, 12, this.x);
        a1f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        a1f.s(parcel, r);
    }
}
