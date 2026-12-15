package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
public final class nsd extends c4 {
    public static final Parcelable.Creator<nsd> CREATOR = new dpd((byte) 24);
    public final gud a;
    public final int b;
    public final int c;
    public final int d;

    public nsd(gud gudVar, int i, int i2, int i3) {
        this.a = gudVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(ai1 ai1Var) {
        gud gudVar = this.a;
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Log.w("ChannelEventParcelable", "Unknown type: " + i);
                        return;
                    }
                    ai1Var.d(gudVar);
                    return;
                }
                ai1Var.c(gudVar);
                return;
            }
            ai1Var.b(gudVar);
            return;
        }
        ai1Var.a(gudVar);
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
        StringBuilder l = j4c.l("ChannelEventParcelable[, channel=", valueOf, ", type=", str, ", closeReason=");
        l.append(str2);
        l.append(", appErrorCode=");
        l.append(this.d);
        l.append("]");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 2, this.a, i);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m9f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        m9f.s(parcel, r);
    }
}
