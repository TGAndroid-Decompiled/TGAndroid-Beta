package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class i50 extends c4 {
    public static final Parcelable.Creator<i50> CREATOR = new oqd((byte) 7);
    public final whc a;
    public final c9e b;
    public final j50 c;
    public final qme d;
    public final String e;

    public i50(whc whcVar, c9e c9eVar, j50 j50Var, qme qmeVar, String str) {
        this.a = whcVar;
        this.b = c9eVar;
        this.c = j50Var;
        this.d = qmeVar;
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
            whc whcVar = this.a;
            if (whcVar != null) {
                jSONObject.put("uvm", whcVar.b());
            }
            qme qmeVar = this.d;
            if (qmeVar != null) {
                jSONObject.put("prf", qmeVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            hic.g("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i50)) {
            return false;
        }
        i50 i50Var = (i50) obj;
        if (!o0f.a(this.a, i50Var.a) || !o0f.a(this.b, i50Var.b) || !o0f.a(this.c, i50Var.c) || !o0f.a(this.d, i50Var.d) || !o0f.a(this.e, i50Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return rw6.o("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.k(parcel, 1, this.a, i);
        u3f.k(parcel, 2, this.b, i);
        u3f.k(parcel, 3, this.c, i);
        u3f.k(parcel, 4, this.d, i);
        u3f.l(parcel, 5, this.e);
        u3f.s(parcel, r);
    }
}
