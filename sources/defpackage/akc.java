package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum akc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<akc> CREATOR = new bnd((byte) 21);
    public final String a;

    akc(String str) {
        this.a = str;
    }

    public static akc a(String str) {
        akc[] values;
        for (akc akcVar : values()) {
            if (str.equals(akcVar.a)) {
                return akcVar;
            }
        }
        throw new Exception(ah4.y("User verification requirement ", str, " not supported"));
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
