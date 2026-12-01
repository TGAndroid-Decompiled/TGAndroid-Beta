package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum czb implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<czb> CREATOR = new ujd((byte) 8);
    public final String a;

    czb(String str) {
        this.a = str;
    }

    public static czb a(String str) {
        czb[] values;
        for (czb czbVar : values()) {
            if (str.equals(czbVar.a)) {
                return czbVar;
            }
        }
        throw new Exception(sw6.o("TokenBindingStatus ", str, " not supported"));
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
