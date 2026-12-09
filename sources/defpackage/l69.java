package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class l69 implements Parcelable {
    l69 EF5;
    public static final l69[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<l69> CREATOR = new ind((byte) 1);

    public static l69 a(String str) {
        l69[] values;
        for (l69 l69Var : values()) {
            l69Var.getClass();
            if (str.equals("public-key")) {
                return l69Var;
            }
        }
        throw new Exception(bh4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static l69 valueOf(String str) {
        return (l69) Enum.valueOf(l69.class, str);
    }

    public static l69[] values() {
        return (l69[]) a.clone();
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
