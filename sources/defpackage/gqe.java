package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class gqe extends c4 {
    public static final Parcelable.Creator<gqe> CREATOR = new mve((byte) 4);
    public final boolean a;
    public final loe b;

    public gqe(boolean z, loe loeVar) {
        this.a = z;
        this.b = loeVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            loe loeVar = this.b;
            if (loeVar == null) {
                p = null;
            } else {
                p = loeVar.p();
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
            ffc.g("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gqe) {
            gqe gqeVar = (gqe) obj;
            if (this.a == gqeVar.a && m4f.a(this.b, gqeVar.b)) {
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
        return bh4.y("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        loe loeVar = this.b;
        if (loeVar == null) {
            p = null;
        } else {
            p = loeVar.p();
        }
        r7f.c(parcel, 2, p);
        r7f.s(parcel, r);
    }
}
