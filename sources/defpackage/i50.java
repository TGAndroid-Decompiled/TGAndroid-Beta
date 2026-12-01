package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class i50 extends c4 {
    public static final Parcelable.Creator<i50> CREATOR = new sqd((byte) 7);
    public final cic a;
    public final g9e b;
    public final j50 c;
    public final ume d;
    public final String e;

    public i50(cic cicVar, g9e g9eVar, j50 j50Var, ume umeVar, String str) {
        this.a = cicVar;
        this.b = g9eVar;
        this.c = j50Var;
        this.d = umeVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            j50 j50Var = this.c;
            if (j50Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", j50Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            cic cicVar = this.a;
            if (cicVar != null) {
                jSONObject.put("uvm", cicVar.b());
            }
            ume umeVar = this.d;
            if (umeVar != null) {
                jSONObject.put("prf", umeVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            nic.g("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i50)) {
            return false;
        }
        i50 i50Var = (i50) obj;
        if (!s0f.a(this.a, i50Var.a) || !s0f.a(this.b, i50Var.b) || !s0f.a(this.c, i50Var.c) || !s0f.a(this.d, i50Var.d) || !s0f.a(this.e, i50Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return rw6.o("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.k(parcel, 2, this.b, i);
        y3f.k(parcel, 3, this.c, i);
        y3f.k(parcel, 4, this.d, i);
        y3f.l(parcel, 5, this.e);
        y3f.s(parcel, r);
    }
}
