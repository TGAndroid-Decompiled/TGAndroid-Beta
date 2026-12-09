package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
public final class sqd extends c4 {
    public static final Parcelable.Creator<sqd> CREATOR = new ind((byte) 24);
    public final lsd a;
    public final int b;
    public final int c;
    public final int d;

    public sqd(lsd lsdVar, int i, int i2, int i3) {
        this.a = lsdVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(zh1 zh1Var) {
        lsd lsdVar = this.a;
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Log.w("ChannelEventParcelable", "Unknown type: " + i);
                        return;
                    }
                    zh1Var.d(lsdVar);
                    return;
                }
                zh1Var.c(lsdVar);
                return;
            }
            zh1Var.b(lsdVar);
            return;
        }
        zh1Var.a(lsdVar);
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
        StringBuilder l = kwb.l("ChannelEventParcelable[, channel=", valueOf, ", type=", str, ", closeReason=");
        l.append(str2);
        l.append(", appErrorCode=");
        l.append(this.d);
        l.append("]");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 2, this.a, i);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        r7f.s(parcel, r);
    }
}
