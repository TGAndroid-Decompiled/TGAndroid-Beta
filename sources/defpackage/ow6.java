package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class ow6 extends c4 {
    public final MediaInfo a;
    public final ix6 b;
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
    public static final ph6 E = new ph6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<ow6> CREATOR = new rqd((byte) 9);

    public ow6(MediaInfo mediaInfo, ix6 ix6Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = ix6Var;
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
        if (!(obj instanceof ow6)) {
            return false;
        }
        ow6 ow6Var = (ow6) obj;
        if (c06.a(this.n, ow6Var.n) && r0f.a(this.a, ow6Var.a) && r0f.a(this.b, ow6Var.b) && r0f.a(this.c, ow6Var.c) && this.d == ow6Var.d && this.e == ow6Var.e && Arrays.equals(this.f, ow6Var.f) && r0f.a(this.r, ow6Var.r) && r0f.a(this.s, ow6Var.s) && r0f.a(this.w, ow6Var.w) && r0f.a(this.x, ow6Var.x) && this.y == ow6Var.y) {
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
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 2, this.a, i);
        x3f.k(parcel, 3, this.b, i);
        x3f.a(parcel, 4, this.c);
        x3f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        x3f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        x3f.j(parcel, 7, this.f);
        x3f.l(parcel, 8, this.h);
        x3f.l(parcel, 9, this.r);
        x3f.l(parcel, 10, this.s);
        x3f.l(parcel, 11, this.w);
        x3f.l(parcel, 12, this.x);
        x3f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        x3f.s(parcel, r);
    }
}
