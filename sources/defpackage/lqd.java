package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
public final class lqd extends c4 {
    public static final Parcelable.Creator<lqd> CREATOR = new bnd((byte) 24);
    public final fsd a;
    public final int b;
    public final int c;
    public final int d;

    public lqd(fsd fsdVar, int i, int i2, int i3) {
        this.a = fsdVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(xh1 xh1Var) {
        fsd fsdVar = this.a;
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Log.w("ChannelEventParcelable", "Unknown type: " + i);
                        return;
                    }
                    xh1Var.d(fsdVar);
                    return;
                }
                xh1Var.c(fsdVar);
                return;
            }
            xh1Var.b(fsdVar);
            return;
        }
        xh1Var.a(fsdVar);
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
        StringBuilder l = gwb.l("ChannelEventParcelable[, channel=", valueOf, ", type=", str, ", closeReason=");
        l.append(str2);
        l.append(", appErrorCode=");
        l.append(this.d);
        l.append("]");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 2, this.a, i);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        i7f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        i7f.s(parcel, r);
    }
}
