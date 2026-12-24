package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum dxc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<dxc> CREATOR = new d2e((byte) 21);
    public final String a;

    dxc(String str) {
        this.a = str;
    }

    public static dxc a(String str) {
        dxc[] values;
        for (dxc dxcVar : values()) {
            if (str.equals(dxcVar.a)) {
                return dxcVar;
            }
        }
        throw new Exception(yz6.m("User verification requirement ", str, " not supported"));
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
