package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum vhc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<vhc> CREATOR = new ukd((byte) 21);
    public final String a;

    vhc(String str) {
        this.a = str;
    }

    public static vhc a(String str) {
        vhc[] values;
        for (vhc vhcVar : values()) {
            if (str.equals(vhcVar.a)) {
                return vhcVar;
            }
        }
        throw new Exception(en4.x("User verification requirement ", str, " not supported"));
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
