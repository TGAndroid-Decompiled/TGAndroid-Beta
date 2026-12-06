package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum rk9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<rk9> CREATOR = new pmd((byte) 5);
    public final String a;

    rk9(String str) {
        this.a = str;
    }

    public static rk9 a(String str) {
        rk9[] values;
        for (rk9 rk9Var : values()) {
            if (str.equals(rk9Var.a)) {
                return rk9Var;
            }
        }
        throw new Exception(xg4.y("Resident key requirement ", str, " not supported"));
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
