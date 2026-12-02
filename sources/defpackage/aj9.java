package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum aj9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<aj9> CREATOR = new vkd((byte) 5);
    public final String a;

    aj9(String str) {
        this.a = str;
    }

    public static aj9 a(String str) {
        aj9[] values;
        for (aj9 aj9Var : values()) {
            if (str.equals(aj9Var.a)) {
                return aj9Var;
            }
        }
        throw new Exception(jg4.y("Resident key requirement ", str, " not supported"));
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
