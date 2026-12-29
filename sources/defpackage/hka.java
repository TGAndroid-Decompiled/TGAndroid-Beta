package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class hka extends c4 {
    public static final Parcelable.Creator<hka> CREATOR = new pvg((byte) 4);
    public final z07 a;
    public String b;
    public final JSONObject c;

    public hka(z07 z07Var, JSONObject jSONObject) {
        this.a = z07Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hka)) {
            return false;
        }
        hka hkaVar = (hka) obj;
        if (!x36.a(this.c, hkaVar.c)) {
            return false;
        }
        return kxh.a(this.a, hkaVar.a);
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
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 2, this.a, i);
        n0i.l(parcel, 3, this.b);
        n0i.s(parcel, r);
    }
}
