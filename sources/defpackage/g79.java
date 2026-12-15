package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g79 implements Parcelable {
    g79 EF5;
    public static final g79[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<g79> CREATOR = new fpd((byte) 1);

    public static g79 a(String str) {
        g79[] values;
        for (g79 g79Var : values()) {
            g79Var.getClass();
            if (str.equals("public-key")) {
                return g79Var;
            }
        }
        throw new Exception(jo4.x("PublicKeyCredentialType ", str, " not supported"));
    }

    public static g79 valueOf(String str) {
        return (g79) Enum.valueOf(g79.class, str);
    }

    public static g79[] values() {
        return (g79[]) a.clone();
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
