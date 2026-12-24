package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class i84 extends c4 {
    public static final Parcelable.Creator<i84> CREATOR = new psd((byte) 12);
    public String a;
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i84) {
            i84 i84Var = (i84) obj;
            if (o9f.a(this.a, i84Var.a) && o9f.a(this.b, i84Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 1, this.a);
        ucf.l(parcel, 2, this.b);
        ucf.s(parcel, r);
    }
}
