package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i89 implements Parcelable {
    i89 EF5;
    public static final i89[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<i89> CREATOR = new mfg((byte) 1);

    public static i89 a(String str) {
        i89[] values;
        for (i89 i89Var : values()) {
            i89Var.getClass();
            if (str.equals("public-key")) {
                return i89Var;
            }
        }
        throw new Exception(zt6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static i89 valueOf(String str) {
        return (i89) Enum.valueOf(i89.class, str);
    }

    public static i89[] values() {
        return (i89[]) a.clone();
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
