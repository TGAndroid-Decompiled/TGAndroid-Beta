package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum amc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<amc> CREATOR = new dpd((byte) 21);
    public final String a;

    amc(String str) {
        this.a = str;
    }

    public static amc a(String str) {
        amc[] values;
        for (amc amcVar : values()) {
            if (str.equals(amcVar.a)) {
                return amcVar;
            }
        }
        throw new Exception(io4.x("User verification requirement ", str, " not supported"));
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
