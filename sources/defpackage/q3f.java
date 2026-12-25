package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class q3f extends c4 {
    public static final Parcelable.Creator<q3f> CREATOR = new w8f((byte) 4);
    public final boolean a;
    public final v1f b;

    public q3f(boolean z, v1f v1fVar) {
        this.a = z;
        this.b = v1fVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            v1f v1fVar = this.b;
            if (v1fVar == null) {
                p = null;
            } else {
                p = v1fVar.p();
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
            qac.h("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q3f) {
            q3f q3fVar = (q3f) obj;
            if (this.a == q3fVar.a && lif.a(this.b, q3fVar.b)) {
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
        return jz6.n("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        v1f v1fVar = this.b;
        if (v1fVar == null) {
            p = null;
        } else {
            p = v1fVar.p();
        }
        nlf.c(parcel, 2, p);
        nlf.s(parcel, r);
    }
}
