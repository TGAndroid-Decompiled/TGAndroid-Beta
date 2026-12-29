package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum dse implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<dse> CREATOR = new mfg((byte) 8);
    public final String a;

    dse(String str) {
        this.a = str;
    }

    public static dse a(String str) {
        dse[] values;
        for (dse dseVar : values()) {
            if (str.equals(dseVar.a)) {
                return dseVar;
            }
        }
        throw new Exception(zt6.o("TokenBindingStatus ", str, " not supported"));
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
