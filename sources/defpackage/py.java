package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum py implements Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");
    
    public static final Parcelable.Creator<py> CREATOR = new ujd((byte) 10);
    public final String a;

    py(String str) {
        this.a = str;
    }

    public static py a(String str) {
        py[] values;
        for (py pyVar : values()) {
            if (str.equals(pyVar.a)) {
                return pyVar;
            }
        }
        throw new Exception(sw6.o("Attestation conveyance preference ", str, " not supported"));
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
