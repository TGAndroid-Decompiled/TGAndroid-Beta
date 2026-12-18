package defpackage;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.wallet.FullWallet;
import com.google.android.gms.wallet.MaskedWallet;
public abstract class jpd extends Binder implements IInterface {
    public final byte a;

    public jpd(String str, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                attachInterface(this, str);
                return;
            case 3:
            case 5:
            case 7:
            case 10:
            case 11:
            default:
                attachInterface(this, str);
                return;
            case 4:
                attachInterface(this, str);
                return;
            case 6:
                attachInterface(this, str);
                return;
            case 8:
                attachInterface(this, str);
                return;
            case 9:
                attachInterface(this, str);
                return;
            case 12:
                attachInterface(this, str);
                return;
        }
    }

    public static void a(Parcel parcel) {
        int i = s6e.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, x06 x06Var);

    @Override
    public final IBinder asBinder() {
        byte b = this.a;
        return this;
    }

    public abstract boolean b(int i, Parcel parcel, Parcel parcel2);

    public abstract boolean c(int i, Parcel parcel, Parcel parcel2);

    public boolean d(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    public abstract boolean e(Parcel parcel, int i);

    public abstract void f(Status status, jb4 jb4Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        Status createFromParcel;
        lqd createFromParcel2;
        Status createFromParcel3;
        dqd createFromParcel4;
        Status createFromParcel5;
        pqd createFromParcel6;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                if (i > 16777215) {
                    z = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z = false;
                }
                if (z) {
                    return true;
                }
                drd drdVar = (drd) this;
                jp jpVar = null;
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            Parcelable.Creator<Status> creator = Status.CREATOR;
                            int i3 = ypd.a;
                            if (parcel.readInt() == 0) {
                                createFromParcel5 = null;
                            } else {
                                createFromParcel5 = creator.createFromParcel(parcel);
                            }
                            Status status = createFromParcel5;
                            Parcelable.Creator<pqd> creator2 = pqd.CREATOR;
                            if (parcel.readInt() == 0) {
                                createFromParcel6 = null;
                            } else {
                                createFromParcel6 = creator2.createFromParcel(parcel);
                            }
                            Parcelable.Creator<jp> creator3 = jp.CREATOR;
                            if (parcel.readInt() != 0) {
                                jpVar = creator3.createFromParcel(parcel);
                            }
                            int dataAvail = parcel.dataAvail();
                            if (dataAvail <= 0) {
                                status.getClass();
                                hpd.a();
                            } else {
                                throw new BadParcelableException(le9.l(dataAvail, "Parcel data not fully consumed, unread size: "));
                            }
                        }
                    } else {
                        Parcelable.Creator<Status> creator4 = Status.CREATOR;
                        int i4 = ypd.a;
                        if (parcel.readInt() == 0) {
                            createFromParcel3 = null;
                        } else {
                            createFromParcel3 = creator4.createFromParcel(parcel);
                        }
                        Status status2 = createFromParcel3;
                        Parcelable.Creator<dqd> creator5 = dqd.CREATOR;
                        if (parcel.readInt() == 0) {
                            createFromParcel4 = null;
                        } else {
                            createFromParcel4 = creator5.createFromParcel(parcel);
                        }
                        Parcelable.Creator<jp> creator6 = jp.CREATOR;
                        if (parcel.readInt() != 0) {
                            jpVar = creator6.createFromParcel(parcel);
                        }
                        int dataAvail2 = parcel.dataAvail();
                        if (dataAvail2 <= 0) {
                            status2.getClass();
                            hpd.a();
                        } else {
                            throw new BadParcelableException(le9.l(dataAvail2, "Parcel data not fully consumed, unread size: "));
                        }
                    }
                    return false;
                }
                Parcelable.Creator<Status> creator7 = Status.CREATOR;
                int i5 = ypd.a;
                if (parcel.readInt() == 0) {
                    createFromParcel = null;
                } else {
                    createFromParcel = creator7.createFromParcel(parcel);
                }
                Status status3 = createFromParcel;
                Parcelable.Creator<lqd> creator8 = lqd.CREATOR;
                if (parcel.readInt() == 0) {
                    createFromParcel2 = null;
                } else {
                    createFromParcel2 = creator8.createFromParcel(parcel);
                }
                lqd lqdVar = createFromParcel2;
                Parcelable.Creator<jp> creator9 = jp.CREATOR;
                if (parcel.readInt() != 0) {
                    jpVar = creator9.createFromParcel(parcel);
                }
                int dataAvail3 = parcel.dataAvail();
                if (dataAvail3 <= 0) {
                    status3.getClass();
                    if (status3.b() && lqdVar != null) {
                        hj0 hj0Var = ipd.l;
                        Log.i(hj0Var.b, hj0Var.b("Verification support info received.", new Object[0]));
                        hj0Var.a("result: " + lqdVar, new Object[0]);
                    } else {
                        hj0 hj0Var2 = ipd.l;
                        Log.w(hj0Var2.b, hj0Var2.b("Failed to get verification support info. Status: " + status3, new Object[0]));
                    }
                    amf.a(status3, lqdVar, drdVar.b);
                    return true;
                }
                throw new BadParcelableException(le9.l(dataAvail3, "Parcel data not fully consumed, unread size: "));
            case 1:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return b(i, parcel, parcel2);
            case 2:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return c(i, parcel, parcel2);
            case 3:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                x7e x7eVar = (x7e) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = hzd.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 <= 0) {
                    x7eVar.b.a(Integer.valueOf(readInt));
                    return true;
                }
                throw new BadParcelableException(le9.l(dataAvail4, "Parcel data not fully consumed, unread size: "));
            case 4:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return d(i, parcel, parcel2);
            case 5:
                if (i > 16777215) {
                    z2 = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z2 = false;
                }
                if (z2) {
                    return true;
                }
                v7f v7fVar = (v7f) this;
                switch (i) {
                    case 1:
                        v7fVar.b.a((Status) m6e.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status4 = (Status) m6e.a(parcel, Status.CREATOR);
                        hpd.a();
                        break;
                    case 3:
                        Status status5 = (Status) m6e.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        hpd.a();
                        break;
                    case 4:
                        Status status6 = (Status) m6e.a(parcel, Status.CREATOR);
                        hpd.a();
                        break;
                    case 5:
                        Status status7 = (Status) m6e.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        hpd.a();
                        break;
                    case 6:
                        Status status8 = (Status) m6e.a(parcel, Status.CREATOR);
                        nje[] njeVarArr = (nje[]) parcel.createTypedArray(nje.CREATOR);
                        hpd.a();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) m6e.a(parcel, DataHolder.CREATOR);
                        hpd.a();
                        break;
                    case 8:
                        Status status9 = (Status) m6e.a(parcel, Status.CREATOR);
                        v6e v6eVar = (v6e) m6e.a(parcel, v6e.CREATOR);
                        hpd.a();
                        break;
                    case 9:
                        Status status10 = (Status) m6e.a(parcel, Status.CREATOR);
                        v6e v6eVar2 = (v6e) m6e.a(parcel, v6e.CREATOR);
                        hpd.a();
                        break;
                }
                return false;
            case 6:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return d(i, parcel, parcel2);
            case 7:
                if (i > 16777215) {
                    z3 = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z3 = false;
                }
                if (z3) {
                    return true;
                }
                h36 h36Var = (h36) this;
                TaskCompletionSource taskCompletionSource = h36Var.c;
                byte b = h36Var.b;
                switch (i) {
                    case 1:
                        Status status11 = (Status) s6e.a(parcel, Status.CREATOR);
                        yl8 yl8Var = (yl8) s6e.a(parcel, yl8.CREATOR);
                        a(parcel);
                        status11.getClass();
                        switch (b) {
                            case 1:
                                amf.a(status11, yl8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        fp9 fp9Var = (fp9) s6e.a(parcel, fp9.CREATOR);
                        a(parcel);
                        ((Status) s6e.a(parcel, Status.CREATOR)).getClass();
                        hpd.a();
                        break;
                    case 3:
                        nm2 nm2Var = (nm2) s6e.a(parcel, nm2.CREATOR);
                        a(parcel);
                        ((Status) s6e.a(parcel, Status.CREATOR)).getClass();
                        hpd.a();
                        break;
                    case 4:
                        zl8 zl8Var = (zl8) s6e.a(parcel, zl8.CREATOR);
                        a(parcel);
                        ((Status) s6e.a(parcel, Status.CREATOR)).getClass();
                        hpd.a();
                        break;
                    case 5:
                        to9 to9Var = (to9) s6e.a(parcel, to9.CREATOR);
                        a(parcel);
                        ((Status) s6e.a(parcel, Status.CREATOR)).getClass();
                        hpd.a();
                        break;
                    case 6:
                        z43 z43Var = (z43) s6e.a(parcel, z43.CREATOR);
                        a(parcel);
                        ((Status) s6e.a(parcel, Status.CREATOR)).getClass();
                        hpd.a();
                        break;
                    case 7:
                        Status status12 = (Status) s6e.a(parcel, Status.CREATOR);
                        u43 u43Var = (u43) s6e.a(parcel, u43.CREATOR);
                        a(parcel);
                        status12.getClass();
                        switch (b) {
                            case 0:
                                amf.a(status12, u43Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        so9 so9Var = (so9) s6e.a(parcel, so9.CREATOR);
                        a(parcel);
                        ((Status) s6e.a(parcel, Status.CREATOR)).getClass();
                        hpd.a();
                        break;
                    case 9:
                        gm2 gm2Var = (gm2) s6e.a(parcel, gm2.CREATOR);
                        a(parcel);
                        ((Status) s6e.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        l2b l2bVar = (l2b) s6e.a(parcel, l2b.CREATOR);
                        a(parcel);
                        ((Status) s6e.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        hm2 hm2Var = (hm2) s6e.a(parcel, hm2.CREATOR);
                        a(parcel);
                        ((Status) s6e.a(parcel, Status.CREATOR)).getClass();
                        hpd.a();
                        break;
                    case 12:
                        h06 h06Var = (h06) s6e.a(parcel, h06.CREATOR);
                        a(parcel);
                        ((Status) s6e.a(parcel, Status.CREATOR)).getClass();
                        hpd.a();
                        break;
                    case 13:
                        sd4 sd4Var = (sd4) s6e.a(parcel, sd4.CREATOR);
                        a(parcel);
                        ((Status) s6e.a(parcel, Status.CREATOR)).getClass();
                        hpd.a();
                        break;
                    case 14:
                        c73 c73Var = (c73) s6e.a(parcel, c73.CREATOR);
                        a(parcel);
                        ((Status) s6e.a(parcel, Status.CREATOR)).getClass();
                        hpd.a();
                        break;
                    case 15:
                        dm2 dm2Var = (dm2) s6e.a(parcel, dm2.CREATOR);
                        a(parcel);
                        ((Status) s6e.a(parcel, Status.CREATOR)).getClass();
                        hpd.a();
                        break;
                }
                return false;
            case 8:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return e(parcel, i);
            case 9:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return d(i, parcel, parcel2);
            case 10:
            default:
                return super.onTransact(i, parcel, parcel2, i2);
            case 11:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                ezf ezfVar = (ezf) this;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 6) {
                                    if (i != 8) {
                                        if (i != 10) {
                                            if (i != 11) {
                                                if (i != 15) {
                                                    if (i == 16) {
                                                        Status status13 = (Status) b7e.a(parcel, Status.CREATOR);
                                                        parcel.readString();
                                                        parcel.readInt();
                                                        hpd.a();
                                                    }
                                                } else {
                                                    Status status14 = (Status) b7e.a(parcel, Status.CREATOR);
                                                    i2f i2fVar = (i2f) b7e.a(parcel, i2f.CREATOR);
                                                    hpd.a();
                                                }
                                            } else {
                                                Status status15 = (Status) b7e.a(parcel, Status.CREATOR);
                                                hpd.a();
                                            }
                                        } else {
                                            Status status16 = (Status) b7e.a(parcel, Status.CREATOR);
                                            parcel.readInt();
                                            hpd.a();
                                        }
                                    } else {
                                        Status status17 = (Status) b7e.a(parcel, Status.CREATOR);
                                        gde gdeVar = (gde) b7e.a(parcel, gde.CREATOR);
                                        hpd.a();
                                    }
                                } else {
                                    Status status18 = (Status) b7e.a(parcel, Status.CREATOR);
                                    soe soeVar = (soe) b7e.a(parcel, soe.CREATOR);
                                    hpd.a();
                                }
                            } else {
                                Status status19 = (Status) b7e.a(parcel, Status.CREATOR);
                                parcel.readInt();
                                hpd.a();
                            }
                        } else {
                            Status status20 = (Status) b7e.a(parcel, Status.CREATOR);
                            r8a r8aVar = (r8a) b7e.a(parcel, r8a.CREATOR);
                            hpd.a();
                        }
                    } else {
                        parcel.readString();
                        hpd.a();
                    }
                    return false;
                }
                ezfVar.b.a(new ixf((Status) b7e.a(parcel, Status.CREATOR), (dvd) b7e.a(parcel, dvd.CREATOR)));
                return true;
            case 12:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return d(i, parcel, parcel2);
            case 13:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    Status status21 = (Status) a7e.a(parcel, Status.CREATOR);
                    jb4 jb4Var = (jb4) a7e.a(parcel, jb4.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        f(status21, jb4Var);
                        return true;
                    }
                    throw new BadParcelableException(le9.l(dataAvail5, "Parcel data not fully consumed, unread size: "));
                }
                Status status22 = (Status) a7e.a(parcel, Status.CREATOR);
                x06 x06Var = (x06) a7e.a(parcel, x06.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 <= 0) {
                    P(status22, x06Var);
                    return true;
                }
                throw new BadParcelableException(le9.l(dataAvail6, "Parcel data not fully consumed, unread size: "));
            case 14:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                switch (i) {
                    case 1:
                        parcel.readInt();
                        MaskedWallet maskedWallet = (MaskedWallet) c7e.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) c7e.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = c7e.a;
                        if (parcel.readInt() != 0) {
                            z4 = true;
                        }
                        Bundle bundle3 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = c7e.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status23 = (Status) c7e.a(parcel, Status.CREATOR);
                        r7f r7fVar = (r7f) c7e.a(parcel, r7f.CREATOR);
                        Bundle bundle6 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status24 = (Status) c7e.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status25 = (Status) c7e.a(parcel, Status.CREATOR);
                        if (parcel.readInt() != 0) {
                            z4 = true;
                        }
                        Bundle bundle8 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        Q(status25, z4);
                        return true;
                    case 10:
                        Status status26 = (Status) c7e.a(parcel, Status.CREATOR);
                        bif bifVar = (bif) c7e.a(parcel, bif.CREATOR);
                        Bundle bundle9 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status27 = (Status) c7e.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status28 = (Status) c7e.a(parcel, Status.CREATOR);
                        yzd yzdVar = (yzd) c7e.a(parcel, yzd.CREATOR);
                        Bundle bundle11 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status29 = (Status) c7e.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        R((Status) c7e.a(parcel, Status.CREATOR), (eh8) c7e.a(parcel, eh8.CREATOR));
                        return true;
                    case 15:
                        Status status30 = (Status) c7e.a(parcel, Status.CREATOR);
                        fzf fzfVar = (fzf) c7e.a(parcel, fzf.CREATOR);
                        Bundle bundle14 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status31 = (Status) c7e.a(parcel, Status.CREATOR);
                        aqf aqfVar = (aqf) c7e.a(parcel, aqf.CREATOR);
                        Bundle bundle15 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status32 = (Status) c7e.a(parcel, Status.CREATOR);
                        bvf bvfVar = (bvf) c7e.a(parcel, bvf.CREATOR);
                        Bundle bundle16 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status33 = (Status) c7e.a(parcel, Status.CREATOR);
                        dh8 dh8Var = (dh8) c7e.a(parcel, dh8.CREATOR);
                        Bundle bundle18 = (Bundle) c7e.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, eh8 eh8Var) {
    }

    public void S(int i, boolean z) {
    }

    public jpd(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                attachInterface(this, "com.google.android.gms.wallet.internal.IWalletServiceCallbacks");
                return;
            default:
                attachInterface(this, "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseCallbacks");
                return;
        }
    }
}
