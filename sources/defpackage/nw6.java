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
    public static final Parcelable.Creator<nw6> CREATOR = new oqd((byte) 9);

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
        if (b06.a(this.n, nw6Var.n) && o0f.a(this.a, nw6Var.a) && o0f.a(this.b, nw6Var.b) && o0f.a(this.c, nw6Var.c) && this.d == nw6Var.d && this.e == nw6Var.e && Arrays.equals(this.f, nw6Var.f) && o0f.a(this.r, nw6Var.r) && o0f.a(this.s, nw6Var.s) && o0f.a(this.w, nw6Var.w) && o0f.a(this.x, nw6Var.x) && this.y == nw6Var.y) {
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
        int r = u3f.r(parcel, 20293);
        u3f.k(parcel, 2, this.a, i);
        u3f.k(parcel, 3, this.b, i);
        u3f.a(parcel, 4, this.c);
        u3f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        u3f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        u3f.j(parcel, 7, this.f);
        u3f.l(parcel, 8, this.h);
        u3f.l(parcel, 9, this.r);
        u3f.l(parcel, 10, this.s);
        u3f.l(parcel, 11, this.w);
        u3f.l(parcel, 12, this.x);
        u3f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        u3f.s(parcel, r);
    }
}
