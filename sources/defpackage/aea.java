package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class aea extends c4 {
    public static final Parcelable.Creator<aea> CREATOR = new xyd((byte) 4);
    public final qv6 a;
    public String b;
    public final JSONObject c;

    public aea(qv6 qv6Var, JSONObject jSONObject) {
        this.a = qv6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aea)) {
            return false;
        }
        aea aeaVar = (aea) obj;
        if (!ez5.a(this.c, aeaVar.c)) {
            return false;
        }
        return nze.a(this.a, aeaVar.a);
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
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 2, this.a, i);
        u2f.l(parcel, 3, this.b);
        u2f.s(parcel, r);
    }
}
