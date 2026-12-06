package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum rjc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<rjc> CREATOR = new pmd((byte) 21);
    public final String a;

    rjc(String str) {
        this.a = str;
    }

    public static rjc a(String str) {
        rjc[] values;
        for (rjc rjcVar : values()) {
            if (str.equals(rjcVar.a)) {
                return rjcVar;
            }
        }
        throw new Exception(xg4.y("User verification requirement ", str, " not supported"));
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
