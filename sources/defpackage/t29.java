package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class t29 implements Parcelable {
    t29 EF5;
    public static final t29[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<t29> CREATOR = new ujd((byte) 1);

    public static t29 a(String str) {
        t29[] values;
        for (t29 t29Var : values()) {
            t29Var.getClass();
            if (str.equals("public-key")) {
                return t29Var;
            }
        }
        throw new Exception(sw6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static t29 valueOf(String str) {
        return (t29) Enum.valueOf(t29.class, str);
    }

    public static t29[] values() {
        return (t29[]) a.clone();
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
