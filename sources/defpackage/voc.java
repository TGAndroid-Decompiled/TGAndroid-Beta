package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum voc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<voc> CREATOR = new psd((byte) 21);
    public final String a;

    voc(String str) {
        this.a = str;
    }

    public static voc a(String str) {
        voc[] values;
        for (voc vocVar : values()) {
            if (str.equals(vocVar.a)) {
                return vocVar;
            }
        }
        throw new Exception(ho4.x("User verification requirement ", str, " not supported"));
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
