package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class v50 extends c4 {
    public static final Parcelable.Creator<v50> CREATOR = new rrd((byte) 7);
    public final wic a;
    public final eae b;
    public final w50 c;
    public final sne d;
    public final String e;

    public v50(wic wicVar, eae eaeVar, w50 w50Var, sne sneVar, String str) {
        this.a = wicVar;
        this.b = eaeVar;
        this.c = w50Var;
        this.d = sneVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            w50 w50Var = this.c;
            if (w50Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", w50Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            wic wicVar = this.a;
            if (wicVar != null) {
                jSONObject.put("uvm", wicVar.b());
            }
            sne sneVar = this.d;
            if (sneVar != null) {
                jSONObject.put("prf", sneVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            qkc.f("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v50)) {
            return false;
        }
        v50 v50Var = (v50) obj;
        if (!p1f.a(this.a, v50Var.a) || !p1f.a(this.b, v50Var.b) || !p1f.a(this.c, v50Var.c) || !p1f.a(this.d, v50Var.d) || !p1f.a(this.e, v50Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return ig4.y("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.k(parcel, 2, this.b, i);
        v4f.k(parcel, 3, this.c, i);
        v4f.k(parcel, 4, this.d, i);
        v4f.l(parcel, 5, this.e);
        v4f.s(parcel, r);
    }
}
