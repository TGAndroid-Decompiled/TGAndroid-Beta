package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class c79 implements Parcelable {
    c79 EF5;
    public static final c79[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<c79> CREATOR = new tod((byte) 1);

    public static c79 a(String str) {
        c79[] values;
        for (c79 c79Var : values()) {
            c79Var.getClass();
            if (str.equals("public-key")) {
                return c79Var;
            }
        }
        throw new Exception(go4.x("PublicKeyCredentialType ", str, " not supported"));
    }

    public static c79 valueOf(String str) {
        return (c79) Enum.valueOf(c79.class, str);
    }

    public static c79[] values() {
        return (c79[]) a.clone();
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
