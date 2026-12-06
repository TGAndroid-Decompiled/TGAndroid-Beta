package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class mha extends c4 {
    public static final Parcelable.Creator<mha> CREATOR = new u2e((byte) 4);
    public final yx6 a;
    public String b;
    public final JSONObject c;

    public mha(yx6 yx6Var, JSONObject jSONObject) {
        this.a = yx6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mha)) {
            return false;
        }
        mha mhaVar = (mha) obj;
        if (!l16.a(this.c, mhaVar.c)) {
            return false;
        }
        return o3f.a(this.a, mhaVar.a);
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
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 2, this.a, i);
        u6f.l(parcel, 3, this.b);
        u6f.s(parcel, r);
    }
}
