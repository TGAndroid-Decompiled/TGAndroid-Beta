package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class g60 extends c4 {
    public static final Parcelable.Creator<g60> CREATOR = new ytd((byte) 7);
    public final elc a;
    public final lce b;
    public final h60 c;
    public final ype d;
    public final String e;

    public g60(elc elcVar, lce lceVar, h60 h60Var, ype ypeVar, String str) {
        this.a = elcVar;
        this.b = lceVar;
        this.c = h60Var;
        this.d = ypeVar;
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
            elc elcVar = this.a;
            if (elcVar != null) {
                jSONObject.put("uvm", elcVar.b());
            }
            ype ypeVar = this.d;
            if (ypeVar != null) {
                jSONObject.put("prf", ypeVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            odc.g("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g60)) {
            return false;
        }
        g60 g60Var = (g60) obj;
        if (!d4f.a(this.a, g60Var.a) || !d4f.a(this.b, g60Var.b) || !d4f.a(this.c, g60Var.c) || !d4f.a(this.d, g60Var.d) || !d4f.a(this.e, g60Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return ah4.y("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 1, this.a, i);
        i7f.k(parcel, 2, this.b, i);
        i7f.k(parcel, 3, this.c, i);
        i7f.k(parcel, 4, this.d, i);
        i7f.l(parcel, 5, this.e);
        i7f.s(parcel, r);
    }
}
