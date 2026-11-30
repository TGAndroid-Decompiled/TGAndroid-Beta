package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class h09 implements Parcelable {
    h09 EF5;
    public static final h09[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<h09> CREATOR = new zgd((byte) 1);

    public static h09 a(String str) {
        h09[] values;
        for (h09 h09Var : values()) {
            h09Var.getClass();
            if (str.equals("public-key")) {
                return h09Var;
            }
        }
        throw new Exception(me4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static h09 valueOf(String str) {
        return (h09) Enum.valueOf(h09.class, str);
    }

    public static h09[] values() {
        return (h09[]) a.clone();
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
