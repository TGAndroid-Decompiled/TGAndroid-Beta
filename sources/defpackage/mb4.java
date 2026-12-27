package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public enum mb4 implements Parcelable {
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
    
    public static final Parcelable.Creator<mb4> CREATOR = new qrh((byte) 7);
    public final byte a;

    mb4(int i) {
        this.a = i;
    }

    public static mb4 a(int i) {
        mb4[] values;
        for (mb4 mb4Var : values()) {
            if (i == mb4Var.a) {
                return mb4Var;
            }
        }
        Locale locale = Locale.US;
        throw new Exception(kl4.p(i, "Error code ", " is not supported"));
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
