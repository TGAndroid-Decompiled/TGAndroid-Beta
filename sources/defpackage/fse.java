package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class fse extends c4 {
    public static final Parcelable.Creator<fse> CREATOR = new lxe((byte) 4);
    public final boolean a;
    public final kqe b;

    public fse(boolean z, kqe kqeVar) {
        this.a = z;
        this.b = kqeVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            kqe kqeVar = this.b;
            if (kqeVar == null) {
                p = null;
            } else {
                p = kqeVar.p();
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
            rfc.h("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fse) {
            fse fseVar = (fse) obj;
            if (this.a == fseVar.a && l6f.a(this.b, fseVar.b)) {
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
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        kqe kqeVar = this.b;
        if (kqeVar == null) {
            p = null;
        } else {
            p = kqeVar.p();
        }
        q9f.c(parcel, 2, p);
        q9f.s(parcel, r);
    }
}
