package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class pz6 extends c4 {
    public final MediaInfo a;
    public final i07 b;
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
    public static final bl6 E = new bl6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<pz6> CREATOR = new zvd((byte) 9);

    public pz6(MediaInfo mediaInfo, i07 i07Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = i07Var;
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
        if (!(obj instanceof pz6)) {
            return false;
        }
        pz6 pz6Var = (pz6) obj;
        if (m36.a(this.n, pz6Var.n) && h6f.a(this.a, pz6Var.a) && h6f.a(this.b, pz6Var.b) && h6f.a(this.c, pz6Var.c) && this.d == pz6Var.d && this.e == pz6Var.e && Arrays.equals(this.f, pz6Var.f) && h6f.a(this.r, pz6Var.r) && h6f.a(this.s, pz6Var.s) && h6f.a(this.w, pz6Var.w) && h6f.a(this.x, pz6Var.x) && this.y == pz6Var.y) {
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
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 2, this.a, i);
        m9f.k(parcel, 3, this.b, i);
        m9f.a(parcel, 4, this.c);
        m9f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        m9f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        m9f.j(parcel, 7, this.f);
        m9f.l(parcel, 8, this.h);
        m9f.l(parcel, 9, this.r);
        m9f.l(parcel, 10, this.s);
        m9f.l(parcel, 11, this.w);
        m9f.l(parcel, 12, this.x);
        m9f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        m9f.s(parcel, r);
    }
}
