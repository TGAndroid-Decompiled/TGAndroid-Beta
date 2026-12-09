package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class g60 extends c4 {
    public static final Parcelable.Creator<g60> CREATOR = new eud((byte) 7);
    public final nlc a;
    public final sce b;
    public final h60 c;
    public final gqe d;
    public final String e;

    public g60(nlc nlcVar, sce sceVar, h60 h60Var, gqe gqeVar, String str) {
        this.a = nlcVar;
        this.b = sceVar;
        this.c = h60Var;
        this.d = gqeVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            h60 h60Var = this.c;
            if (h60Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", h60Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            nlc nlcVar = this.a;
            if (nlcVar != null) {
                jSONObject.put("uvm", nlcVar.b());
            }
            gqe gqeVar = this.d;
            if (gqeVar != null) {
                jSONObject.put("prf", gqeVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            ffc.g("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g60)) {
            return false;
        }
        g60 g60Var = (g60) obj;
        if (!m4f.a(this.a, g60Var.a) || !m4f.a(this.b, g60Var.b) || !m4f.a(this.c, g60Var.c) || !m4f.a(this.d, g60Var.d) || !m4f.a(this.e, g60Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return bh4.y("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 1, this.a, i);
        r7f.k(parcel, 2, this.b, i);
        r7f.k(parcel, 3, this.c, i);
        r7f.k(parcel, 4, this.d, i);
        r7f.l(parcel, 5, this.e);
        r7f.s(parcel, r);
    }
}
