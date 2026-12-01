package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum ny implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");
    
    public static final Parcelable.Creator<ny> CREATOR = new hbd((byte) 26);
    public final String a;

    ny(String str) {
        this.a = str;
    }

    public static ny a(String str) {
        ny[] values;
        for (ny nyVar : values()) {
            if (str.equals(nyVar.a)) {
                return nyVar;
            }
        }
        throw new Exception(rw6.o("Attachment ", str, " not supported"));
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
