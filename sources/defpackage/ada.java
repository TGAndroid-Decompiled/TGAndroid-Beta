package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class ada extends c4 {
    public static final Parcelable.Creator<ada> CREATOR = new rxd((byte) 4);
    public final iv6 a;
    public String b;
    public final JSONObject c;

    public ada(iv6 iv6Var, JSONObject jSONObject) {
        this.a = iv6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ada)) {
            return false;
        }
        ada adaVar = (ada) obj;
        if (!wy5.a(this.c, adaVar.c)) {
            return false;
        }
        return fye.a(this.a, adaVar.a);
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
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 2, this.a, i);
        m1f.l(parcel, 3, this.b);
        m1f.s(parcel, r);
    }
}
