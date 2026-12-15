package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class lpd extends c4 {
    public static final Parcelable.Creator<lpd> CREATOR = new tod((byte) 6);
    public final wod a;
    public final wod b;

    public lpd(wod wodVar, wod wodVar2) {
        this.a = wodVar;
        this.b = wodVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lpd)) {
            return false;
        }
        lpd lpdVar = (lpd) obj;
        if (ef1.d(this.a, lpdVar.a) && ef1.d(this.b, lpdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 2, this.a, i);
        c9f.k(parcel, 3, this.b, i);
        c9f.s(parcel, r);
    }
}
