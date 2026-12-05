package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum m1c implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<m1c> CREATOR = new kmd((byte) 8);
    public final String a;

    m1c(String str) {
        this.a = str;
    }

    public static m1c a(String str) {
        m1c[] values;
        for (m1c m1cVar : values()) {
            if (str.equals(m1cVar.a)) {
                return m1cVar;
            }
        }
        throw new Exception(wx6.o("TokenBindingStatus ", str, " not supported"));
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
