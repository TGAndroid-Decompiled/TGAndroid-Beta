package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class b60 extends c4 {
    public static final Parcelable.Creator<b60> CREATOR = new mtd((byte) 7);
    public final tkc a;
    public final zbe b;
    public final c60 c;
    public final npe d;
    public final String e;

    public b60(tkc tkcVar, zbe zbeVar, c60 c60Var, npe npeVar, String str) {
        this.a = tkcVar;
        this.b = zbeVar;
        this.c = c60Var;
        this.d = npeVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            c60 c60Var = this.c;
            if (c60Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", c60Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            tkc tkcVar = this.a;
            if (tkcVar != null) {
                jSONObject.put("uvm", tkcVar.b());
            }
            npe npeVar = this.d;
            if (npeVar != null) {
                jSONObject.put("prf", npeVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            lec.g("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b60)) {
            return false;
        }
        b60 b60Var = (b60) obj;
        if (!o3f.a(this.a, b60Var.a) || !o3f.a(this.b, b60Var.b) || !o3f.a(this.c, b60Var.c) || !o3f.a(this.d, b60Var.d) || !o3f.a(this.e, b60Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return xg4.y("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.k(parcel, 2, this.b, i);
        u6f.k(parcel, 3, this.c, i);
        u6f.k(parcel, 4, this.d, i);
        u6f.l(parcel, 5, this.e);
        u6f.s(parcel, r);
    }
}
