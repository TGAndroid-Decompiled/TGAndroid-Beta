package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class h60 extends c4 {
    public static final Parcelable.Creator<h60> CREATOR = new bwd((byte) 7);
    public final gnc a;
    public final pee b;
    public final i60 c;
    public final dse d;
    public final String e;

    public h60(gnc gncVar, pee peeVar, i60 i60Var, dse dseVar, String str) {
        this.a = gncVar;
        this.b = peeVar;
        this.c = i60Var;
        this.d = dseVar;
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
            gnc gncVar = this.a;
            if (gncVar != null) {
                jSONObject.put("uvm", gncVar.b());
            }
            dse dseVar = this.d;
            if (dseVar != null) {
                jSONObject.put("prf", dseVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            pfc.h("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h60)) {
            return false;
        }
        h60 h60Var = (h60) obj;
        if (!j6f.a(this.a, h60Var.a) || !j6f.a(this.b, h60Var.b) || !j6f.a(this.c, h60Var.c) || !j6f.a(this.d, h60Var.d) || !j6f.a(this.e, h60Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return jo4.x("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 1, this.a, i);
        o9f.k(parcel, 2, this.b, i);
        o9f.k(parcel, 3, this.c, i);
        o9f.k(parcel, 4, this.d, i);
        o9f.l(parcel, 5, this.e);
        o9f.s(parcel, r);
    }
}
