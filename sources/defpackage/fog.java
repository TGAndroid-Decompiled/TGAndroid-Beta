package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class fog extends c4 {
    public static final Parcelable.Creator<fog> CREATOR = new ltg((byte) 4);
    public final boolean a;
    public final kmg b;

    public fog(boolean z, kmg kmgVar) {
        this.a = z;
        this.b = kmgVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            kmg kmgVar = this.b;
            if (kmgVar == null) {
                p = null;
            } else {
                p = kmgVar.p();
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
            zwd.h("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fog) {
            fog fogVar = (fog) obj;
            if (this.a == fogVar.a && a3h.a(this.b, fogVar.b)) {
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
        return qz6.n("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        kmg kmgVar = this.b;
        if (kmgVar == null) {
            p = null;
        } else {
            p = kmgVar.p();
        }
        g6h.c(parcel, 2, p);
        g6h.s(parcel, r);
    }
}
