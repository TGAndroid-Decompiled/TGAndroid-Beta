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
public abstract class gcd extends Binder implements IInterface {
    public final byte a;

    public gcd(String str, byte b) {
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
        int i = utd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, zt5 zt5Var);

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

    public abstract void f(Status status, s74 s74Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        ap createFromParcel;
        boolean z2;
        boolean z3;
        boolean z4;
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
                aed aedVar = (aed) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = vcd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    idd createFromParcel3 = parcel.readInt() == 0 ? null : idd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ap.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            pi0 pi0Var = fcd.l;
                            Log.i(pi0Var.b, pi0Var.b("Verification support info received.", new Object[0]));
                            pi0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            pi0 pi0Var2 = fcd.l;
                            Log.w(pi0Var2.b, pi0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        n8f.a(createFromParcel2, createFromParcel3, aedVar.b);
                        return true;
                    }
                    throw new BadParcelableException(to9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = vcd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    add createFromParcel5 = parcel.readInt() == 0 ? null : add.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ap.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        i8d.b();
                    } else {
                        throw new BadParcelableException(to9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = vcd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    mdd createFromParcel7 = parcel.readInt() == 0 ? null : mdd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ap.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        i8d.b();
                    } else {
                        throw new BadParcelableException(to9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                }
                return false;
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
                zud zudVar = (zud) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = hmd.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        zudVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(to9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                return false;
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
                wue wueVar = (wue) this;
                switch (i) {
                    case 1:
                        wueVar.b.a((Status) otd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) otd.a(parcel, Status.CREATOR);
                        i8d.b();
                        break;
                    case 3:
                        Status status2 = (Status) otd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        i8d.b();
                        break;
                    case 4:
                        Status status3 = (Status) otd.a(parcel, Status.CREATOR);
                        i8d.b();
                        break;
                    case 5:
                        Status status4 = (Status) otd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        i8d.b();
                        break;
                    case 6:
                        Status status5 = (Status) otd.a(parcel, Status.CREATOR);
                        p6e[] p6eVarArr = (p6e[]) parcel.createTypedArray(p6e.CREATOR);
                        i8d.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) otd.a(parcel, DataHolder.CREATOR);
                        i8d.b();
                        break;
                    case 8:
                        Status status6 = (Status) otd.a(parcel, Status.CREATOR);
                        xtd xtdVar = (xtd) otd.a(parcel, xtd.CREATOR);
                        i8d.b();
                        break;
                    case 9:
                        Status status7 = (Status) otd.a(parcel, Status.CREATOR);
                        xtd xtdVar2 = (xtd) otd.a(parcel, xtd.CREATOR);
                        i8d.b();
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
                bw5 bw5Var = (bw5) this;
                TaskCompletionSource taskCompletionSource = bw5Var.c;
                byte b = bw5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) utd.a(parcel, Status.CREATOR);
                        ed8 ed8Var = (ed8) utd.a(parcel, ed8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                n8f.a(status8, ed8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        gg9 gg9Var = (gg9) utd.a(parcel, gg9.CREATOR);
                        a(parcel);
                        ((Status) utd.a(parcel, Status.CREATOR)).getClass();
                        i8d.b();
                        break;
                    case 3:
                        uk2 uk2Var = (uk2) utd.a(parcel, uk2.CREATOR);
                        a(parcel);
                        ((Status) utd.a(parcel, Status.CREATOR)).getClass();
                        i8d.b();
                        break;
                    case 4:
                        fd8 fd8Var = (fd8) utd.a(parcel, fd8.CREATOR);
                        a(parcel);
                        ((Status) utd.a(parcel, Status.CREATOR)).getClass();
                        i8d.b();
                        break;
                    case 5:
                        vf9 vf9Var = (vf9) utd.a(parcel, vf9.CREATOR);
                        a(parcel);
                        ((Status) utd.a(parcel, Status.CREATOR)).getClass();
                        i8d.b();
                        break;
                    case 6:
                        e33 e33Var = (e33) utd.a(parcel, e33.CREATOR);
                        a(parcel);
                        ((Status) utd.a(parcel, Status.CREATOR)).getClass();
                        i8d.b();
                        break;
                    case 7:
                        Status status9 = (Status) utd.a(parcel, Status.CREATOR);
                        y23 y23Var = (y23) utd.a(parcel, y23.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                n8f.a(status9, y23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        uf9 uf9Var = (uf9) utd.a(parcel, uf9.CREATOR);
                        a(parcel);
                        ((Status) utd.a(parcel, Status.CREATOR)).getClass();
                        i8d.b();
                        break;
                    case 9:
                        nk2 nk2Var = (nk2) utd.a(parcel, nk2.CREATOR);
                        a(parcel);
                        ((Status) utd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        nsa nsaVar = (nsa) utd.a(parcel, nsa.CREATOR);
                        a(parcel);
                        ((Status) utd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        ok2 ok2Var = (ok2) utd.a(parcel, ok2.CREATOR);
                        a(parcel);
                        ((Status) utd.a(parcel, Status.CREATOR)).getClass();
                        i8d.b();
                        break;
                    case 12:
                        lt5 lt5Var = (lt5) utd.a(parcel, lt5.CREATOR);
                        a(parcel);
                        ((Status) utd.a(parcel, Status.CREATOR)).getClass();
                        i8d.b();
                        break;
                    case 13:
                        s94 s94Var = (s94) utd.a(parcel, s94.CREATOR);
                        a(parcel);
                        ((Status) utd.a(parcel, Status.CREATOR)).getClass();
                        i8d.b();
                        break;
                    case 14:
                        h53 h53Var = (h53) utd.a(parcel, h53.CREATOR);
                        a(parcel);
                        ((Status) utd.a(parcel, Status.CREATOR)).getClass();
                        i8d.b();
                        break;
                    case 15:
                        kk2 kk2Var = (kk2) utd.a(parcel, kk2.CREATOR);
                        a(parcel);
                        ((Status) utd.a(parcel, Status.CREATOR)).getClass();
                        i8d.b();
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
                hmf hmfVar = (hmf) this;
                if (i == 1) {
                    hmfVar.b.a(new lkf((Status) dud.a(parcel, Status.CREATOR), (xhd) dud.a(parcel, xhd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    i8d.b();
                } else if (i == 3) {
                    Status status10 = (Status) dud.a(parcel, Status.CREATOR);
                    hz9 hz9Var = (hz9) dud.a(parcel, hz9.CREATOR);
                    i8d.b();
                } else if (i == 4) {
                    Status status11 = (Status) dud.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    i8d.b();
                } else if (i == 6) {
                    Status status12 = (Status) dud.a(parcel, Status.CREATOR);
                    ube ubeVar = (ube) dud.a(parcel, ube.CREATOR);
                    i8d.b();
                } else if (i == 8) {
                    Status status13 = (Status) dud.a(parcel, Status.CREATOR);
                    j0e j0eVar = (j0e) dud.a(parcel, j0e.CREATOR);
                    i8d.b();
                } else if (i == 10) {
                    Status status14 = (Status) dud.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    i8d.b();
                } else if (i == 11) {
                    Status status15 = (Status) dud.a(parcel, Status.CREATOR);
                    i8d.b();
                } else if (i == 15) {
                    Status status16 = (Status) dud.a(parcel, Status.CREATOR);
                    kpe kpeVar = (kpe) dud.a(parcel, kpe.CREATOR);
                    i8d.b();
                } else if (i == 16) {
                    Status status17 = (Status) dud.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    i8d.b();
                }
                return false;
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
                if (i == 1) {
                    Status status18 = (Status) cud.a(parcel, Status.CREATOR);
                    zt5 zt5Var = (zt5) cud.a(parcel, zt5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, zt5Var);
                        return true;
                    }
                    throw new BadParcelableException(to9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) cud.a(parcel, Status.CREATOR);
                    s74 s74Var = (s74) cud.a(parcel, s74.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, s74Var);
                        return true;
                    }
                    throw new BadParcelableException(to9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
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
                        MaskedWallet maskedWallet = (MaskedWallet) eud.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) eud.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = eud.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = eud.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) eud.a(parcel, Status.CREATOR);
                        sue sueVar = (sue) eud.a(parcel, sue.CREATOR);
                        Bundle bundle6 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) eud.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) eud.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) eud.a(parcel, Status.CREATOR);
                        c5f c5fVar = (c5f) eud.a(parcel, c5f.CREATOR);
                        Bundle bundle9 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) eud.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) eud.a(parcel, Status.CREATOR);
                        ymd ymdVar = (ymd) eud.a(parcel, ymd.CREATOR);
                        Bundle bundle11 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) eud.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        R((Status) eud.a(parcel, Status.CREATOR), (k88) eud.a(parcel, k88.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) eud.a(parcel, Status.CREATOR);
                        imf imfVar = (imf) eud.a(parcel, imf.CREATOR);
                        Bundle bundle14 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) eud.a(parcel, Status.CREATOR);
                        ddf ddfVar = (ddf) eud.a(parcel, ddf.CREATOR);
                        Bundle bundle15 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) eud.a(parcel, Status.CREATOR);
                        dif difVar = (dif) eud.a(parcel, dif.CREATOR);
                        Bundle bundle16 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) eud.a(parcel, Status.CREATOR);
                        j88 j88Var = (j88) eud.a(parcel, j88.CREATOR);
                        Bundle bundle18 = (Bundle) eud.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, k88 k88Var) {
    }

    public void S(int i, boolean z) {
    }

    public gcd(byte b) {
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
