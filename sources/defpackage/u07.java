package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class u07 extends c4 {
    public final MediaInfo a;
    public final n17 b;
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
    public static final ql6 E = new ql6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<u07> CREATOR = new nzd((byte) 9);

    public u07(MediaInfo mediaInfo, n17 n17Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = n17Var;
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
        if (!(obj instanceof u07)) {
            return false;
        }
        u07 u07Var = (u07) obj;
        if (a46.a(this.n, u07Var.n) && o9f.a(this.a, u07Var.a) && o9f.a(this.b, u07Var.b) && o9f.a(this.c, u07Var.c) && this.d == u07Var.d && this.e == u07Var.e && Arrays.equals(this.f, u07Var.f) && o9f.a(this.r, u07Var.r) && o9f.a(this.s, u07Var.s) && o9f.a(this.w, u07Var.w) && o9f.a(this.x, u07Var.x) && this.y == u07Var.y) {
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
        int r = ucf.r(parcel, 20293);
        ucf.k(parcel, 2, this.a, i);
        ucf.k(parcel, 3, this.b, i);
        ucf.a(parcel, 4, this.c);
        ucf.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        ucf.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        ucf.j(parcel, 7, this.f);
        ucf.l(parcel, 8, this.h);
        ucf.l(parcel, 9, this.r);
        ucf.l(parcel, 10, this.s);
        ucf.l(parcel, 11, this.w);
        ucf.l(parcel, 12, this.x);
        ucf.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        ucf.s(parcel, r);
    }
}
