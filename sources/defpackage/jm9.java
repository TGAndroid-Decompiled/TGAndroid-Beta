package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum jm9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<jm9> CREATOR = new dpd((byte) 5);
    public final String a;

    jm9(String str) {
        this.a = str;
    }

    public static jm9 a(String str) {
        jm9[] values;
        for (jm9 jm9Var : values()) {
            if (str.equals(jm9Var.a)) {
                return jm9Var;
            }
        }
        throw new Exception(io4.x("Resident key requirement ", str, " not supported"));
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
