package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum ll9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<ll9> CREATOR = new ind((byte) 5);
    public final String a;

    ll9(String str) {
        this.a = str;
    }

    public static ll9 a(String str) {
        ll9[] values;
        for (ll9 ll9Var : values()) {
            if (str.equals(ll9Var.a)) {
                return ll9Var;
            }
        }
        throw new Exception(bh4.y("Resident key requirement ", str, " not supported"));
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
