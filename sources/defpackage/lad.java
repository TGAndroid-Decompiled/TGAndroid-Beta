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
public abstract class lad extends Binder implements IInterface {
    public final byte a;

    public lad(String str, byte b) {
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
        int i = zrd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, lt5 lt5Var);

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

    public abstract void f(Status status, p74 p74Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        vo createFromParcel;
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
                fcd fcdVar = (fcd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = abd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    nbd createFromParcel3 = parcel.readInt() == 0 ? null : nbd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? vo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            ki0 ki0Var = kad.l;
                            Log.i(ki0Var.b, ki0Var.b("Verification support info received.", new Object[0]));
                            ki0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            ki0 ki0Var2 = kad.l;
                            Log.w(ki0Var2.b, ki0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        p6f.a(createFromParcel2, createFromParcel3, fcdVar.b);
                        return true;
                    }
                    throw new BadParcelableException(ep9.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = abd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    fbd createFromParcel5 = parcel.readInt() == 0 ? null : fbd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? vo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        h7d.b();
                    } else {
                        throw new BadParcelableException(ep9.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = abd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    rbd createFromParcel7 = parcel.readInt() == 0 ? null : rbd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? vo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        h7d.b();
                    } else {
                        throw new BadParcelableException(ep9.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                etd etdVar = (etd) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = mkd.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        etdVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(ep9.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                bte bteVar = (bte) this;
                switch (i) {
                    case 1:
                        bteVar.b.a((Status) trd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) trd.a(parcel, Status.CREATOR);
                        h7d.b();
                        break;
                    case 3:
                        Status status2 = (Status) trd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        h7d.b();
                        break;
                    case 4:
                        Status status3 = (Status) trd.a(parcel, Status.CREATOR);
                        h7d.b();
                        break;
                    case 5:
                        Status status4 = (Status) trd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        h7d.b();
                        break;
                    case 6:
                        Status status5 = (Status) trd.a(parcel, Status.CREATOR);
                        u4e[] u4eVarArr = (u4e[]) parcel.createTypedArray(u4e.CREATOR);
                        h7d.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) trd.a(parcel, DataHolder.CREATOR);
                        h7d.b();
                        break;
                    case 8:
                        Status status6 = (Status) trd.a(parcel, Status.CREATOR);
                        csd csdVar = (csd) trd.a(parcel, csd.CREATOR);
                        h7d.b();
                        break;
                    case 9:
                        Status status7 = (Status) trd.a(parcel, Status.CREATOR);
                        csd csdVar2 = (csd) trd.a(parcel, csd.CREATOR);
                        h7d.b();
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
                ov5 ov5Var = (ov5) this;
                TaskCompletionSource taskCompletionSource = ov5Var.c;
                byte b = ov5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) zrd.a(parcel, Status.CREATOR);
                        pb8 pb8Var = (pb8) zrd.a(parcel, pb8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                p6f.a(status8, pb8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        re9 re9Var = (re9) zrd.a(parcel, re9.CREATOR);
                        a(parcel);
                        ((Status) zrd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 3:
                        qk2 qk2Var = (qk2) zrd.a(parcel, qk2.CREATOR);
                        a(parcel);
                        ((Status) zrd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 4:
                        qb8 qb8Var = (qb8) zrd.a(parcel, qb8.CREATOR);
                        a(parcel);
                        ((Status) zrd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 5:
                        ge9 ge9Var = (ge9) zrd.a(parcel, ge9.CREATOR);
                        a(parcel);
                        ((Status) zrd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 6:
                        a33 a33Var = (a33) zrd.a(parcel, a33.CREATOR);
                        a(parcel);
                        ((Status) zrd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 7:
                        Status status9 = (Status) zrd.a(parcel, Status.CREATOR);
                        u23 u23Var = (u23) zrd.a(parcel, u23.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                p6f.a(status9, u23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        fe9 fe9Var = (fe9) zrd.a(parcel, fe9.CREATOR);
                        a(parcel);
                        ((Status) zrd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 9:
                        jk2 jk2Var = (jk2) zrd.a(parcel, jk2.CREATOR);
                        a(parcel);
                        ((Status) zrd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        uqa uqaVar = (uqa) zrd.a(parcel, uqa.CREATOR);
                        a(parcel);
                        ((Status) zrd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        kk2 kk2Var = (kk2) zrd.a(parcel, kk2.CREATOR);
                        a(parcel);
                        ((Status) zrd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 12:
                        xs5 xs5Var = (xs5) zrd.a(parcel, xs5.CREATOR);
                        a(parcel);
                        ((Status) zrd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 13:
                        p94 p94Var = (p94) zrd.a(parcel, p94.CREATOR);
                        a(parcel);
                        ((Status) zrd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 14:
                        e53 e53Var = (e53) zrd.a(parcel, e53.CREATOR);
                        a(parcel);
                        ((Status) zrd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 15:
                        gk2 gk2Var = (gk2) zrd.a(parcel, gk2.CREATOR);
                        a(parcel);
                        ((Status) zrd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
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
                mkf mkfVar = (mkf) this;
                if (i == 1) {
                    mkfVar.b.a(new qif((Status) isd.a(parcel, Status.CREATOR), (cgd) isd.a(parcel, cgd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    h7d.b();
                } else if (i == 3) {
                    Status status10 = (Status) isd.a(parcel, Status.CREATOR);
                    px9 px9Var = (px9) isd.a(parcel, px9.CREATOR);
                    h7d.b();
                } else if (i == 4) {
                    Status status11 = (Status) isd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    h7d.b();
                } else if (i == 6) {
                    Status status12 = (Status) isd.a(parcel, Status.CREATOR);
                    z9e z9eVar = (z9e) isd.a(parcel, z9e.CREATOR);
                    h7d.b();
                } else if (i == 8) {
                    Status status13 = (Status) isd.a(parcel, Status.CREATOR);
                    pyd pydVar = (pyd) isd.a(parcel, pyd.CREATOR);
                    h7d.b();
                } else if (i == 10) {
                    Status status14 = (Status) isd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    h7d.b();
                } else if (i == 11) {
                    Status status15 = (Status) isd.a(parcel, Status.CREATOR);
                    h7d.b();
                } else if (i == 15) {
                    Status status16 = (Status) isd.a(parcel, Status.CREATOR);
                    pne pneVar = (pne) isd.a(parcel, pne.CREATOR);
                    h7d.b();
                } else if (i == 16) {
                    Status status17 = (Status) isd.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    h7d.b();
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
                    Status status18 = (Status) hsd.a(parcel, Status.CREATOR);
                    lt5 lt5Var = (lt5) hsd.a(parcel, lt5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, lt5Var);
                        return true;
                    }
                    throw new BadParcelableException(ep9.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) hsd.a(parcel, Status.CREATOR);
                    p74 p74Var = (p74) hsd.a(parcel, p74.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, p74Var);
                        return true;
                    }
                    throw new BadParcelableException(ep9.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) jsd.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) jsd.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = jsd.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = jsd.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) jsd.a(parcel, Status.CREATOR);
                        xse xseVar = (xse) jsd.a(parcel, xse.CREATOR);
                        Bundle bundle6 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) jsd.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) jsd.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) jsd.a(parcel, Status.CREATOR);
                        h3f h3fVar = (h3f) jsd.a(parcel, h3f.CREATOR);
                        Bundle bundle9 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) jsd.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) jsd.a(parcel, Status.CREATOR);
                        dld dldVar = (dld) jsd.a(parcel, dld.CREATOR);
                        Bundle bundle11 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) jsd.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        R((Status) jsd.a(parcel, Status.CREATOR), (u68) jsd.a(parcel, u68.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) jsd.a(parcel, Status.CREATOR);
                        nkf nkfVar = (nkf) jsd.a(parcel, nkf.CREATOR);
                        Bundle bundle14 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) jsd.a(parcel, Status.CREATOR);
                        ibf ibfVar = (ibf) jsd.a(parcel, ibf.CREATOR);
                        Bundle bundle15 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) jsd.a(parcel, Status.CREATOR);
                        igf igfVar = (igf) jsd.a(parcel, igf.CREATOR);
                        Bundle bundle16 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) jsd.a(parcel, Status.CREATOR);
                        t68 t68Var = (t68) jsd.a(parcel, t68.CREATOR);
                        Bundle bundle18 = (Bundle) jsd.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, u68 u68Var) {
    }

    public void S(int i, boolean z) {
    }

    public lad(byte b) {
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
