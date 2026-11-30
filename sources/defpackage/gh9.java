package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum gh9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<gh9> CREATOR = new rid((byte) 5);
    public final String a;

    gh9(String str) {
        this.a = str;
    }

    public static gh9 a(String str) {
        gh9[] values;
        for (gh9 gh9Var : values()) {
            if (str.equals(gh9Var.a)) {
                return gh9Var;
            }
        }
        throw new Exception(uv6.o("Resident key requirement ", str, " not supported"));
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
