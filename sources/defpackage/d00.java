package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum d00 implements Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");
    
    public static final Parcelable.Creator<d00> CREATOR = new mfg((byte) 10);
    public final String a;

    d00(String str) {
        this.a = str;
    }

    public static d00 a(String str) {
        d00[] values;
        for (d00 d00Var : values()) {
            if (str.equals(d00Var.a)) {
                return d00Var;
            }
        }
        throw new Exception(zt6.o("Attestation conveyance preference ", str, " not supported"));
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
