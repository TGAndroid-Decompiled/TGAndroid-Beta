package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum sif implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<sif> CREATOR = new bng((byte) 21);
    public final String a;

    sif(String str) {
        this.a = str;
    }

    public static sif a(String str) {
        sif[] values;
        for (sif sifVar : values()) {
            if (str.equals(sifVar.a)) {
                return sifVar;
            }
        }
        throw new Exception(zo6.o("User verification requirement ", str, " not supported"));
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
