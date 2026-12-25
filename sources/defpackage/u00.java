package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum u00 implements Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");
    
    public static final Parcelable.Creator<u00> CREATOR = new u0e((byte) 10);
    public final String a;

    u00(String str) {
        this.a = str;
    }

    public static u00 a(String str) {
        u00[] values;
        for (u00 u00Var : values()) {
            if (str.equals(u00Var.a)) {
                return u00Var;
            }
        }
        throw new Exception(jz6.n("Attestation conveyance preference ", str, " not supported"));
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
