package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum i4c implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<i4c> CREATOR = new fpd((byte) 8);
    public final String a;

    i4c(String str) {
        this.a = str;
    }

    public static i4c a(String str) {
        i4c[] values;
        for (i4c i4cVar : values()) {
            if (str.equals(i4cVar.a)) {
                return i4cVar;
            }
        }
        throw new Exception(jo4.x("TokenBindingStatus ", str, " not supported"));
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
