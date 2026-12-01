package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum ki9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<ki9> CREATOR = new ujd((byte) 5);
    public final String a;

    ki9(String str) {
        this.a = str;
    }

    public static ki9 a(String str) {
        ki9[] values;
        for (ki9 ki9Var : values()) {
            if (str.equals(ki9Var.a)) {
                return ki9Var;
            }
        }
        throw new Exception(sw6.o("Resident key requirement ", str, " not supported"));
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
