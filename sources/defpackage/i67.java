package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;
public final class i67 extends c4 {
    public final MediaInfo a;
    public final z67 b;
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
    public static final pr6 H = new pr6("MediaLoadRequestData", null);
    public static final Parcelable.Creator<i67> CREATOR = new q7e((byte) 9);

    public i67(MediaInfo mediaInfo, z67 z67Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = z67Var;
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
        if (!(obj instanceof i67)) {
            return false;
        }
        i67 i67Var = (i67) obj;
        if (y96.a(this.n, i67Var.n) && lif.a(this.a, i67Var.a) && lif.a(this.b, i67Var.b) && lif.a(this.c, i67Var.c) && this.d == i67Var.d && this.e == i67Var.e && Arrays.equals(this.f, i67Var.f) && lif.a(this.r, i67Var.r) && lif.a(this.s, i67Var.s) && lif.a(this.w, i67Var.w) && lif.a(this.x, i67Var.x) && this.y == i67Var.y) {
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
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 2, this.a, i);
        nlf.k(parcel, 3, this.b, i);
        nlf.a(parcel, 4, this.c);
        nlf.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        nlf.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        nlf.j(parcel, 7, this.f);
        nlf.l(parcel, 8, this.h);
        nlf.l(parcel, 9, this.r);
        nlf.l(parcel, 10, this.s);
        nlf.l(parcel, 11, this.w);
        nlf.l(parcel, 12, this.x);
        nlf.q(parcel, 13, 8);
        parcel.writeLong(this.y);
        nlf.s(parcel, r);
    }
}
