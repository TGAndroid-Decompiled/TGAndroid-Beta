package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum bv9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<bv9> CREATOR = new d2e((byte) 5);
    public final String a;

    bv9(String str) {
        this.a = str;
    }

    public static bv9 a(String str) {
        bv9[] values;
        for (bv9 bv9Var : values()) {
            if (str.equals(bv9Var.a)) {
                return bv9Var;
            }
        }
        throw new Exception(yz6.m("Resident key requirement ", str, " not supported"));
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
