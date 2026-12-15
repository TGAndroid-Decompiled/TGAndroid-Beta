package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum cmc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<cmc> CREATOR = new fpd((byte) 21);
    public final String a;

    cmc(String str) {
        this.a = str;
    }

    public static cmc a(String str) {
        cmc[] values;
        for (cmc cmcVar : values()) {
            if (str.equals(cmcVar.a)) {
                return cmcVar;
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
