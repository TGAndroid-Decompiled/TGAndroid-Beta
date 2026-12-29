package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum paf implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<paf> CREATOR = new mfg((byte) 21);
    public final String a;

    paf(String str) {
        this.a = str;
    }

    public static paf a(String str) {
        paf[] values;
        for (paf pafVar : values()) {
            if (str.equals(pafVar.a)) {
                return pafVar;
            }
        }
        throw new Exception(zt6.o("User verification requirement ", str, " not supported"));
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
