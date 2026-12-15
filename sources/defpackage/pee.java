package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pee extends c4 {
    public static final Parcelable.Creator<pee> CREATOR = new jee((byte) 12);
    public final iqe a;
    public final iqe b;

    public pee(iqe iqeVar, iqe iqeVar2) {
        this.a = iqeVar;
        this.b = iqeVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pee) {
            pee peeVar = (pee) obj;
            if (j6f.a(this.a, peeVar.a) && j6f.a(this.b, peeVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = o9f.r(parcel, 20293);
        byte[] bArr = null;
        iqe iqeVar = this.a;
        if (iqeVar == null) {
            p = null;
        } else {
            p = iqeVar.p();
        }
        o9f.c(parcel, 1, p);
        iqe iqeVar2 = this.b;
        if (iqeVar2 != null) {
            bArr = iqeVar2.p();
        }
        o9f.c(parcel, 2, bArr);
        o9f.s(parcel, r);
    }
}
