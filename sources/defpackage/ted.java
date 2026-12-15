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
public abstract class ted extends Binder implements IInterface {
    public final byte a;

    public ted(String str, byte b) {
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
        int i = hwd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, zv5 zv5Var);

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

    public abstract void f(Status status, l84 l84Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        ip createFromParcel;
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
                ngd ngdVar = (ngd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = ifd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    vfd createFromParcel3 = parcel.readInt() == 0 ? null : vfd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            vi0 vi0Var = sed.l;
                            Log.i(vi0Var.b, vi0Var.b("Verification support info received.", new Object[0]));
                            vi0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            vi0 vi0Var2 = sed.l;
                            Log.w(vi0Var2.b, vi0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        dbf.a(createFromParcel2, createFromParcel3, ngdVar.b);
                        return true;
                    }
                    throw new BadParcelableException(ps9.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = ifd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    nfd createFromParcel5 = parcel.readInt() == 0 ? null : nfd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        xad.b();
                    } else {
                        throw new BadParcelableException(ps9.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = ifd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    zfd createFromParcel7 = parcel.readInt() == 0 ? null : zfd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        xad.b();
                    } else {
                        throw new BadParcelableException(ps9.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                mxd mxdVar = (mxd) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = vod.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        mxdVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(ps9.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                kxe kxeVar = (kxe) this;
                switch (i) {
                    case 1:
                        kxeVar.b.a((Status) bwd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) bwd.a(parcel, Status.CREATOR);
                        xad.b();
                        break;
                    case 3:
                        Status status2 = (Status) bwd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        xad.b();
                        break;
                    case 4:
                        Status status3 = (Status) bwd.a(parcel, Status.CREATOR);
                        xad.b();
                        break;
                    case 5:
                        Status status4 = (Status) bwd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        xad.b();
                        break;
                    case 6:
                        Status status5 = (Status) bwd.a(parcel, Status.CREATOR);
                        d9e[] d9eVarArr = (d9e[]) parcel.createTypedArray(d9e.CREATOR);
                        xad.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) bwd.a(parcel, DataHolder.CREATOR);
                        xad.b();
                        break;
                    case 8:
                        Status status6 = (Status) bwd.a(parcel, Status.CREATOR);
                        kwd kwdVar = (kwd) bwd.a(parcel, kwd.CREATOR);
                        xad.b();
                        break;
                    case 9:
                        Status status7 = (Status) bwd.a(parcel, Status.CREATOR);
                        kwd kwdVar2 = (kwd) bwd.a(parcel, kwd.CREATOR);
                        xad.b();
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
                by5 by5Var = (by5) this;
                TaskCompletionSource taskCompletionSource = by5Var.c;
                byte b = by5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) hwd.a(parcel, Status.CREATOR);
                        ff8 ff8Var = (ff8) hwd.a(parcel, ff8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                dbf.a(status8, ff8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        gi9 gi9Var = (gi9) hwd.a(parcel, gi9.CREATOR);
                        a(parcel);
                        ((Status) hwd.a(parcel, Status.CREATOR)).getClass();
                        xad.b();
                        break;
                    case 3:
                        kl2 kl2Var = (kl2) hwd.a(parcel, kl2.CREATOR);
                        a(parcel);
                        ((Status) hwd.a(parcel, Status.CREATOR)).getClass();
                        xad.b();
                        break;
                    case 4:
                        gf8 gf8Var = (gf8) hwd.a(parcel, gf8.CREATOR);
                        a(parcel);
                        ((Status) hwd.a(parcel, Status.CREATOR)).getClass();
                        xad.b();
                        break;
                    case 5:
                        vh9 vh9Var = (vh9) hwd.a(parcel, vh9.CREATOR);
                        a(parcel);
                        ((Status) hwd.a(parcel, Status.CREATOR)).getClass();
                        xad.b();
                        break;
                    case 6:
                        v33 v33Var = (v33) hwd.a(parcel, v33.CREATOR);
                        a(parcel);
                        ((Status) hwd.a(parcel, Status.CREATOR)).getClass();
                        xad.b();
                        break;
                    case 7:
                        Status status9 = (Status) hwd.a(parcel, Status.CREATOR);
                        p33 p33Var = (p33) hwd.a(parcel, p33.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                dbf.a(status9, p33Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        uh9 uh9Var = (uh9) hwd.a(parcel, uh9.CREATOR);
                        a(parcel);
                        ((Status) hwd.a(parcel, Status.CREATOR)).getClass();
                        xad.b();
                        break;
                    case 9:
                        dl2 dl2Var = (dl2) hwd.a(parcel, dl2.CREATOR);
                        a(parcel);
                        ((Status) hwd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        oua ouaVar = (oua) hwd.a(parcel, oua.CREATOR);
                        a(parcel);
                        ((Status) hwd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        el2 el2Var = (el2) hwd.a(parcel, el2.CREATOR);
                        a(parcel);
                        ((Status) hwd.a(parcel, Status.CREATOR)).getClass();
                        xad.b();
                        break;
                    case 12:
                        lv5 lv5Var = (lv5) hwd.a(parcel, lv5.CREATOR);
                        a(parcel);
                        ((Status) hwd.a(parcel, Status.CREATOR)).getClass();
                        xad.b();
                        break;
                    case 13:
                        la4 la4Var = (la4) hwd.a(parcel, la4.CREATOR);
                        a(parcel);
                        ((Status) hwd.a(parcel, Status.CREATOR)).getClass();
                        xad.b();
                        break;
                    case 14:
                        z53 z53Var = (z53) hwd.a(parcel, z53.CREATOR);
                        a(parcel);
                        ((Status) hwd.a(parcel, Status.CREATOR)).getClass();
                        xad.b();
                        break;
                    case 15:
                        al2 al2Var = (al2) hwd.a(parcel, al2.CREATOR);
                        a(parcel);
                        ((Status) hwd.a(parcel, Status.CREATOR)).getClass();
                        xad.b();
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
                uof uofVar = (uof) this;
                if (i == 1) {
                    uofVar.b.a(new ymf((Status) qwd.a(parcel, Status.CREATOR), (lkd) qwd.a(parcel, lkd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    xad.b();
                } else if (i == 3) {
                    Status status10 = (Status) qwd.a(parcel, Status.CREATOR);
                    c1a c1aVar = (c1a) qwd.a(parcel, c1a.CREATOR);
                    xad.b();
                } else if (i == 4) {
                    Status status11 = (Status) qwd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    xad.b();
                } else if (i == 6) {
                    Status status12 = (Status) qwd.a(parcel, Status.CREATOR);
                    iee ieeVar = (iee) qwd.a(parcel, iee.CREATOR);
                    xad.b();
                } else if (i == 8) {
                    Status status13 = (Status) qwd.a(parcel, Status.CREATOR);
                    x2e x2eVar = (x2e) qwd.a(parcel, x2e.CREATOR);
                    xad.b();
                } else if (i == 10) {
                    Status status14 = (Status) qwd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    xad.b();
                } else if (i == 11) {
                    Status status15 = (Status) qwd.a(parcel, Status.CREATOR);
                    xad.b();
                } else if (i == 15) {
                    Status status16 = (Status) qwd.a(parcel, Status.CREATOR);
                    yre yreVar = (yre) qwd.a(parcel, yre.CREATOR);
                    xad.b();
                } else if (i == 16) {
                    Status status17 = (Status) qwd.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    xad.b();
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
                    Status status18 = (Status) pwd.a(parcel, Status.CREATOR);
                    zv5 zv5Var = (zv5) pwd.a(parcel, zv5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, zv5Var);
                        return true;
                    }
                    throw new BadParcelableException(ps9.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) pwd.a(parcel, Status.CREATOR);
                    l84 l84Var = (l84) pwd.a(parcel, l84.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, l84Var);
                        return true;
                    }
                    throw new BadParcelableException(ps9.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) rwd.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) rwd.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = rwd.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = rwd.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) rwd.a(parcel, Status.CREATOR);
                        gxe gxeVar = (gxe) rwd.a(parcel, gxe.CREATOR);
                        Bundle bundle6 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) rwd.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) rwd.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) rwd.a(parcel, Status.CREATOR);
                        q7f q7fVar = (q7f) rwd.a(parcel, q7f.CREATOR);
                        Bundle bundle9 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) rwd.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) rwd.a(parcel, Status.CREATOR);
                        mpd mpdVar = (mpd) rwd.a(parcel, mpd.CREATOR);
                        Bundle bundle11 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) rwd.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        R((Status) rwd.a(parcel, Status.CREATOR), (ka8) rwd.a(parcel, ka8.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) rwd.a(parcel, Status.CREATOR);
                        vof vofVar = (vof) rwd.a(parcel, vof.CREATOR);
                        Bundle bundle14 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) rwd.a(parcel, Status.CREATOR);
                        qff qffVar = (qff) rwd.a(parcel, qff.CREATOR);
                        Bundle bundle15 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) rwd.a(parcel, Status.CREATOR);
                        qkf qkfVar = (qkf) rwd.a(parcel, qkf.CREATOR);
                        Bundle bundle16 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) rwd.a(parcel, Status.CREATOR);
                        ja8 ja8Var = (ja8) rwd.a(parcel, ja8.CREATOR);
                        Bundle bundle18 = (Bundle) rwd.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, ka8 ka8Var) {
    }

    public void S(int i, boolean z) {
    }

    public ted(byte b) {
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
