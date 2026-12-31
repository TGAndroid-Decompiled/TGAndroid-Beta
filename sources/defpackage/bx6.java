package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class bx6 extends e4 {
    public final MediaInfo a;
    public final ux6 b;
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
    public static final ii6 H = new ii6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<bx6> CREATOR = new xtg((byte) 9);

    public bx6(MediaInfo mediaInfo, ux6 ux6Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = ux6Var;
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
        if (!(obj instanceof bx6)) {
            return false;
        }
        bx6 bx6Var = (bx6) obj;
        if (m06.a(this.n, bx6Var.n) && t5i.a(this.a, bx6Var.a) && t5i.a(this.b, bx6Var.b) && t5i.a(this.c, bx6Var.c) && this.d == bx6Var.d && this.e == bx6Var.e && Arrays.equals(this.f, bx6Var.f) && t5i.a(this.r, bx6Var.r) && t5i.a(this.s, bx6Var.s) && t5i.a(this.w, bx6Var.w) && t5i.a(this.x, bx6Var.x) && this.y == bx6Var.y) {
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
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 2, this.a, i);
        o8i.k(parcel, 3, this.b, i);
        o8i.a(parcel, 4, this.c);
        o8i.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        o8i.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        o8i.j(parcel, 7, this.f);
        o8i.l(parcel, 8, this.h);
        o8i.l(parcel, 9, this.r);
        o8i.l(parcel, 10, this.s);
        o8i.l(parcel, 11, this.w);
        o8i.l(parcel, 12, this.x);
        o8i.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        o8i.s(parcel, r);
    }
}
