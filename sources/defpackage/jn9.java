package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum jn9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<jn9> CREATOR = new mfg((byte) 5);
    public final String a;

    jn9(String str) {
        this.a = str;
    }

    public static jn9 a(String str) {
        jn9[] values;
        for (jn9 jn9Var : values()) {
            if (str.equals(jn9Var.a)) {
                return jn9Var;
            }
        }
        throw new Exception(zt6.o("Resident key requirement ", str, " not supported"));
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
