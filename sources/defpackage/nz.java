package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum nz implements Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");
    
    public static final Parcelable.Creator<nz> CREATOR = new fpd((byte) 10);
    public final String a;

    nz(String str) {
        this.a = str;
    }

    public static nz a(String str) {
        nz[] values;
        for (nz nzVar : values()) {
            if (str.equals(nzVar.a)) {
                return nzVar;
            }
        }
        throw new Exception(jo4.x("Attestation conveyance preference ", str, " not supported"));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final String toString() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }
}
