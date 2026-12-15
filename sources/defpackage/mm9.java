package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum mm9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<mm9> CREATOR = new hpd((byte) 5);
    public final String a;

    mm9(String str) {
        this.a = str;
    }

    public static mm9 a(String str) {
        mm9[] values;
        for (mm9 mm9Var : values()) {
            if (str.equals(mm9Var.a)) {
                return mm9Var;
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
