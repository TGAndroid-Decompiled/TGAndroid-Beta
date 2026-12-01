package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class q29 implements Parcelable {
    q29 EF5;
    public static final q29[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<q29> CREATOR = new rjd((byte) 1);

    public static q29 a(String str) {
        q29[] values;
        for (q29 q29Var : values()) {
            q29Var.getClass();
            if (str.equals("public-key")) {
                return q29Var;
            }
        }
        throw new Exception(rw6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static q29 valueOf(String str) {
        return (q29) Enum.valueOf(q29.class, str);
    }

    public static q29[] values() {
        return (q29[]) a.clone();
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final String toString() {
        return "public-key";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString("public-key");
    }
}
