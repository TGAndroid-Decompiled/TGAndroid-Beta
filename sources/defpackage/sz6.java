package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class sz6 extends c4 {
    public final MediaInfo a;
    public final l07 b;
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
    public static final el6 E = new el6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<sz6> CREATOR = new dwd((byte) 9);

    public sz6(MediaInfo mediaInfo, l07 l07Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = l07Var;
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
        if (p36.a(this.n, sz6Var.n) && l6f.a(this.a, sz6Var.a) && l6f.a(this.b, sz6Var.b) && l6f.a(this.c, sz6Var.c) && this.d == sz6Var.d && this.e == sz6Var.e && Arrays.equals(this.f, sz6Var.f) && l6f.a(this.r, sz6Var.r) && l6f.a(this.s, sz6Var.s) && l6f.a(this.w, sz6Var.w) && l6f.a(this.x, sz6Var.x) && this.y == sz6Var.y) {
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
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 2, this.a, i);
        q9f.k(parcel, 3, this.b, i);
        q9f.a(parcel, 4, this.c);
        q9f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        q9f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        q9f.j(parcel, 7, this.f);
        q9f.l(parcel, 8, this.h);
        q9f.l(parcel, 9, this.r);
        q9f.l(parcel, 10, this.s);
        q9f.l(parcel, 11, this.w);
        q9f.l(parcel, 12, this.x);
        q9f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        q9f.s(parcel, r);
    }
}
