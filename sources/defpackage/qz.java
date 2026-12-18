package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum qz implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");
    
    public static final Parcelable.Creator<qz> CREATOR = new ird((byte) 26);
    public final String a;

    qz(String str) {
        this.a = str;
    }

    public static qz a(String str) {
        qz[] values;
        for (qz qzVar : values()) {
            if (str.equals(qzVar.a)) {
                return qzVar;
            }
        }
        throw new Exception(ny6.m("Attachment ", str, " not supported"));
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
