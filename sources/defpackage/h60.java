package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class h60 extends c4 {
    public static final Parcelable.Creator<h60> CREATOR = new nzd((byte) 7);
    public final jqc a;
    public final aie b;
    public final i60 c;
    public final nve d;
    public final String e;

    public h60(jqc jqcVar, aie aieVar, i60 i60Var, nve nveVar, String str) {
        this.a = jqcVar;
        this.b = aieVar;
        this.c = i60Var;
        this.d = nveVar;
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
            jqc jqcVar = this.a;
            if (jqcVar != null) {
                jSONObject.put("uvm", jqcVar.b());
            }
            nve nveVar = this.d;
            if (nveVar != null) {
                jSONObject.put("prf", nveVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            xhc.h("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h60)) {
            return false;
        }
        h60 h60Var = (h60) obj;
        if (!p9f.a(this.a, h60Var.a) || !p9f.a(this.b, h60Var.b) || !p9f.a(this.c, h60Var.c) || !p9f.a(this.d, h60Var.d) || !p9f.a(this.e, h60Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return ho4.x("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 1, this.a, i);
        vcf.k(parcel, 2, this.b, i);
        vcf.k(parcel, 3, this.c, i);
        vcf.k(parcel, 4, this.d, i);
        vcf.l(parcel, 5, this.e);
        vcf.s(parcel, r);
    }
}
