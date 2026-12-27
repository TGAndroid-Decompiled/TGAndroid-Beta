package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum byd implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<byd> CREATOR = new klf((byte) 8);
    public final String a;

    byd(String str) {
        this.a = str;
    }

    public static byd a(String str) {
        byd[] values;
        for (byd bydVar : values()) {
            if (str.equals(bydVar.a)) {
                return bydVar;
            }
        }
        throw new Exception(qz6.n("TokenBindingStatus ", str, " not supported"));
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
