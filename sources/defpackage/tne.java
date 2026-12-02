package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class tne extends c4 {
    public static final Parcelable.Creator<tne> CREATOR = new zse((byte) 4);
    public final boolean a;
    public final yle b;

    public tne(boolean z, yle yleVar) {
        this.a = z;
        this.b = yleVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            yle yleVar = this.b;
            if (yleVar == null) {
                p = null;
            } else {
                p = yleVar.p();
            }
            if (p != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("first", Base64.encodeToString(Arrays.copyOf(p, 32), 11));
                if (p.length == 64) {
                    jSONObject2.put("second", Base64.encodeToString(Arrays.copyOfRange(p, 32, 64), 11));
                }
                jSONObject.put("results", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException e) {
            rkc.f("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tne) {
            tne tneVar = (tne) obj;
            if (this.a == tneVar.a && q1f.a(this.b, tneVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    public final String toString() {
        return jg4.y("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        yle yleVar = this.b;
        if (yleVar == null) {
            p = null;
        } else {
            p = yleVar.p();
        }
        w4f.c(parcel, 2, p);
        w4f.s(parcel, r);
    }
}
