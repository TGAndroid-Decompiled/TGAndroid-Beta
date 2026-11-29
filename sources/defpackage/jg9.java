package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum jg9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<jg9> CREATOR = new lhd((byte) 5);
    public final String a;

    jg9(String str) {
        this.a = str;
    }

    public static jg9 a(String str) {
        jg9[] values;
        for (jg9 jg9Var : values()) {
            if (str.equals(jg9Var.a)) {
                return jg9Var;
            }
        }
        throw new Exception(te4.y("Resident key requirement ", str, " not supported"));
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
