package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class ufa extends c4 {
    public static final Parcelable.Creator<ufa> CREATOR = new a1e((byte) 4);
    public final hx6 a;
    public String b;
    public final JSONObject c;

    public ufa(hx6 hx6Var, JSONObject jSONObject) {
        this.a = hx6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ufa)) {
            return false;
        }
        ufa ufaVar = (ufa) obj;
        if (!w06.a(this.c, ufaVar.c)) {
            return false;
        }
        return q1f.a(this.a, ufaVar.a);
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
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 2, this.a, i);
        w4f.l(parcel, 3, this.b);
        w4f.s(parcel, r);
    }
}
