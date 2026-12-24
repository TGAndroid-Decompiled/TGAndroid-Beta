package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class s70 extends c4 {
    public static final Parcelable.Creator<s70> CREATOR = new z8e((byte) 7);
    public final ryc a;
    public final mre b;
    public final t70 c;
    public final z4f d;
    public final String e;

    public s70(ryc rycVar, mre mreVar, t70 t70Var, z4f z4fVar, String str) {
        this.a = rycVar;
        this.b = mreVar;
        this.c = t70Var;
        this.d = z4fVar;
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
            ryc rycVar = this.a;
            if (rycVar != null) {
                jSONObject.put("uvm", rycVar.b());
            }
            z4f z4fVar = this.d;
            if (z4fVar != null) {
                jSONObject.put("prf", z4fVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            w5c.i("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s70)) {
            return false;
        }
        s70 s70Var = (s70) obj;
        if (!tjf.a(this.a, s70Var.a) || !tjf.a(this.b, s70Var.b) || !tjf.a(this.c, s70Var.c) || !tjf.a(this.d, s70Var.d) || !tjf.a(this.e, s70Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return yz6.m("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.k(parcel, 2, this.b, i);
        umf.k(parcel, 3, this.c, i);
        umf.k(parcel, 4, this.d, i);
        umf.l(parcel, 5, this.e);
        umf.s(parcel, r);
    }
}
