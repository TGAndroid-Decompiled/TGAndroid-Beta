package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
public final class aa extends c4 {
    public static final Parcelable.Creator<aa> CREATOR = new l3g((byte) 27);
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;
    public final String h;
    public final String n;
    public final String r;
    public final long s;
    public final String w;
    public final r8f x;
    public final JSONObject y;

    public aa(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, long j2, String str9, r8f r8fVar) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = str8;
        this.s = j2;
        this.w = str9;
        this.x = r8fVar;
        if (!TextUtils.isEmpty(str6)) {
            try {
                this.y = new JSONObject(str6);
                return;
            } catch (JSONException e) {
                Locale locale = Locale.ROOT;
                String message = e.getMessage();
                Log.w("AdBreakClipInfo", "Error creating AdBreakClipInfo: " + message);
                this.h = null;
                this.y = new JSONObject();
                return;
            }
        }
        this.y = new JSONObject();
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.a);
            long j = this.c;
            Pattern pattern = gf1.a;
            jSONObject.put("duration", j / 1000.0d);
            long j2 = this.s;
            if (j2 != -1) {
                jSONObject.put("whenSkippable", j2 / 1000.0d);
            }
            String str = this.n;
            if (str != null) {
                jSONObject.put("contentId", str);
            }
            String str2 = this.e;
            if (str2 != null) {
                jSONObject.put("contentType", str2);
            }
            String str3 = this.b;
            if (str3 != null) {
                jSONObject.put("title", str3);
            }
            String str4 = this.d;
            if (str4 != null) {
                jSONObject.put("contentUrl", str4);
            }
            String str5 = this.f;
            if (str5 != null) {
                jSONObject.put("clickThroughUrl", str5);
            }
            JSONObject jSONObject2 = this.y;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
            String str6 = this.r;
            if (str6 != null) {
                jSONObject.put("posterUrl", str6);
            }
            String str7 = this.w;
            if (str7 != null) {
                jSONObject.put("hlsSegmentFormat", str7);
            }
            r8f r8fVar = this.x;
            if (r8fVar != null) {
                jSONObject.put("vastAdsRequest", r8fVar.b());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aa)) {
            return false;
        }
        aa aaVar = (aa) obj;
        if (gf1.d(this.a, aaVar.a) && gf1.d(this.b, aaVar.b) && this.c == aaVar.c && gf1.d(this.d, aaVar.d) && gf1.d(this.e, aaVar.e) && gf1.d(this.f, aaVar.f) && gf1.d(this.h, aaVar.h) && gf1.d(this.n, aaVar.n) && gf1.d(this.r, aaVar.r) && this.s == aaVar.s && gf1.d(this.w, aaVar.w) && gf1.d(this.x, aaVar.x)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Long.valueOf(this.c), this.d, this.e, this.f, this.h, this.n, this.r, Long.valueOf(this.s), this.w, this.x});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        wwh.l(parcel, 5, this.d);
        wwh.l(parcel, 6, this.e);
        wwh.l(parcel, 7, this.f);
        wwh.l(parcel, 8, this.h);
        wwh.l(parcel, 9, this.n);
        wwh.l(parcel, 10, this.r);
        wwh.q(parcel, 11, 8);
        parcel.writeLong(this.s);
        wwh.l(parcel, 12, this.w);
        wwh.k(parcel, 13, this.x, i);
        wwh.s(parcel, r);
    }
}
