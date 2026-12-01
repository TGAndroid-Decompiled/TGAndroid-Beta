package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum ugc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<ugc> CREATOR = new rjd((byte) 21);
    public final String a;

    ugc(String str) {
        this.a = str;
    }

    public static ugc a(String str) {
        ugc[] values;
        for (ugc ugcVar : values()) {
            if (str.equals(ugcVar.a)) {
                return ugcVar;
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
