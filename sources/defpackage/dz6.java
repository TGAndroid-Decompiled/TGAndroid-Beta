package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class dz6 extends c4 {
    public final MediaInfo a;
    public final wz6 b;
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
    public static final ek6 E = new ek6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<dz6> CREATOR = new eud((byte) 9);

    public dz6(MediaInfo mediaInfo, wz6 wz6Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = wz6Var;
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
        if (!(obj instanceof dz6)) {
            return false;
        }
        dz6 dz6Var = (dz6) obj;
        if (q26.a(this.n, dz6Var.n) && m4f.a(this.a, dz6Var.a) && m4f.a(this.b, dz6Var.b) && m4f.a(this.c, dz6Var.c) && this.d == dz6Var.d && this.e == dz6Var.e && Arrays.equals(this.f, dz6Var.f) && m4f.a(this.r, dz6Var.r) && m4f.a(this.s, dz6Var.s) && m4f.a(this.w, dz6Var.w) && m4f.a(this.x, dz6Var.x) && this.y == dz6Var.y) {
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
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 2, this.a, i);
        r7f.k(parcel, 3, this.b, i);
        r7f.a(parcel, 4, this.c);
        r7f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        r7f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        r7f.j(parcel, 7, this.f);
        r7f.l(parcel, 8, this.h);
        r7f.l(parcel, 9, this.r);
        r7f.l(parcel, 10, this.s);
        r7f.l(parcel, 11, this.w);
        r7f.l(parcel, 12, this.x);
        r7f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        r7f.s(parcel, r);
    }
}
