package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum kjc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<kjc> CREATOR = new kmd((byte) 21);
    public final String a;

    kjc(String str) {
        this.a = str;
    }

    public static kjc a(String str) {
        kjc[] values;
        for (kjc kjcVar : values()) {
            if (str.equals(kjcVar.a)) {
                return kjcVar;
            }
        }
        throw new Exception(wx6.o("User verification requirement ", str, " not supported"));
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
