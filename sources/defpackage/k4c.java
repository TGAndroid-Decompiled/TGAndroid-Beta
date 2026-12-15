package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum k4c implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<k4c> CREATOR = new hpd((byte) 8);
    public final String a;

    k4c(String str) {
        this.a = str;
    }

    public static k4c a(String str) {
        k4c[] values;
        for (k4c k4cVar : values()) {
            if (str.equals(k4cVar.a)) {
                return k4cVar;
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
