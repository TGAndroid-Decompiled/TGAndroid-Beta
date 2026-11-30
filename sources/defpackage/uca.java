package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class uca extends c4 {
    public static final Parcelable.Creator<uca> CREATOR = new exd((byte) 4);
    public final ou6 a;
    public String b;
    public final JSONObject c;

    public uca(ou6 ou6Var, JSONObject jSONObject) {
        this.a = ou6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uca)) {
            return false;
        }
        uca ucaVar = (uca) obj;
        if (!by5.a(this.c, ucaVar.c)) {
            return false;
        }
        return txe.a(this.a, ucaVar.a);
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
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 2, this.a, i);
        a1f.l(parcel, 3, this.b);
        a1f.s(parcel, r);
    }
}
