package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class v50 extends c4 {
    public static final Parcelable.Creator<v50> CREATOR = new srd((byte) 7);
    public final xic a;
    public final fae b;
    public final w50 c;
    public final tne d;
    public final String e;

    public v50(xic xicVar, fae faeVar, w50 w50Var, tne tneVar, String str) {
        this.a = xicVar;
        this.b = faeVar;
        this.c = w50Var;
        this.d = tneVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            w50 w50Var = this.c;
            if (w50Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", w50Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            xic xicVar = this.a;
            if (xicVar != null) {
                jSONObject.put("uvm", xicVar.b());
            }
            tne tneVar = this.d;
            if (tneVar != null) {
                jSONObject.put("prf", tneVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            rkc.f("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v50)) {
            return false;
        }
        v50 v50Var = (v50) obj;
        if (!q1f.a(this.a, v50Var.a) || !q1f.a(this.b, v50Var.b) || !q1f.a(this.c, v50Var.c) || !q1f.a(this.d, v50Var.d) || !q1f.a(this.e, v50Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return jg4.y("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.k(parcel, 2, this.b, i);
        w4f.k(parcel, 3, this.c, i);
        w4f.k(parcel, 4, this.d, i);
        w4f.l(parcel, 5, this.e);
        w4f.s(parcel, r);
    }
}
