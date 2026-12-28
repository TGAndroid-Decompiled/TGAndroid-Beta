package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class nia extends c4 {
    public static final Parcelable.Creator<nia> CREATOR = new urg((byte) 4);
    public final sz6 a;
    public String b;
    public final JSONObject c;

    public nia(sz6 sz6Var, JSONObject jSONObject) {
        this.a = sz6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nia)) {
            return false;
        }
        nia niaVar = (nia) obj;
        if (!w36.a(this.c, niaVar.c)) {
            return false;
        }
        return tth.a(this.a, niaVar.a);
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
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 2, this.a, i);
        wwh.l(parcel, 3, this.b);
        wwh.s(parcel, r);
    }
}
