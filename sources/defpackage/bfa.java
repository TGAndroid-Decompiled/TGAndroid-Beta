package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class bfa extends c4 {
    public static final Parcelable.Creator<bfa> CREATOR = new wzd((byte) 4);
    public final nw6 a;
    public String b;
    public final JSONObject c;

    public bfa(nw6 nw6Var, JSONObject jSONObject) {
        this.a = nw6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bfa)) {
            return false;
        }
        bfa bfaVar = (bfa) obj;
        if (!b06.a(this.c, bfaVar.c)) {
            return false;
        }
        return o0f.a(this.a, bfaVar.a);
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
        int r = u3f.r(parcel, 20293);
        u3f.k(parcel, 2, this.a, i);
        u3f.l(parcel, 3, this.b);
        u3f.s(parcel, r);
    }
}
