package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pf9 implements Parcelable {
    pf9 EF5;
    public static final pf9[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<pf9> CREATOR = new klf((byte) 1);

    public static pf9 a(String str) {
        pf9[] values;
        for (pf9 pf9Var : values()) {
            pf9Var.getClass();
            if (str.equals("public-key")) {
                return pf9Var;
            }
        }
        throw new Exception(qz6.n("PublicKeyCredentialType ", str, " not supported"));
    }

    public static pf9 valueOf(String str) {
        return (pf9) Enum.valueOf(pf9.class, str);
    }

    public static pf9[] values() {
        return (pf9[]) a.clone();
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
