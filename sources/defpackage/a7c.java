package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum a7c implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<a7c> CREATOR = new psd((byte) 8);
    public final String a;

    a7c(String str) {
        this.a = str;
    }

    public static a7c a(String str) {
        a7c[] values;
        for (a7c a7cVar : values()) {
            if (str.equals(a7cVar.a)) {
                return a7cVar;
            }
        }
        throw new Exception(ho4.x("TokenBindingStatus ", str, " not supported"));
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
