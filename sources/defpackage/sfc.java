package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum sfc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<sfc> CREATOR = new rid((byte) 21);
    public final String a;

    sfc(String str) {
        this.a = str;
    }

    public static sfc a(String str) {
        sfc[] values;
        for (sfc sfcVar : values()) {
            if (str.equals(sfcVar.a)) {
                return sfcVar;
            }
        }
        throw new Exception(uv6.o("User verification requirement ", str, " not supported"));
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
