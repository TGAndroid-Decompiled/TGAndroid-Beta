package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum sz implements Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");
    
    public static final Parcelable.Creator<sz> CREATOR = new pzd((byte) 10);
    public final String a;

    sz(String str) {
        this.a = str;
    }

    public static sz a(String str) {
        sz[] values;
        for (sz szVar : values()) {
            if (str.equals(szVar.a)) {
                return szVar;
            }
        }
        throw new Exception(ny6.m("Attestation conveyance preference ", str, " not supported"));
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
