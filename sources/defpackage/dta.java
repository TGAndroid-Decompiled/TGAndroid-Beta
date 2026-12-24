package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class dta extends c4 {
    public static final Parcelable.Creator<dta> CREATOR = new hie((byte) 4);
    public final x67 a;
    public String b;
    public final JSONObject c;

    public dta(x67 x67Var, JSONObject jSONObject) {
        this.a = x67Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dta)) {
            return false;
        }
        dta dtaVar = (dta) obj;
        if (!ba6.a(this.c, dtaVar.c)) {
            return false;
        }
        return tjf.a(this.a, dtaVar.a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, String.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String jSONObject;
        JSONObject jSONObject2 = this.c;
        if (jSONObject2 == null) {
            jSONObject = null;
        } else {
            jSONObject = jSONObject2.toString();
        }
        this.b = jSONObject;
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        umf.l(parcel, 3, this.b);
        umf.s(parcel, r);
    }
}
