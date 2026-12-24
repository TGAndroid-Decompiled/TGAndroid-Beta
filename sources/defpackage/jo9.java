package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum jo9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<jo9> CREATOR = new psd((byte) 5);
    public final String a;

    jo9(String str) {
        this.a = str;
    }

    public static jo9 a(String str) {
        jo9[] values;
        for (jo9 jo9Var : values()) {
            if (str.equals(jo9Var.a)) {
                return jo9Var;
            }
        }
        throw new Exception(ho4.x("Resident key requirement ", str, " not supported"));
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
