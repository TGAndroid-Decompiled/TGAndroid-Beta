package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i79 implements Parcelable {
    i79 EF5;
    public static final i79[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<i79> CREATOR = new hpd((byte) 1);

    public static i79 a(String str) {
        i79[] values;
        for (i79 i79Var : values()) {
            i79Var.getClass();
            if (str.equals("public-key")) {
                return i79Var;
            }
        }
        throw new Exception(jo4.x("PublicKeyCredentialType ", str, " not supported"));
    }

    public static i79 valueOf(String str) {
        return (i79) Enum.valueOf(i79.class, str);
    }

    public static i79[] values() {
        return (i79[]) a.clone();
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
