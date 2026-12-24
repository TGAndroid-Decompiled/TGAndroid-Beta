package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class nla extends c4 {
    public static final Parcelable.Creator<nla> CREATOR = new u8e((byte) 4);
    public final u07 a;
    public String b;
    public final JSONObject c;

    public nla(u07 u07Var, JSONObject jSONObject) {
        this.a = u07Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nla)) {
            return false;
        }
        nla nlaVar = (nla) obj;
        if (!a46.a(this.c, nlaVar.c)) {
            return false;
        }
        return o9f.a(this.a, nlaVar.a);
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
        int r = ucf.r(parcel, 20293);
        ucf.k(parcel, 2, this.a, i);
        ucf.l(parcel, 3, this.b);
        ucf.s(parcel, r);
    }
}
