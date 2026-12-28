package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class ba extends c4 {
    public static final Parcelable.Creator<ba> CREATOR = new sbg((byte) 19);
    public final long a;
    public final String b;
    public final long c;
    public final boolean d;
    public final String[] e;
    public final boolean f;
    public final boolean h;

    public ba(long j, String str, long j2, boolean z, String[] strArr, boolean z2, boolean z3) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = z;
        this.e = strArr;
        this.f = z2;
        this.h = z3;
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.b);
            long j = this.a;
            Pattern pattern = gf1.a;
            jSONObject.put("position", j / 1000.0d);
            jSONObject.put("isWatched", this.d);
            jSONObject.put("isEmbedded", this.f);
            jSONObject.put("duration", this.c / 1000.0d);
            jSONObject.put("expanded", this.h);
            String[] strArr = this.e;
            if (strArr != null) {
                JSONArray jSONArray = new JSONArray();
                for (String str : strArr) {
                    jSONArray.put(str);
                }
                jSONObject.put("breakClipIds", jSONArray);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ba)) {
            return false;
        }
        ba baVar = (ba) obj;
        if (gf1.d(this.b, baVar.b) && this.a == baVar.a && this.c == baVar.c && this.d == baVar.d && Arrays.equals(this.e, baVar.e) && this.f == baVar.f && this.h == baVar.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        wwh.l(parcel, 3, this.b);
        wwh.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        wwh.m(parcel, 6, this.e);
        wwh.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        wwh.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        wwh.s(parcel, r);
    }
}
