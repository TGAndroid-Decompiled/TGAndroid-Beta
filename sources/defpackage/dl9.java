package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum dl9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<dl9> CREATOR = new bnd((byte) 5);
    public final String a;

    dl9(String str) {
        this.a = str;
    }

    public static dl9 a(String str) {
        dl9[] values;
        for (dl9 dl9Var : values()) {
            if (str.equals(dl9Var.a)) {
                return dl9Var;
            }
        }
        throw new Exception(ah4.y("Resident key requirement ", str, " not supported"));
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
