package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class b69 implements Parcelable {
    b69 EF5;
    public static final b69[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<b69> CREATOR = new bnd((byte) 1);

    public static b69 a(String str) {
        b69[] values;
        for (b69 b69Var : values()) {
            b69Var.getClass();
            if (str.equals("public-key")) {
                return b69Var;
            }
        }
        throw new Exception(ah4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static b69 valueOf(String str) {
        return (b69) Enum.valueOf(b69.class, str);
    }

    public static b69[] values() {
        return (b69[]) a.clone();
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
