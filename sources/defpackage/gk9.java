package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum gk9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<gk9> CREATOR = new kmd((byte) 5);
    public final String a;

    gk9(String str) {
        this.a = str;
    }

    public static gk9 a(String str) {
        gk9[] values;
        for (gk9 gk9Var : values()) {
            if (str.equals(gk9Var.a)) {
                return gk9Var;
            }
        }
        throw new Exception(wx6.o("Resident key requirement ", str, " not supported"));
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
