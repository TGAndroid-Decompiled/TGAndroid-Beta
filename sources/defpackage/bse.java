package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class bse extends c4 {
    public static final Parcelable.Creator<bse> CREATOR = new hxe((byte) 4);
    public final boolean a;
    public final gqe b;

    public bse(boolean z, gqe gqeVar) {
        this.a = z;
        this.b = gqeVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            gqe gqeVar = this.b;
            if (gqeVar == null) {
                p = null;
            } else {
                p = gqeVar.p();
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
            nfc.h("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bse) {
            bse bseVar = (bse) obj;
            if (this.a == bseVar.a && h6f.a(this.b, bseVar.b)) {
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
        return io4.x("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        gqe gqeVar = this.b;
        if (gqeVar == null) {
            p = null;
        } else {
            p = gqeVar.p();
        }
        m9f.c(parcel, 2, p);
        m9f.s(parcel, r);
    }
}
