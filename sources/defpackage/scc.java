package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum scc implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<scc> CREATOR = new pzd((byte) 8);
    public final String a;

    scc(String str) {
        this.a = str;
    }

    public static scc a(String str) {
        scc[] values;
        for (scc sccVar : values()) {
            if (str.equals(sccVar.a)) {
                return sccVar;
            }
        }
        throw new Exception(ny6.m("TokenBindingStatus ", str, " not supported"));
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
