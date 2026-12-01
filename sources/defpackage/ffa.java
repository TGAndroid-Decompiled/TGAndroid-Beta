package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class ffa extends c4 {
    public static final Parcelable.Creator<ffa> CREATOR = new a0e((byte) 4);
    public final nw6 a;
    public String b;
    public final JSONObject c;

    public ffa(nw6 nw6Var, JSONObject jSONObject) {
        this.a = nw6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ffa)) {
            return false;
        }
        ffa ffaVar = (ffa) obj;
        if (!b06.a(this.c, ffaVar.c)) {
            return false;
        }
        return s0f.a(this.a, ffaVar.a);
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
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 2, this.a, i);
        y3f.l(parcel, 3, this.b);
        y3f.s(parcel, r);
    }
}
