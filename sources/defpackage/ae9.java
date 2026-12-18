package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ae9 implements Parcelable {
    ae9 EF5;
    public static final ae9[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<ae9> CREATOR = new pzd((byte) 1);

    public static ae9 a(String str) {
        ae9[] values;
        for (ae9 ae9Var : values()) {
            ae9Var.getClass();
            if (str.equals("public-key")) {
                return ae9Var;
            }
        }
        throw new Exception(ny6.m("PublicKeyCredentialType ", str, " not supported"));
    }

    public static ae9 valueOf(String str) {
        return (ae9) Enum.valueOf(ae9.class, str);
    }

    public static ae9[] values() {
        return (ae9[]) a.clone();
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
