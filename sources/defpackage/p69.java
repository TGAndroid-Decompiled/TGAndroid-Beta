package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class p69 implements Parcelable {
    p69 EF5;
    public static final p69[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<p69> CREATOR = new sbg((byte) 1);

    public static p69 a(String str) {
        p69[] values;
        for (p69 p69Var : values()) {
            p69Var.getClass();
            if (str.equals("public-key")) {
                return p69Var;
            }
        }
        throw new Exception(ss6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static p69 valueOf(String str) {
        return (p69) Enum.valueOf(p69.class, str);
    }

    public static p69[] values() {
        return (p69[]) a.clone();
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
