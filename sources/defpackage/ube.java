package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ube extends c4 {
    public static final Parcelable.Creator<ube> CREATOR = new obe((byte) 12);
    public final mne a;
    public final mne b;

    public ube(mne mneVar, mne mneVar2) {
        this.a = mneVar;
        this.b = mneVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ube) {
            ube ubeVar = (ube) obj;
            if (k3f.a(this.a, ubeVar.a) && k3f.a(this.b, ubeVar.b)) {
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
        int r = q6f.r(parcel, 20293);
        byte[] bArr = null;
        mne mneVar = this.a;
        if (mneVar == null) {
            p = null;
        } else {
            p = mneVar.p();
        }
        q6f.c(parcel, 1, p);
        mne mneVar2 = this.b;
        if (mneVar2 != null) {
            bArr = mneVar2.p();
        }
        q6f.c(parcel, 2, bArr);
        q6f.s(parcel, r);
    }
}
