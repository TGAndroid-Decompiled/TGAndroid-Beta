package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class l57 extends c4 {
    public final MediaInfo a;
    public final c67 b;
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
    public static final jq6 H = new jq6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<l57> CREATOR = new k6e((byte) 9);

    public l57(MediaInfo mediaInfo, c67 c67Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = c67Var;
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
        if (!(obj instanceof l57)) {
            return false;
        }
        l57 l57Var = (l57) obj;
        if (t86.a(this.n, l57Var.n) && ghf.a(this.a, l57Var.a) && ghf.a(this.b, l57Var.b) && ghf.a(this.c, l57Var.c) && this.d == l57Var.d && this.e == l57Var.e && Arrays.equals(this.f, l57Var.f) && ghf.a(this.r, l57Var.r) && ghf.a(this.s, l57Var.s) && ghf.a(this.w, l57Var.w) && ghf.a(this.x, l57Var.x) && this.y == l57Var.y) {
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
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 2, this.a, i);
        hkf.k(parcel, 3, this.b, i);
        hkf.a(parcel, 4, this.c);
        hkf.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        hkf.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        hkf.j(parcel, 7, this.f);
        hkf.l(parcel, 8, this.h);
        hkf.l(parcel, 9, this.r);
        hkf.l(parcel, 10, this.s);
        hkf.l(parcel, 11, this.w);
        hkf.l(parcel, 12, this.x);
        hkf.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        hkf.s(parcel, r);
    }
}
