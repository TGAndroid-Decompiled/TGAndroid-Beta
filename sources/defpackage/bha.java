package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class bha extends c4 {
    public static final Parcelable.Creator<bha> CREATOR = new p2e((byte) 4);
    public final sx6 a;
    public String b;
    public final JSONObject c;

    public bha(sx6 sx6Var, JSONObject jSONObject) {
        this.a = sx6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bha)) {
            return false;
        }
        bha bhaVar = (bha) obj;
        if (!g16.a(this.c, bhaVar.c)) {
            return false;
        }
        return k3f.a(this.a, bhaVar.a);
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
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        q6f.l(parcel, 3, this.b);
        q6f.s(parcel, r);
    }
}
