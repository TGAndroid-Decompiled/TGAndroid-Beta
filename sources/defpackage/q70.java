package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class q70 extends c4 {
    public static final Parcelable.Creator<q70> CREATOR = new gsf((byte) 7);
    public final xhe a;
    public final sag b;
    public final r70 c;
    public final fog d;
    public final String e;

    public q70(xhe xheVar, sag sagVar, r70 r70Var, fog fogVar, String str) {
        this.a = xheVar;
        this.b = sagVar;
        this.c = r70Var;
        this.d = fogVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            r70 r70Var = this.c;
            if (r70Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", r70Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            xhe xheVar = this.a;
            if (xheVar != null) {
                jSONObject.put("uvm", xheVar.b());
            }
            fog fogVar = this.d;
            if (fogVar != null) {
                jSONObject.put("prf", fogVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            zwd.h("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q70)) {
            return false;
        }
        q70 q70Var = (q70) obj;
        if (!a3h.a(this.a, q70Var.a) || !a3h.a(this.b, q70Var.b) || !a3h.a(this.c, q70Var.c) || !a3h.a(this.d, q70Var.d) || !a3h.a(this.e, q70Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return qz6.n("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 1, this.a, i);
        g6h.k(parcel, 2, this.b, i);
        g6h.k(parcel, 3, this.c, i);
        g6h.k(parcel, 4, this.d, i);
        g6h.l(parcel, 5, this.e);
        g6h.s(parcel, r);
    }
}
