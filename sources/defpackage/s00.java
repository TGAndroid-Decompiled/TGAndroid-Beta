package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum s00 implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");
    
    public static final Parcelable.Creator<s00> CREATOR = new msd((byte) 26);
    public final String a;

    s00(String str) {
        this.a = str;
    }

    public static s00 a(String str) {
        s00[] values;
        for (s00 s00Var : values()) {
            if (str.equals(s00Var.a)) {
                return s00Var;
            }
        }
        throw new Exception(jz6.n("Attachment ", str, " not supported"));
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
