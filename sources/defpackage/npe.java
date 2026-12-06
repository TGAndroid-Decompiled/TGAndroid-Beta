package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class npe extends c4 {
    public static final Parcelable.Creator<npe> CREATOR = new tue((byte) 4);
    public final boolean a;
    public final sne b;

    public npe(boolean z, sne sneVar) {
        this.a = z;
        this.b = sneVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            sne sneVar = this.b;
            if (sneVar == null) {
                p = null;
            } else {
                p = sneVar.p();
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
            lec.g("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof npe) {
            npe npeVar = (npe) obj;
            if (this.a == npeVar.a && o3f.a(this.b, npeVar.b)) {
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
        return xg4.y("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        sne sneVar = this.b;
        if (sneVar == null) {
            p = null;
        } else {
            p = sneVar.p();
        }
        u6f.c(parcel, 2, p);
        u6f.s(parcel, r);
    }
}
