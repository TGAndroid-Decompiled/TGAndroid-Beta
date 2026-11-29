package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class p09 implements Parcelable {
    p09 EF5;
    public static final p09[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<p09> CREATOR = new lhd((byte) 1);

    public static p09 a(String str) {
        p09[] values;
        for (p09 p09Var : values()) {
            p09Var.getClass();
            if (str.equals("public-key")) {
                return p09Var;
            }
        }
        throw new Exception(te4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static p09 valueOf(String str) {
        return (p09) Enum.valueOf(p09.class, str);
    }

    public static p09[] values() {
        return (p09[]) a.clone();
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
