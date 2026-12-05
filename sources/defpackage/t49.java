package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class t49 implements Parcelable {
    t49 EF5;
    public static final t49[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<t49> CREATOR = new kmd((byte) 1);

    public static t49 a(String str) {
        t49[] values;
        for (t49 t49Var : values()) {
            t49Var.getClass();
            if (str.equals("public-key")) {
                return t49Var;
            }
        }
        throw new Exception(wx6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static t49 valueOf(String str) {
        return (t49) Enum.valueOf(t49.class, str);
    }

    public static t49[] values() {
        return (t49[]) a.clone();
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
