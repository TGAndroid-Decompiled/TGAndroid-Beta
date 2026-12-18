package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class mra extends c4 {
    public static final Parcelable.Creator<mra> CREATOR = new rfe((byte) 4);
    public final l57 a;
    public String b;
    public final JSONObject c;

    public mra(l57 l57Var, JSONObject jSONObject) {
        this.a = l57Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mra)) {
            return false;
        }
        mra mraVar = (mra) obj;
        if (!t86.a(this.c, mraVar.c)) {
            return false;
        }
        return ghf.a(this.a, mraVar.a);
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
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 2, this.a, i);
        hkf.l(parcel, 3, this.b);
        hkf.s(parcel, r);
    }
}
