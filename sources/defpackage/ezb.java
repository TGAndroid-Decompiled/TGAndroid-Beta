package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum ezb implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<ezb> CREATOR = new vjd((byte) 8);
    public final String a;

    ezb(String str) {
        this.a = str;
    }

    public static ezb a(String str) {
        ezb[] values;
        for (ezb ezbVar : values()) {
            if (str.equals(ezbVar.a)) {
                return ezbVar;
            }
        }
        throw new Exception(rw6.o("TokenBindingStatus ", str, " not supported"));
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
