package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class nw6 extends c4 {
    public final MediaInfo a;
    public final hx6 b;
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
    public static final oh6 E = new oh6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<nw6> CREATOR = new sqd((byte) 9);

    public nw6(MediaInfo mediaInfo, hx6 hx6Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = hx6Var;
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
        if (!(obj instanceof nw6)) {
            return false;
        }
        nw6 nw6Var = (nw6) obj;
        if (b06.a(this.n, nw6Var.n) && s0f.a(this.a, nw6Var.a) && s0f.a(this.b, nw6Var.b) && s0f.a(this.c, nw6Var.c) && this.d == nw6Var.d && this.e == nw6Var.e && Arrays.equals(this.f, nw6Var.f) && s0f.a(this.r, nw6Var.r) && s0f.a(this.s, nw6Var.s) && s0f.a(this.w, nw6Var.w) && s0f.a(this.x, nw6Var.x) && this.y == nw6Var.y) {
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
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 2, this.a, i);
        y3f.k(parcel, 3, this.b, i);
        y3f.a(parcel, 4, this.c);
        y3f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        y3f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        y3f.j(parcel, 7, this.f);
        y3f.l(parcel, 8, this.h);
        y3f.l(parcel, 9, this.r);
        y3f.l(parcel, 10, this.s);
        y3f.l(parcel, 11, this.w);
        y3f.l(parcel, 12, this.x);
        y3f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        y3f.s(parcel, r);
    }
}
