package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum kz implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");
    
    public static final Parcelable.Creator<kz> CREATOR = new qed((byte) 26);
    public final String a;

    kz(String str) {
        this.a = str;
    }

    public static kz a(String str) {
        kz[] values;
        for (kz kzVar : values()) {
            if (str.equals(kzVar.a)) {
                return kzVar;
            }
        }
        throw new Exception(ah4.y("Attachment ", str, " not supported"));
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
