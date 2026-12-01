package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class tme extends c4 {
    public static final Parcelable.Creator<tme> CREATOR = new zre((byte) 4);
    public final boolean a;
    public final yke b;

    public tme(boolean z, yke ykeVar) {
        this.a = z;
        this.b = ykeVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            yke ykeVar = this.b;
            if (ykeVar == null) {
                p = null;
            } else {
                p = ykeVar.p();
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
            kic.g("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tme) {
            tme tmeVar = (tme) obj;
            if (this.a == tmeVar.a && r0f.a(this.b, tmeVar.b)) {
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
        return sw6.o("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        yke ykeVar = this.b;
        if (ykeVar == null) {
            p = null;
        } else {
            p = ykeVar.p();
        }
        x3f.c(parcel, 2, p);
        x3f.s(parcel, r);
    }
}
