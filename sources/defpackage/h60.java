package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class h60 extends c4 {
    public static final Parcelable.Creator<h60> CREATOR = new zvd((byte) 7);
    public final enc a;
    public final nee b;
    public final i60 c;
    public final bse d;
    public final String e;

    public h60(enc encVar, nee neeVar, i60 i60Var, bse bseVar, String str) {
        this.a = encVar;
        this.b = neeVar;
        this.c = i60Var;
        this.d = bseVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            i60 i60Var = this.c;
            if (i60Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", i60Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            enc encVar = this.a;
            if (encVar != null) {
                jSONObject.put("uvm", encVar.b());
            }
            bse bseVar = this.d;
            if (bseVar != null) {
                jSONObject.put("prf", bseVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            nfc.h("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h60)) {
            return false;
        }
        h60 h60Var = (h60) obj;
        if (!h6f.a(this.a, h60Var.a) || !h6f.a(this.b, h60Var.b) || !h6f.a(this.c, h60Var.c) || !h6f.a(this.d, h60Var.d) || !h6f.a(this.e, h60Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return io4.x("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 1, this.a, i);
        m9f.k(parcel, 2, this.b, i);
        m9f.k(parcel, 3, this.c, i);
        m9f.k(parcel, 4, this.d, i);
        m9f.l(parcel, 5, this.e);
        m9f.s(parcel, r);
    }
}
