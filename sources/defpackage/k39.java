package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k39 implements Parcelable {
    k39 EF5;
    public static final k39[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<k39> CREATOR = new ukd((byte) 1);

    public static k39 a(String str) {
        k39[] values;
        for (k39 k39Var : values()) {
            k39Var.getClass();
            if (str.equals("public-key")) {
                return k39Var;
            }
        }
        throw new Exception(ig4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static k39 valueOf(String str) {
        return (k39) Enum.valueOf(k39.class, str);
    }

    public static k39[] values() {
        return (k39[]) a.clone();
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
