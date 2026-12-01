package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class ume extends c4 {
    public static final Parcelable.Creator<ume> CREATOR = new ase((byte) 4);
    public final boolean a;
    public final zke b;

    public ume(boolean z, zke zkeVar) {
        this.a = z;
        this.b = zkeVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            zke zkeVar = this.b;
            if (zkeVar == null) {
                p = null;
            } else {
                p = zkeVar.p();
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
            nic.g("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ume) {
            ume umeVar = (ume) obj;
            if (this.a == umeVar.a && s0f.a(this.b, umeVar.b)) {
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
        return rw6.o("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        zke zkeVar = this.b;
        if (zkeVar == null) {
            p = null;
        } else {
            p = zkeVar.p();
        }
        y3f.c(parcel, 2, p);
        y3f.s(parcel, r);
    }
}
