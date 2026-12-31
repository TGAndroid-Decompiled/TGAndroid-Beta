package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class v60 extends e4 {
    public static final Parcelable.Creator<v60> CREATOR = new xtg((byte) 7);
    public final fkf a;
    public final ich b;
    public final w60 c;
    public final uph d;
    public final String e;

    public v60(fkf fkfVar, ich ichVar, w60 w60Var, uph uphVar, String str) {
        this.a = fkfVar;
        this.b = ichVar;
        this.c = w60Var;
        this.d = uphVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            w60 w60Var = this.c;
            if (w60Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", w60Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            fkf fkfVar = this.a;
            if (fkfVar != null) {
                jSONObject.put("uvm", fkfVar.b());
            }
            uph uphVar = this.d;
            if (uphVar != null) {
                jSONObject.put("prf", uphVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            v8f.h("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v60)) {
            return false;
        }
        v60 v60Var = (v60) obj;
        if (!t5i.a(this.a, v60Var.a) || !t5i.a(this.b, v60Var.b) || !t5i.a(this.c, v60Var.c) || !t5i.a(this.d, v60Var.d) || !t5i.a(this.e, v60Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return zo6.o("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 1, this.a, i);
        o8i.k(parcel, 2, this.b, i);
        o8i.k(parcel, 3, this.c, i);
        o8i.k(parcel, 4, this.d, i);
        o8i.l(parcel, 5, this.e);
        o8i.s(parcel, r);
    }
}
