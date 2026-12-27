package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum ige implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<ige> CREATOR = new klf((byte) 21);
    public final String a;

    ige(String str) {
        this.a = str;
    }

    public static ige a(String str) {
        ige[] values;
        for (ige igeVar : values()) {
            if (str.equals(igeVar.a)) {
                return igeVar;
            }
        }
        throw new Exception(qz6.n("User verification requirement ", str, " not supported"));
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
