package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class ipe extends c4 {
    public static final Parcelable.Creator<ipe> CREATOR = new oue((byte) 4);
    public final boolean a;
    public final mne b;

    public ipe(boolean z, mne mneVar) {
        this.a = z;
        this.b = mneVar;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a) {
                jSONObject.put("enabled", true);
            }
            mne mneVar = this.b;
            if (mneVar == null) {
                p = null;
            } else {
                p = mneVar.p();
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
            ucc.g("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ipe) {
            ipe ipeVar = (ipe) obj;
            if (this.a == ipeVar.a && k3f.a(this.b, ipeVar.b)) {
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
        return wx6.o("AuthenticationExtensionsPrfOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        mne mneVar = this.b;
        if (mneVar == null) {
            p = null;
        } else {
            p = mneVar.p();
        }
        q6f.c(parcel, 2, p);
        q6f.s(parcel, r);
    }
}
