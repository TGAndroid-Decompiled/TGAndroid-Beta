package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kcg extends c4 {
    public static final Parcelable.Creator<kcg> CREATOR = new sbg((byte) 6);
    public final vbg a;
    public final vbg b;

    public kcg(vbg vbgVar, vbg vbgVar2) {
        this.a = vbgVar;
        this.b = vbgVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kcg)) {
            return false;
        }
        kcg kcgVar = (kcg) obj;
        if (gf1.d(this.a, kcgVar.a) && gf1.d(this.b, kcgVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 2, this.a, i);
        wwh.k(parcel, 3, this.b, i);
        wwh.s(parcel, r);
    }
}
