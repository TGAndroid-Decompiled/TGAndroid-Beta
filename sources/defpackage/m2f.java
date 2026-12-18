package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class m2f extends c4 {
    public static final Parcelable.Creator<m2f> CREATOR = new s7f((byte) 4);
    public final boolean a;
    public final q0f b;

    public m2f(boolean z, q0f q0fVar) {
        this.a = z;
        this.b = q0fVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            q0f q0fVar = this.b;
            if (q0fVar == null) {
                p = null;
            } else {
                p = q0fVar.p();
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
            nhc.k("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m2f) {
            m2f m2fVar = (m2f) obj;
            if (this.a == m2fVar.a && ghf.a(this.b, m2fVar.b)) {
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
        return ny6.m("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q0f q0fVar = this.b;
        if (q0fVar == null) {
            p = null;
        } else {
            p = q0fVar.p();
        }
        hkf.c(parcel, 2, p);
        hkf.s(parcel, r);
    }
}
