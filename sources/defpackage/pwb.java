package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum pwb implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<pwb> CREATOR = new zgd((byte) 8);
    public final String a;

    pwb(String str) {
        this.a = str;
    }

    public static pwb a(String str) {
        pwb[] values;
        for (pwb pwbVar : values()) {
            if (str.equals(pwbVar.a)) {
                return pwbVar;
            }
        }
        throw new Exception(me4.y("TokenBindingStatus ", str, " not supported"));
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
