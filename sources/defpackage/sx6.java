package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class sx6 extends c4 {
    public final MediaInfo a;
    public final my6 b;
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
    public static final ui6 E = new ui6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<sx6> CREATOR = new htd((byte) 9);

    public sx6(MediaInfo mediaInfo, my6 my6Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = my6Var;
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
        if (!(obj instanceof sx6)) {
            return false;
        }
        sx6 sx6Var = (sx6) obj;
        if (g16.a(this.n, sx6Var.n) && k3f.a(this.a, sx6Var.a) && k3f.a(this.b, sx6Var.b) && k3f.a(this.c, sx6Var.c) && this.d == sx6Var.d && this.e == sx6Var.e && Arrays.equals(this.f, sx6Var.f) && k3f.a(this.r, sx6Var.r) && k3f.a(this.s, sx6Var.s) && k3f.a(this.w, sx6Var.w) && k3f.a(this.x, sx6Var.x) && this.y == sx6Var.y) {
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
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        q6f.k(parcel, 3, this.b, i);
        q6f.a(parcel, 4, this.c);
        q6f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        q6f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        q6f.j(parcel, 7, this.f);
        q6f.l(parcel, 8, this.h);
        q6f.l(parcel, 9, this.r);
        q6f.l(parcel, 10, this.s);
        q6f.l(parcel, 11, this.w);
        q6f.l(parcel, 12, this.x);
        q6f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        q6f.s(parcel, r);
    }
}
