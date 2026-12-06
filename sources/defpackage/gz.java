package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum gz implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");
    
    public static final Parcelable.Creator<gz> CREATOR = new eed((byte) 26);
    public final String a;

    gz(String str) {
        this.a = str;
    }

    public static gz a(String str) {
        gz[] values;
        for (gz gzVar : values()) {
            if (str.equals(gzVar.a)) {
                return gzVar;
            }
        }
        throw new Exception(xg4.y("Attachment ", str, " not supported"));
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
