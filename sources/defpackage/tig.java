package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
public final class tig extends c4 {
    public static final Parcelable.Creator<tig> CREATOR = new mfg((byte) 24);
    public final nkg a;
    public final int b;
    public final int c;
    public final int d;

    public tig(nkg nkgVar, int i, int i2, int i3) {
        this.a = nkgVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(ci1 ci1Var) {
        nkg nkgVar = this.a;
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Log.w("ChannelEventParcelable", "Unknown type: " + i);
                        return;
                    }
                    ci1Var.d(nkgVar);
                    return;
                }
                ci1Var.c(nkgVar);
                return;
            }
            ci1Var.b(nkgVar);
            return;
        }
        ci1Var.a(nkgVar);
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
        StringBuilder n = mob.n("ChannelEventParcelable[, channel=", valueOf, ", type=", str, ", closeReason=");
        n.append(str2);
        n.append(", appErrorCode=");
        n.append(this.d);
        n.append("]");
        return n.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 2, this.a, i);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        n0i.s(parcel, r);
    }
}
