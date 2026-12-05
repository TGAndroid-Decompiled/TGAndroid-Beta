package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class cnd extends c4 {
    public static final Parcelable.Creator<cnd> CREATOR = new kmd((byte) 6);
    public final nmd a;
    public final nmd b;

    public cnd(nmd nmdVar, nmd nmdVar2) {
        this.a = nmdVar;
        this.b = nmdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cnd)) {
            return false;
        }
        cnd cndVar = (cnd) obj;
        if (re1.d(this.a, cndVar.a) && re1.d(this.b, cndVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        q6f.k(parcel, 3, this.b, i);
        q6f.s(parcel, r);
    }
}
