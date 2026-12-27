package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class vsa extends c4 {
    public static final Parcelable.Creator<vsa> CREATOR = new n1g((byte) 4);
    public final q67 a;
    public String b;
    public final JSONObject c;

    public vsa(q67 q67Var, JSONObject jSONObject) {
        this.a = q67Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vsa)) {
            return false;
        }
        vsa vsaVar = (vsa) obj;
        if (!t96.a(this.c, vsaVar.c)) {
            return false;
        }
        return a3h.a(this.a, vsaVar.a);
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
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 2, this.a, i);
        g6h.l(parcel, 3, this.b);
        g6h.s(parcel, r);
    }
}
