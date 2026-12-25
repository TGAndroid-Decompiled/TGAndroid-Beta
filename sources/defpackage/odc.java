package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum odc implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<odc> CREATOR = new u0e((byte) 8);
    public final String a;

    odc(String str) {
        this.a = str;
    }

    public static odc a(String str) {
        odc[] values;
        for (odc odcVar : values()) {
            if (str.equals(odcVar.a)) {
                return odcVar;
            }
        }
        throw new Exception(jz6.n("TokenBindingStatus ", str, " not supported"));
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
