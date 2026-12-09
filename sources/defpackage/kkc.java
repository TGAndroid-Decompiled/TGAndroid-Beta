package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum kkc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<kkc> CREATOR = new ind((byte) 21);
    public final String a;

    kkc(String str) {
        this.a = str;
    }

    public static kkc a(String str) {
        kkc[] values;
        for (kkc kkcVar : values()) {
            if (str.equals(kkcVar.a)) {
                return kkcVar;
            }
        }
        throw new Exception(bh4.y("User verification requirement ", str, " not supported"));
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
