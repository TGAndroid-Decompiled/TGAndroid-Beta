package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class egg extends c4 {
    public static final Parcelable.Creator<egg> CREATOR = new mfg((byte) 6);
    public final pfg a;
    public final pfg b;

    public egg(pfg pfgVar, pfg pfgVar2) {
        this.a = pfgVar;
        this.b = pfgVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof egg)) {
            return false;
        }
        egg eggVar = (egg) obj;
        if (hf1.d(this.a, eggVar.a) && hf1.d(this.b, eggVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 2, this.a, i);
        n0i.k(parcel, 3, this.b, i);
        n0i.s(parcel, r);
    }
}
