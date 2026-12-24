package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v2e extends c4 {
    public static final Parcelable.Creator<v2e> CREATOR = new d2e((byte) 6);
    public final g2e a;
    public final g2e b;

    public v2e(g2e g2eVar, g2e g2eVar2) {
        this.a = g2eVar;
        this.b = g2eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v2e)) {
            return false;
        }
        v2e v2eVar = (v2e) obj;
        if (vg1.d(this.a, v2eVar.a) && vg1.d(this.b, v2eVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        umf.k(parcel, 3, this.b, i);
        umf.s(parcel, r);
    }
}
