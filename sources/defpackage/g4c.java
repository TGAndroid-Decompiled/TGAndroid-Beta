package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum g4c implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<g4c> CREATOR = new dpd((byte) 8);
    public final String a;

    g4c(String str) {
        this.a = str;
    }

    public static g4c a(String str) {
        g4c[] values;
        for (g4c g4cVar : values()) {
            if (str.equals(g4cVar.a)) {
                return g4cVar;
            }
        }
        throw new Exception(io4.x("TokenBindingStatus ", str, " not supported"));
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
