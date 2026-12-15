package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class dse extends c4 {
    public static final Parcelable.Creator<dse> CREATOR = new jxe((byte) 4);
    public final boolean a;
    public final iqe b;

    public dse(boolean z, iqe iqeVar) {
        this.a = z;
        this.b = iqeVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            iqe iqeVar = this.b;
            if (iqeVar == null) {
                p = null;
            } else {
                p = iqeVar.p();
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
            pfc.h("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dse) {
            dse dseVar = (dse) obj;
            if (this.a == dseVar.a && j6f.a(this.b, dseVar.b)) {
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
        return jo4.x("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        iqe iqeVar = this.b;
        if (iqeVar == null) {
            p = null;
        } else {
            p = iqeVar.p();
        }
        o9f.c(parcel, 2, p);
        o9f.s(parcel, r);
    }
}
