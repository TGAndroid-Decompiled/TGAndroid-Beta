package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum cpe implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<cpe> CREATOR = new sbg((byte) 8);
    public final String a;

    cpe(String str) {
        this.a = str;
    }

    public static cpe a(String str) {
        cpe[] values;
        for (cpe cpeVar : values()) {
            if (str.equals(cpeVar.a)) {
                return cpeVar;
            }
        }
        throw new Exception(ss6.o("TokenBindingStatus ", str, " not supported"));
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
