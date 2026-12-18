package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum kt9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<kt9> CREATOR = new pzd((byte) 5);
    public final String a;

    kt9(String str) {
        this.a = str;
    }

    public static kt9 a(String str) {
        kt9[] values;
        for (kt9 kt9Var : values()) {
            if (str.equals(kt9Var.a)) {
                return kt9Var;
            }
        }
        throw new Exception(ny6.m("Resident key requirement ", str, " not supported"));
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
