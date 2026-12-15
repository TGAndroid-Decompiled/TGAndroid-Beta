package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum tlc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<tlc> CREATOR = new tod((byte) 21);
    public final String a;

    tlc(String str) {
        this.a = str;
    }

    public static tlc a(String str) {
        tlc[] values;
        for (tlc tlcVar : values()) {
            if (str.equals(tlcVar.a)) {
                return tlcVar;
            }
        }
        throw new Exception(go4.x("User verification requirement ", str, " not supported"));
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
