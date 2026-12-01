package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class i50 extends c4 {
    public static final Parcelable.Creator<i50> CREATOR = new rqd((byte) 7);
    public final zhc a;
    public final f9e b;
    public final j50 c;
    public final tme d;
    public final String e;

    public i50(zhc zhcVar, f9e f9eVar, j50 j50Var, tme tmeVar, String str) {
        this.a = zhcVar;
        this.b = f9eVar;
        this.c = j50Var;
        this.d = tmeVar;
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
            zhc zhcVar = this.a;
            if (zhcVar != null) {
                jSONObject.put("uvm", zhcVar.b());
            }
            tme tmeVar = this.d;
            if (tmeVar != null) {
                jSONObject.put("prf", tmeVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            kic.g("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i50)) {
            return false;
        }
        i50 i50Var = (i50) obj;
        if (!r0f.a(this.a, i50Var.a) || !r0f.a(this.b, i50Var.b) || !r0f.a(this.c, i50Var.c) || !r0f.a(this.d, i50Var.d) || !r0f.a(this.e, i50Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return sw6.o("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 1, this.a, i);
        x3f.k(parcel, 2, this.b, i);
        x3f.k(parcel, 3, this.c, i);
        x3f.k(parcel, 4, this.d, i);
        x3f.l(parcel, 5, this.e);
        x3f.s(parcel, r);
    }
}
