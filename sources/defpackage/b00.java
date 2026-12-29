package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum b00 implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");
    
    public static final Parcelable.Creator<b00> CREATOR = new f7g((byte) 26);
    public final String a;

    b00(String str) {
        this.a = str;
    }

    public static b00 a(String str) {
        b00[] values;
        for (b00 b00Var : values()) {
            if (str.equals(b00Var.a)) {
                return b00Var;
            }
        }
        throw new Exception(zt6.o("Attachment ", str, " not supported"));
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
