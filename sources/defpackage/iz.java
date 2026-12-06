package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum iz implements Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");
    
    public static final Parcelable.Creator<iz> CREATOR = new pmd((byte) 10);
    public final String a;

    iz(String str) {
        this.a = str;
    }

    public static iz a(String str) {
        iz[] values;
        for (iz izVar : values()) {
            if (str.equals(izVar.a)) {
                return izVar;
            }
        }
        throw new Exception(xg4.y("Attestation conveyance preference ", str, " not supported"));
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
