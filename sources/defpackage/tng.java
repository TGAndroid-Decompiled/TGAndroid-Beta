package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tng extends e4 {
    public static final Parcelable.Creator<tng> CREATOR = new bng((byte) 6);
    public final eng a;
    public final eng b;

    public tng(eng engVar, eng engVar2) {
        this.a = engVar;
        this.b = engVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tng)) {
            return false;
        }
        tng tngVar = (tng) obj;
        if (se1.d(this.a, tngVar.a) && se1.d(this.b, tngVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 2, this.a, i);
        o8i.k(parcel, 3, this.b, i);
        o8i.s(parcel, r);
    }
}
