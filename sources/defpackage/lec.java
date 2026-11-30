package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum lec implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<lec> CREATOR = new zgd((byte) 21);
    public final String a;

    lec(String str) {
        this.a = str;
    }

    public static lec a(String str) {
        lec[] values;
        for (lec lecVar : values()) {
            if (str.equals(lecVar.a)) {
                return lecVar;
            }
        }
        throw new Exception(me4.y("User verification requirement ", str, " not supported"));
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
