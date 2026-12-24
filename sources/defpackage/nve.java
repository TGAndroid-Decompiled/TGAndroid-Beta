package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class nve extends c4 {
    public static final Parcelable.Creator<nve> CREATOR = new t0f((byte) 4);
    public final boolean a;
    public final ste b;

    public nve(boolean z, ste steVar) {
        this.a = z;
        this.b = steVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            ste steVar = this.b;
            if (steVar == null) {
                p = null;
            } else {
                p = steVar.p();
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
            xhc.h("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nve) {
            nve nveVar = (nve) obj;
            if (this.a == nveVar.a && p9f.a(this.b, nveVar.b)) {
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
        return ho4.x("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        ste steVar = this.b;
        if (steVar == null) {
            p = null;
        } else {
            p = steVar.p();
        }
        vcf.c(parcel, 2, p);
        vcf.s(parcel, r);
    }
}
