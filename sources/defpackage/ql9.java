package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum ql9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<ql9> CREATOR = new sbg((byte) 5);
    public final String a;

    ql9(String str) {
        this.a = str;
    }

    public static ql9 a(String str) {
        ql9[] values;
        for (ql9 ql9Var : values()) {
            if (str.equals(ql9Var.a)) {
                return ql9Var;
            }
        }
        throw new Exception(ss6.o("Resident key requirement ", str, " not supported"));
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
