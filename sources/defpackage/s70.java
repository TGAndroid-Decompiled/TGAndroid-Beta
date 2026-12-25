package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class s70 extends c4 {
    public static final Parcelable.Creator<s70> CREATOR = new q7e((byte) 7);
    public final jxc a;
    public final dqe b;
    public final t70 c;
    public final q3f d;
    public final String e;

    public s70(jxc jxcVar, dqe dqeVar, t70 t70Var, q3f q3fVar, String str) {
        this.a = jxcVar;
        this.b = dqeVar;
        this.c = t70Var;
        this.d = q3fVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            t70 t70Var = this.c;
            if (t70Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", t70Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            jxc jxcVar = this.a;
            if (jxcVar != null) {
                jSONObject.put("uvm", jxcVar.b());
            }
            q3f q3fVar = this.d;
            if (q3fVar != null) {
                jSONObject.put("prf", q3fVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            qac.h("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s70)) {
            return false;
        }
        s70 s70Var = (s70) obj;
        if (!lif.a(this.a, s70Var.a) || !lif.a(this.b, s70Var.b) || !lif.a(this.c, s70Var.c) || !lif.a(this.d, s70Var.d) || !lif.a(this.e, s70Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return jz6.n("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 1, this.a, i);
        nlf.k(parcel, 2, this.b, i);
        nlf.k(parcel, 3, this.c, i);
        nlf.k(parcel, 4, this.d, i);
        nlf.l(parcel, 5, this.e);
        nlf.s(parcel, r);
    }
}
