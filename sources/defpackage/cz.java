package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum cz implements Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");
    
    public static final Parcelable.Creator<cz> CREATOR = new ukd((byte) 10);
    public final String a;

    cz(String str) {
        this.a = str;
    }

    public static cz a(String str) {
        cz[] values;
        for (cz czVar : values()) {
            if (str.equals(czVar.a)) {
                return czVar;
            }
        }
        throw new Exception(ig4.y("Attestation conveyance preference ", str, " not supported"));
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
