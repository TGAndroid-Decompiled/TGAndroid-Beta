package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class l39 implements Parcelable {
    l39 EF5;
    public static final l39[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<l39> CREATOR = new vkd((byte) 1);

    public static l39 a(String str) {
        l39[] values;
        for (l39 l39Var : values()) {
            l39Var.getClass();
            if (str.equals("public-key")) {
                return l39Var;
            }
        }
        throw new Exception(jg4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static l39 valueOf(String str) {
        return (l39) Enum.valueOf(l39.class, str);
    }

    public static l39[] values() {
        return (l39[]) a.clone();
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
