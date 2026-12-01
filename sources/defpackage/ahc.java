package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum ahc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<ahc> CREATOR = new vjd((byte) 21);
    public final String a;

    ahc(String str) {
        this.a = str;
    }

    public static ahc a(String str) {
        ahc[] values;
        for (ahc ahcVar : values()) {
            if (str.equals(ahcVar.a)) {
                return ahcVar;
            }
        }
        throw new Exception(rw6.o("User verification requirement ", str, " not supported"));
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
