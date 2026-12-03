package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum uhc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<uhc> CREATOR = new ukd((byte) 21);
    public final String a;

    uhc(String str) {
        this.a = str;
    }

    public static uhc a(String str) {
        uhc[] values;
        for (uhc uhcVar : values()) {
            if (str.equals(uhcVar.a)) {
                return uhcVar;
            }
        }
        throw new Exception(ig4.y("User verification requirement ", str, " not supported"));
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
