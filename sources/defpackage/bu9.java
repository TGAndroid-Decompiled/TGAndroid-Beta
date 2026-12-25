package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum bu9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<bu9> CREATOR = new u0e((byte) 5);
    public final String a;

    bu9(String str) {
        this.a = str;
    }

    public static bu9 a(String str) {
        bu9[] values;
        for (bu9 bu9Var : values()) {
            if (str.equals(bu9Var.a)) {
                return bu9Var;
            }
        }
        throw new Exception(jz6.n("Resident key requirement ", str, " not supported"));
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
