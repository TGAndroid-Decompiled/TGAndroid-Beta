package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class nja extends c4 {
    public static final Parcelable.Creator<nja> CREATOR = new i5e((byte) 4);
    public final pz6 a;
    public String b;
    public final JSONObject c;

    public nja(pz6 pz6Var, JSONObject jSONObject) {
        this.a = pz6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nja)) {
            return false;
        }
        nja njaVar = (nja) obj;
        if (!m36.a(this.c, njaVar.c)) {
            return false;
        }
        return h6f.a(this.a, njaVar.a);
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
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 2, this.a, i);
        m9f.l(parcel, 3, this.b);
        m9f.s(parcel, r);
    }
}
