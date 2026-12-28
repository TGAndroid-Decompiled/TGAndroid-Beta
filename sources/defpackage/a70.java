package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class a70 extends c4 {
    public static final Parcelable.Creator<a70> CREATOR = new oig((byte) 7);
    public final k8f a;
    public final a1h b;
    public final b70 c;
    public final meh d;
    public final String e;

    public a70(k8f k8fVar, a1h a1hVar, b70 b70Var, meh mehVar, String str) {
        this.a = k8fVar;
        this.b = a1hVar;
        this.c = b70Var;
        this.d = mehVar;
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
            k8f k8fVar = this.a;
            if (k8fVar != null) {
                jSONObject.put("uvm", k8fVar.b());
            }
            meh mehVar = this.d;
            if (mehVar != null) {
                jSONObject.put("prf", mehVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            wte.i("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a70)) {
            return false;
        }
        a70 a70Var = (a70) obj;
        if (!tth.a(this.a, a70Var.a) || !tth.a(this.b, a70Var.b) || !tth.a(this.c, a70Var.c) || !tth.a(this.d, a70Var.d) || !tth.a(this.e, a70Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return ss6.o("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.k(parcel, 2, this.b, i);
        wwh.k(parcel, 3, this.c, i);
        wwh.k(parcel, 4, this.d, i);
        wwh.l(parcel, 5, this.e);
        wwh.s(parcel, r);
    }
}
