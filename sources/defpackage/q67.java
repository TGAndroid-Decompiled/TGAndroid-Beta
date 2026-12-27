package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class q67 extends c4 {
    public final MediaInfo a;
    public final h77 b;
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
    public static final lr6 H = new lr6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<q67> CREATOR = new gsf((byte) 9);

    public q67(MediaInfo mediaInfo, h77 h77Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = h77Var;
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
        if (!(obj instanceof q67)) {
            return false;
        }
        q67 q67Var = (q67) obj;
        if (t96.a(this.n, q67Var.n) && a3h.a(this.a, q67Var.a) && a3h.a(this.b, q67Var.b) && a3h.a(this.c, q67Var.c) && this.d == q67Var.d && this.e == q67Var.e && Arrays.equals(this.f, q67Var.f) && a3h.a(this.r, q67Var.r) && a3h.a(this.s, q67Var.s) && a3h.a(this.w, q67Var.w) && a3h.a(this.x, q67Var.x) && this.y == q67Var.y) {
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
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 2, this.a, i);
        g6h.k(parcel, 3, this.b, i);
        g6h.a(parcel, 4, this.c);
        g6h.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        g6h.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        g6h.j(parcel, 7, this.f);
        g6h.l(parcel, 8, this.h);
        g6h.l(parcel, 9, this.r);
        g6h.l(parcel, 10, this.s);
        g6h.l(parcel, 11, this.w);
        g6h.l(parcel, 12, this.x);
        g6h.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        g6h.s(parcel, r);
    }
}
