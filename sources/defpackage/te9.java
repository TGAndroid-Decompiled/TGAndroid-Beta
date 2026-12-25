package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class te9 implements Parcelable {
    te9 EF5;
    public static final te9[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<te9> CREATOR = new u0e((byte) 1);

    public static te9 a(String str) {
        te9[] values;
        for (te9 te9Var : values()) {
            te9Var.getClass();
            if (str.equals("public-key")) {
                return te9Var;
            }
        }
        throw new Exception(jz6.n("PublicKeyCredentialType ", str, " not supported"));
    }

    public static te9 valueOf(String str) {
        return (te9) Enum.valueOf(te9.class, str);
    }

    public static te9[] values() {
        return (te9[]) a.clone();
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
