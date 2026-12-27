package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum q00 implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");
    
    public static final Parcelable.Creator<q00> CREATOR = new bdf((byte) 26);
    public final String a;

    q00(String str) {
        this.a = str;
    }

    public static q00 a(String str) {
        q00[] values;
        for (q00 q00Var : values()) {
            if (str.equals(q00Var.a)) {
                return q00Var;
            }
        }
        throw new Exception(qz6.n("Attachment ", str, " not supported"));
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
