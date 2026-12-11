package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class ry6 extends c4 {
    public final MediaInfo a;
    public final kz6 b;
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
    public static final dk6 E = new dk6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<ry6> CREATOR = new ytd((byte) 9);

    public ry6(MediaInfo mediaInfo, kz6 kz6Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = kz6Var;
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
        if (!(obj instanceof ry6)) {
            return false;
        }
        ry6 ry6Var = (ry6) obj;
        if (o26.a(this.n, ry6Var.n) && d4f.a(this.a, ry6Var.a) && d4f.a(this.b, ry6Var.b) && d4f.a(this.c, ry6Var.c) && this.d == ry6Var.d && this.e == ry6Var.e && Arrays.equals(this.f, ry6Var.f) && d4f.a(this.r, ry6Var.r) && d4f.a(this.s, ry6Var.s) && d4f.a(this.w, ry6Var.w) && d4f.a(this.x, ry6Var.x) && this.y == ry6Var.y) {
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
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 2, this.a, i);
        i7f.k(parcel, 3, this.b, i);
        i7f.a(parcel, 4, this.c);
        i7f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        i7f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        i7f.j(parcel, 7, this.f);
        i7f.l(parcel, 8, this.h);
        i7f.l(parcel, 9, this.r);
        i7f.l(parcel, 10, this.s);
        i7f.l(parcel, 11, this.w);
        i7f.l(parcel, 12, this.x);
        i7f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        i7f.s(parcel, r);
    }
}
