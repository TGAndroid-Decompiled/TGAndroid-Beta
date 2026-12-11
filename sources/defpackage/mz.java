package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum mz implements Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");
    
    public static final Parcelable.Creator<mz> CREATOR = new bnd((byte) 10);
    public final String a;

    mz(String str) {
        this.a = str;
    }

    public static mz a(String str) {
        mz[] values;
        for (mz mzVar : values()) {
            if (str.equals(mzVar.a)) {
                return mzVar;
            }
        }
        throw new Exception(ah4.y("Attestation conveyance preference ", str, " not supported"));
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
