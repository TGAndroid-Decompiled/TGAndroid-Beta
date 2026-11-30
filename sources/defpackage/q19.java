package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class q19 implements Parcelable {
    q19 EF5;
    public static final q19[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<q19> CREATOR = new rid((byte) 1);

    public static q19 a(String str) {
        q19[] values;
        for (q19 q19Var : values()) {
            q19Var.getClass();
            if (str.equals("public-key")) {
                return q19Var;
            }
        }
        throw new Exception(uv6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static q19 valueOf(String str) {
        return (q19) Enum.valueOf(q19.class, str);
    }

    public static q19[] values() {
        return (q19[]) a.clone();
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
