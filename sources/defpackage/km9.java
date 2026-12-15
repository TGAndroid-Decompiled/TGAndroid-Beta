package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum km9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<km9> CREATOR = new fpd((byte) 5);
    public final String a;

    km9(String str) {
        this.a = str;
    }

    public static km9 a(String str) {
        km9[] values;
        for (km9 km9Var : values()) {
            if (str.equals(km9Var.a)) {
                return km9Var;
            }
        }
        throw new Exception(jo4.x("Resident key requirement ", str, " not supported"));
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
