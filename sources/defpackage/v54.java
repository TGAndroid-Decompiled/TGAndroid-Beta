package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public enum v54 implements Parcelable {
    NOT_SUPPORTED_ERR(9),
    INVALID_STATE_ERR(11),
    SECURITY_ERR(18),
    NETWORK_ERR(19),
    ABORT_ERR(20),
    TIMEOUT_ERR(23),
    ENCODING_ERR(27),
    UNKNOWN_ERR(28),
    CONSTRAINT_ERR(29),
    DATA_ERR(30),
    NOT_ALLOWED_ERR(35),
    ATTESTATION_NOT_PRIVATE_ERR(36);
    
    public static final Parcelable.Creator<v54> CREATOR = new wnf((byte) 7);
    public final byte a;

    v54(int i) {
        this.a = i;
    }

    public static v54 a(int i) {
        v54[] values;
        for (v54 v54Var : values()) {
            if (i == v54Var.a) {
                return v54Var;
            }
        }
        Locale locale = Locale.US;
        throw new Exception(te4.n(i, "Error code ", " is not supported"));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
    }
}
