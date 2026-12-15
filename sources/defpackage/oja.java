package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class oja extends c4 {
    public static final Parcelable.Creator<oja> CREATOR = new k5e((byte) 4);
    public final qz6 a;
    public String b;
    public final JSONObject c;

    public oja(qz6 qz6Var, JSONObject jSONObject) {
        this.a = qz6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oja)) {
            return false;
        }
        oja ojaVar = (oja) obj;
        if (!n36.a(this.c, ojaVar.c)) {
            return false;
        }
        return j6f.a(this.a, ojaVar.a);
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
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 2, this.a, i);
        o9f.l(parcel, 3, this.b);
        o9f.s(parcel, r);
    }
}
