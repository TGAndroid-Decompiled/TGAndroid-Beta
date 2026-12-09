package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum oz implements Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");
    
    public static final Parcelable.Creator<oz> CREATOR = new ind((byte) 10);
    public final String a;

    oz(String str) {
        this.a = str;
    }

    public static oz a(String str) {
        oz[] values;
        for (oz ozVar : values()) {
            if (str.equals(ozVar.a)) {
                return ozVar;
            }
        }
        throw new Exception(bh4.y("Attestation conveyance preference ", str, " not supported"));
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
