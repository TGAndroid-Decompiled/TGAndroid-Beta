package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u29 implements Parcelable {
    u29 EF5;
    public static final u29[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<u29> CREATOR = new vjd((byte) 1);

    public static u29 a(String str) {
        u29[] values;
        for (u29 u29Var : values()) {
            u29Var.getClass();
            if (str.equals("public-key")) {
                return u29Var;
            }
        }
        throw new Exception(rw6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static u29 valueOf(String str) {
        return (u29) Enum.valueOf(u29.class, str);
    }

    public static u29[] values() {
        return (u29[]) a.clone();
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
