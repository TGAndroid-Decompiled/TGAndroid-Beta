package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum az implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");
    
    public static final Parcelable.Creator<az> CREATOR = new jcd((byte) 26);
    public final String a;

    az(String str) {
        this.a = str;
    }

    public static az a(String str) {
        az[] values;
        for (az azVar : values()) {
            if (str.equals(azVar.a)) {
                return azVar;
            }
        }
        throw new Exception(ig4.y("Attachment ", str, " not supported"));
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
