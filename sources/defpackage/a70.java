package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class a70 extends c4 {
    public static final Parcelable.Creator<a70> CREATOR = new img((byte) 7);
    public final bcf a;
    public final u4h b;
    public final b70 c;
    public final gih d;
    public final String e;

    public a70(bcf bcfVar, u4h u4hVar, b70 b70Var, gih gihVar, String str) {
        this.a = bcfVar;
        this.b = u4hVar;
        this.c = b70Var;
        this.d = gihVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            b70 b70Var = this.c;
            if (b70Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", b70Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            bcf bcfVar = this.a;
            if (bcfVar != null) {
                jSONObject.put("uvm", bcfVar.b());
            }
            gih gihVar = this.d;
            if (gihVar != null) {
                jSONObject.put("prf", gihVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            cze.g("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a70)) {
            return false;
        }
        a70 a70Var = (a70) obj;
        if (!kxh.a(this.a, a70Var.a) || !kxh.a(this.b, a70Var.b) || !kxh.a(this.c, a70Var.c) || !kxh.a(this.d, a70Var.d) || !kxh.a(this.e, a70Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return zt6.o("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 1, this.a, i);
        n0i.k(parcel, 2, this.b, i);
        n0i.k(parcel, 3, this.c, i);
        n0i.k(parcel, 4, this.d, i);
        n0i.l(parcel, 5, this.e);
        n0i.s(parcel, r);
    }
}
