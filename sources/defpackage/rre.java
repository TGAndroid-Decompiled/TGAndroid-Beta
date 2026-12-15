package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class rre extends c4 {
    public static final Parcelable.Creator<rre> CREATOR = new xwe((byte) 4);
    public final boolean a;
    public final wpe b;

    public rre(boolean z, wpe wpeVar) {
        this.a = z;
        this.b = wpeVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            wpe wpeVar = this.b;
            if (wpeVar == null) {
                p = null;
            } else {
                p = wpeVar.p();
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
            gfc.h("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rre) {
            rre rreVar = (rre) obj;
            if (this.a == rreVar.a && x5f.a(this.b, rreVar.b)) {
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
        return go4.x("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        wpe wpeVar = this.b;
        if (wpeVar == null) {
            p = null;
        } else {
            p = wpeVar.p();
        }
        c9f.c(parcel, 2, p);
        c9f.s(parcel, r);
    }
}
