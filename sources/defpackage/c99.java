package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class c99 implements Parcelable {
    c99 EF5;
    public static final c99[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<c99> CREATOR = new psd((byte) 1);

    public static c99 a(String str) {
        c99[] values;
        for (c99 c99Var : values()) {
            c99Var.getClass();
            if (str.equals("public-key")) {
                return c99Var;
            }
        }
        throw new Exception(ho4.x("PublicKeyCredentialType ", str, " not supported"));
    }

    public static c99 valueOf(String str) {
        return (c99) Enum.valueOf(c99.class, str);
    }

    public static c99[] values() {
        return (c99[]) a.clone();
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
