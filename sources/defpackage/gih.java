package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class gih extends c4 {
    public static final Parcelable.Creator<gih> CREATOR = new mnh((byte) 4);
    public final boolean a;
    public final lgh b;

    public gih(boolean z, lgh lghVar) {
        this.a = z;
        this.b = lghVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            lgh lghVar = this.b;
            if (lghVar == null) {
                p = null;
            } else {
                p = lghVar.p();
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
            cze.g("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gih) {
            gih gihVar = (gih) obj;
            if (this.a == gihVar.a && kxh.a(this.b, gihVar.b)) {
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
        return zt6.o("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        lgh lghVar = this.b;
        if (lghVar == null) {
            p = null;
        } else {
            p = lghVar.p();
        }
        n0i.c(parcel, 2, p);
        n0i.s(parcel, r);
    }
}
