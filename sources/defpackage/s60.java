package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class s60 extends c4 {
    public static final Parcelable.Creator<s60> CREATOR = new k6e((byte) 7);
    public final fwc a;
    public final xoe b;
    public final t60 c;
    public final m2f d;
    public final String e;

    public s60(fwc fwcVar, xoe xoeVar, t60 t60Var, m2f m2fVar, String str) {
        this.a = fwcVar;
        this.b = xoeVar;
        this.c = t60Var;
        this.d = m2fVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            t60 t60Var = this.c;
            if (t60Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", t60Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            fwc fwcVar = this.a;
            if (fwcVar != null) {
                jSONObject.put("uvm", fwcVar.b());
            }
            m2f m2fVar = this.d;
            if (m2fVar != null) {
                jSONObject.put("prf", m2fVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            nhc.k("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s60)) {
            return false;
        }
        s60 s60Var = (s60) obj;
        if (!ghf.a(this.a, s60Var.a) || !ghf.a(this.b, s60Var.b) || !ghf.a(this.c, s60Var.c) || !ghf.a(this.d, s60Var.d) || !ghf.a(this.e, s60Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return ny6.m("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.k(parcel, 2, this.b, i);
        hkf.k(parcel, 3, this.c, i);
        hkf.k(parcel, 4, this.d, i);
        hkf.l(parcel, 5, this.e);
        hkf.s(parcel, r);
    }
}
