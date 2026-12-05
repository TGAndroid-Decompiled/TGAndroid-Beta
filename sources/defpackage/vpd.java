package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
public final class vpd extends c4 {
    public static final Parcelable.Creator<vpd> CREATOR = new kmd((byte) 24);
    public final ord a;
    public final int b;
    public final int c;
    public final int d;

    public vpd(ord ordVar, int i, int i2, int i3) {
        this.a = ordVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(ph1 ph1Var) {
        ord ordVar = this.a;
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Log.w("ChannelEventParcelable", "Unknown type: " + i);
                        return;
                    }
                    ph1Var.d(ordVar);
                    return;
                }
                ph1Var.c(ordVar);
                return;
            }
            ph1Var.b(ordVar);
            return;
        }
        ph1Var.a(ordVar);
    }

    public final String toString() {
        String str;
        String str2;
        String valueOf = String.valueOf(this.a);
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = Integer.toString(i);
                    } else {
                        str = "OUTPUT_CLOSED";
                    }
                } else {
                    str = "INPUT_CLOSED";
                }
            } else {
                str = "CHANNEL_CLOSED";
            }
        } else {
            str = "CHANNEL_OPENED";
        }
        int i2 = this.c;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        str2 = Integer.toString(i2);
                    } else {
                        str2 = "CLOSE_REASON_LOCAL_CLOSE";
                    }
                } else {
                    str2 = "CLOSE_REASON_REMOTE_CLOSE";
                }
            } else {
                str2 = "CLOSE_REASON_DISCONNECTED";
            }
        } else {
            str2 = "CLOSE_REASON_NORMAL";
        }
        StringBuilder m = wub.m("ChannelEventParcelable[, channel=", valueOf, ", type=", str, ", closeReason=");
        m.append(str2);
        m.append(", appErrorCode=");
        m.append(this.d);
        m.append("]");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        q6f.s(parcel, r);
    }
}
