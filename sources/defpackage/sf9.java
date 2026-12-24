package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sf9 implements Parcelable {
    sf9 EF5;
    public static final sf9[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<sf9> CREATOR = new d2e((byte) 1);

    public static sf9 a(String str) {
        sf9[] values;
        for (sf9 sf9Var : values()) {
            sf9Var.getClass();
            if (str.equals("public-key")) {
                return sf9Var;
            }
        }
        throw new Exception(yz6.m("PublicKeyCredentialType ", str, " not supported"));
    }

    public static sf9 valueOf(String str) {
        return (sf9) Enum.valueOf(sf9.class, str);
    }

    public static sf9[] values() {
        return (sf9[]) a.clone();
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
