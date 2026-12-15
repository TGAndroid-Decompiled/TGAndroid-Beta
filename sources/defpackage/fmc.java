package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum fmc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<fmc> CREATOR = new hpd((byte) 21);
    public final String a;

    fmc(String str) {
        this.a = str;
    }

    public static fmc a(String str) {
        fmc[] values;
        for (fmc fmcVar : values()) {
            if (str.equals(fmcVar.a)) {
                return fmcVar;
            }
        }
        throw new Exception(jo4.x("User verification requirement ", str, " not supported"));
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
