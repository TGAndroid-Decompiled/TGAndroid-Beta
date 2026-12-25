package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum uvc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<uvc> CREATOR = new u0e((byte) 21);
    public final String a;

    uvc(String str) {
        this.a = str;
    }

    public static uvc a(String str) {
        uvc[] values;
        for (uvc uvcVar : values()) {
            if (str.equals(uvcVar.a)) {
                return uvcVar;
            }
        }
        throw new Exception(jz6.n("User verification requirement ", str, " not supported"));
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
