package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class qz6 extends c4 {
    public final MediaInfo a;
    public final j07 b;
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
    public static final cl6 E = new cl6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<qz6> CREATOR = new bwd((byte) 9);

    public qz6(MediaInfo mediaInfo, j07 j07Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = j07Var;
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
        if (!(obj instanceof qz6)) {
            return false;
        }
        qz6 qz6Var = (qz6) obj;
        if (n36.a(this.n, qz6Var.n) && j6f.a(this.a, qz6Var.a) && j6f.a(this.b, qz6Var.b) && j6f.a(this.c, qz6Var.c) && this.d == qz6Var.d && this.e == qz6Var.e && Arrays.equals(this.f, qz6Var.f) && j6f.a(this.r, qz6Var.r) && j6f.a(this.s, qz6Var.s) && j6f.a(this.w, qz6Var.w) && j6f.a(this.x, qz6Var.x) && this.y == qz6Var.y) {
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
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 2, this.a, i);
        o9f.k(parcel, 3, this.b, i);
        o9f.a(parcel, 4, this.c);
        o9f.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        o9f.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        o9f.j(parcel, 7, this.f);
        o9f.l(parcel, 8, this.h);
        o9f.l(parcel, 9, this.r);
        o9f.l(parcel, 10, this.s);
        o9f.l(parcel, 11, this.w);
        o9f.l(parcel, 12, this.x);
        o9f.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        o9f.s(parcel, r);
    }
}
