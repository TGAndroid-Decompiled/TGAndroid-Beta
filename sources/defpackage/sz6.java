package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class sz6 extends c4 {
    public final MediaInfo a;
    public final k07 b;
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
    public static final el6 H = new el6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<sz6> CREATOR = new oig((byte) 9);

    public sz6(MediaInfo mediaInfo, k07 k07Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = k07Var;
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
        if (!(obj instanceof sz6)) {
            return false;
        }
        sz6 sz6Var = (sz6) obj;
        if (w36.a(this.n, sz6Var.n) && tth.a(this.a, sz6Var.a) && tth.a(this.b, sz6Var.b) && tth.a(this.c, sz6Var.c) && this.d == sz6Var.d && this.e == sz6Var.e && Arrays.equals(this.f, sz6Var.f) && tth.a(this.r, sz6Var.r) && tth.a(this.s, sz6Var.s) && tth.a(this.w, sz6Var.w) && tth.a(this.x, sz6Var.x) && this.y == sz6Var.y) {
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
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 2, this.a, i);
        wwh.k(parcel, 3, this.b, i);
        wwh.a(parcel, 4, this.c);
        wwh.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        wwh.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        wwh.j(parcel, 7, this.f);
        wwh.l(parcel, 8, this.h);
        wwh.l(parcel, 9, this.r);
        wwh.l(parcel, 10, this.s);
        wwh.l(parcel, 11, this.w);
        wwh.l(parcel, 12, this.x);
        wwh.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        wwh.s(parcel, r);
    }
}
