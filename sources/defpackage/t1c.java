package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum t1c implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<t1c> CREATOR = new pmd((byte) 8);
    public final String a;

    t1c(String str) {
        this.a = str;
    }

    public static t1c a(String str) {
        t1c[] values;
        for (t1c t1cVar : values()) {
            if (str.equals(t1cVar.a)) {
                return t1cVar;
            }
        }
        throw new Exception(xg4.y("TokenBindingStatus ", str, " not supported"));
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
