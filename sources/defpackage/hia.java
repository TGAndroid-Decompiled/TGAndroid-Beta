package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class hia extends c4 {
    public static final Parcelable.Creator<hia> CREATOR = new n3e((byte) 4);
    public final dz6 a;
    public String b;
    public final JSONObject c;

    public hia(dz6 dz6Var, JSONObject jSONObject) {
        this.a = dz6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hia)) {
            return false;
        }
        hia hiaVar = (hia) obj;
        if (!q26.a(this.c, hiaVar.c)) {
            return false;
        }
        return m4f.a(this.a, hiaVar.a);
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
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 2, this.a, i);
        r7f.l(parcel, 3, this.b);
        r7f.s(parcel, r);
    }
}
