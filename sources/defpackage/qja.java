package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class qja extends c4 {
    public static final Parcelable.Creator<qja> CREATOR = new m5e((byte) 4);
    public final sz6 a;
    public String b;
    public final JSONObject c;

    public qja(sz6 sz6Var, JSONObject jSONObject) {
        this.a = sz6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qja)) {
            return false;
        }
        qja qjaVar = (qja) obj;
        if (!p36.a(this.c, qjaVar.c)) {
            return false;
        }
        return l6f.a(this.a, qjaVar.a);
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
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 2, this.a, i);
        q9f.l(parcel, 3, this.b);
        q9f.s(parcel, r);
    }
}
