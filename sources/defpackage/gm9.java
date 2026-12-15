package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum gm9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<gm9> CREATOR = new tod((byte) 5);
    public final String a;

    gm9(String str) {
        this.a = str;
    }

    public static gm9 a(String str) {
        gm9[] values;
        for (gm9 gm9Var : values()) {
            if (str.equals(gm9Var.a)) {
                return gm9Var;
            }
        }
        throw new Exception(go4.x("Resident key requirement ", str, " not supported"));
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
