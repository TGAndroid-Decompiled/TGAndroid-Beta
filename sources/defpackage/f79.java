package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class f79 implements Parcelable {
    f79 EF5;
    public static final f79[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<f79> CREATOR = new dpd((byte) 1);

    public static f79 a(String str) {
        f79[] values;
        for (f79 f79Var : values()) {
            f79Var.getClass();
            if (str.equals("public-key")) {
                return f79Var;
            }
        }
        throw new Exception(io4.x("PublicKeyCredentialType ", str, " not supported"));
    }

    public static f79 valueOf(String str) {
        return (f79) Enum.valueOf(f79.class, str);
    }

    public static f79[] values() {
        return (f79[]) a.clone();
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
