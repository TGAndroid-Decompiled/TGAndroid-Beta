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
        if (a46.a(this.n, u07Var.n) && p9f.a(this.a, u07Var.a) && p9f.a(this.b, u07Var.b) && p9f.a(this.c, u07Var.c) && this.d == u07Var.d && this.e == u07Var.e && Arrays.equals(this.f, u07Var.f) && p9f.a(this.r, u07Var.r) && p9f.a(this.s, u07Var.s) && p9f.a(this.w, u07Var.w) && p9f.a(this.x, u07Var.x) && this.y == u07Var.y) {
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
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 2, this.a, i);
        vcf.k(parcel, 3, this.b, i);
        vcf.a(parcel, 4, this.c);
        vcf.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        vcf.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        vcf.j(parcel, 7, this.f);
        vcf.l(parcel, 8, this.h);
        vcf.l(parcel, 9, this.r);
        vcf.l(parcel, 10, this.s);
        vcf.l(parcel, 11, this.w);
        vcf.l(parcel, 12, this.x);
        vcf.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        vcf.s(parcel, r);
    }
}
