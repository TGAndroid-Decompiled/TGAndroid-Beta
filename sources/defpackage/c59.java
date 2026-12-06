package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class c59 implements Parcelable {
    c59 EF5;
    public static final c59[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<c59> CREATOR = new pmd((byte) 1);

    public static c59 a(String str) {
        c59[] values;
        for (c59 c59Var : values()) {
            c59Var.getClass();
            if (str.equals("public-key")) {
                return c59Var;
            }
        }
        throw new Exception(xg4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static c59 valueOf(String str) {
        return (c59) Enum.valueOf(c59.class, str);
    }

    public static c59[] values() {
        return (c59[]) a.clone();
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
