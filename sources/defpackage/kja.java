package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class kja extends c4 {
    public static final Parcelable.Creator<kja> CREATOR = new y4e((byte) 4);
    public final mz6 a;
    public String b;
    public final JSONObject c;

    public kja(mz6 mz6Var, JSONObject jSONObject) {
        this.a = mz6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kja)) {
            return false;
        }
        kja kjaVar = (kja) obj;
        if (!k36.a(this.c, kjaVar.c)) {
            return false;
        }
        return x5f.a(this.a, kjaVar.a);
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
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 2, this.a, i);
        c9f.l(parcel, 3, this.b);
        c9f.s(parcel, r);
    }
}
