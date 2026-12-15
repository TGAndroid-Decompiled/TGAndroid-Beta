package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class h60 extends c4 {
    public static final Parcelable.Creator<h60> CREATOR = new pvd((byte) 7);
    public final xmc a;
    public final dee b;
    public final i60 c;
    public final rre d;
    public final String e;

    public h60(xmc xmcVar, dee deeVar, i60 i60Var, rre rreVar, String str) {
        this.a = xmcVar;
        this.b = deeVar;
        this.c = i60Var;
        this.d = rreVar;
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
            xmc xmcVar = this.a;
            if (xmcVar != null) {
                jSONObject.put("uvm", xmcVar.b());
            }
            rre rreVar = this.d;
            if (rreVar != null) {
                jSONObject.put("prf", rreVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            gfc.h("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h60)) {
            return false;
        }
        h60 h60Var = (h60) obj;
        if (!x5f.a(this.a, h60Var.a) || !x5f.a(this.b, h60Var.b) || !x5f.a(this.c, h60Var.c) || !x5f.a(this.d, h60Var.d) || !x5f.a(this.e, h60Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return go4.x("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 1, this.a, i);
        c9f.k(parcel, 2, this.b, i);
        c9f.k(parcel, 3, this.c, i);
        c9f.k(parcel, 4, this.d, i);
        c9f.l(parcel, 5, this.e);
        c9f.s(parcel, r);
    }
}
