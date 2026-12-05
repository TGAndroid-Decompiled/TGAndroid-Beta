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
public abstract class acd extends Binder implements IInterface {
    public final byte a;

    public acd(String str, byte b) {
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
        int i = ptd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, st5 st5Var);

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

    public abstract void f(Status status, o74 o74Var);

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
                udd uddVar = (udd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = pcd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    cdd createFromParcel3 = parcel.readInt() == 0 ? null : cdd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? vo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            ki0 ki0Var = zbd.l;
                            Log.i(ki0Var.b, ki0Var.b("Verification support info received.", new Object[0]));
                            ki0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            ki0 ki0Var2 = zbd.l;
                            Log.w(ki0Var2.b, ki0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        i8f.a(createFromParcel2, createFromParcel3, uddVar.b);
                        return true;
                    }
                    throw new BadParcelableException(io9.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = pcd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    ucd createFromParcel5 = parcel.readInt() == 0 ? null : ucd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? vo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        b8d.b();
                    } else {
                        throw new BadParcelableException(io9.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = pcd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    gdd createFromParcel7 = parcel.readInt() == 0 ? null : gdd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? vo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        b8d.b();
                    } else {
                        throw new BadParcelableException(io9.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                uud uudVar = (uud) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = cmd.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        uudVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(io9.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                rue rueVar = (rue) this;
                switch (i) {
                    case 1:
                        rueVar.b.a((Status) jtd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) jtd.a(parcel, Status.CREATOR);
                        b8d.b();
                        break;
                    case 3:
                        Status status2 = (Status) jtd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        b8d.b();
                        break;
                    case 4:
                        Status status3 = (Status) jtd.a(parcel, Status.CREATOR);
                        b8d.b();
                        break;
                    case 5:
                        Status status4 = (Status) jtd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        b8d.b();
                        break;
                    case 6:
                        Status status5 = (Status) jtd.a(parcel, Status.CREATOR);
                        k6e[] k6eVarArr = (k6e[]) parcel.createTypedArray(k6e.CREATOR);
                        b8d.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) jtd.a(parcel, DataHolder.CREATOR);
                        b8d.b();
                        break;
                    case 8:
                        Status status6 = (Status) jtd.a(parcel, Status.CREATOR);
                        std stdVar = (std) jtd.a(parcel, std.CREATOR);
                        b8d.b();
                        break;
                    case 9:
                        Status status7 = (Status) jtd.a(parcel, Status.CREATOR);
                        std stdVar2 = (std) jtd.a(parcel, std.CREATOR);
                        b8d.b();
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
                wv5 wv5Var = (wv5) this;
                TaskCompletionSource taskCompletionSource = wv5Var.c;
                byte b = wv5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) ptd.a(parcel, Status.CREATOR);
                        xc8 xc8Var = (xc8) ptd.a(parcel, xc8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                i8f.a(status8, xc8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        wf9 wf9Var = (wf9) ptd.a(parcel, wf9.CREATOR);
                        a(parcel);
                        ((Status) ptd.a(parcel, Status.CREATOR)).getClass();
                        b8d.b();
                        break;
                    case 3:
                        pk2 pk2Var = (pk2) ptd.a(parcel, pk2.CREATOR);
                        a(parcel);
                        ((Status) ptd.a(parcel, Status.CREATOR)).getClass();
                        b8d.b();
                        break;
                    case 4:
                        yc8 yc8Var = (yc8) ptd.a(parcel, yc8.CREATOR);
                        a(parcel);
                        ((Status) ptd.a(parcel, Status.CREATOR)).getClass();
                        b8d.b();
                        break;
                    case 5:
                        lf9 lf9Var = (lf9) ptd.a(parcel, lf9.CREATOR);
                        a(parcel);
                        ((Status) ptd.a(parcel, Status.CREATOR)).getClass();
                        b8d.b();
                        break;
                    case 6:
                        z23 z23Var = (z23) ptd.a(parcel, z23.CREATOR);
                        a(parcel);
                        ((Status) ptd.a(parcel, Status.CREATOR)).getClass();
                        b8d.b();
                        break;
                    case 7:
                        Status status9 = (Status) ptd.a(parcel, Status.CREATOR);
                        t23 t23Var = (t23) ptd.a(parcel, t23.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                i8f.a(status9, t23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        kf9 kf9Var = (kf9) ptd.a(parcel, kf9.CREATOR);
                        a(parcel);
                        ((Status) ptd.a(parcel, Status.CREATOR)).getClass();
                        b8d.b();
                        break;
                    case 9:
                        ik2 ik2Var = (ik2) ptd.a(parcel, ik2.CREATOR);
                        a(parcel);
                        ((Status) ptd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        asa asaVar = (asa) ptd.a(parcel, asa.CREATOR);
                        a(parcel);
                        ((Status) ptd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        jk2 jk2Var = (jk2) ptd.a(parcel, jk2.CREATOR);
                        a(parcel);
                        ((Status) ptd.a(parcel, Status.CREATOR)).getClass();
                        b8d.b();
                        break;
                    case 12:
                        et5 et5Var = (et5) ptd.a(parcel, et5.CREATOR);
                        a(parcel);
                        ((Status) ptd.a(parcel, Status.CREATOR)).getClass();
                        b8d.b();
                        break;
                    case 13:
                        o94 o94Var = (o94) ptd.a(parcel, o94.CREATOR);
                        a(parcel);
                        ((Status) ptd.a(parcel, Status.CREATOR)).getClass();
                        b8d.b();
                        break;
                    case 14:
                        d53 d53Var = (d53) ptd.a(parcel, d53.CREATOR);
                        a(parcel);
                        ((Status) ptd.a(parcel, Status.CREATOR)).getClass();
                        b8d.b();
                        break;
                    case 15:
                        fk2 fk2Var = (fk2) ptd.a(parcel, fk2.CREATOR);
                        a(parcel);
                        ((Status) ptd.a(parcel, Status.CREATOR)).getClass();
                        b8d.b();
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
                bmf bmfVar = (bmf) this;
                if (i == 1) {
                    bmfVar.b.a(new fkf((Status) ytd.a(parcel, Status.CREATOR), (rhd) ytd.a(parcel, rhd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    b8d.b();
                } else if (i == 3) {
                    Status status10 = (Status) ytd.a(parcel, Status.CREATOR);
                    wy9 wy9Var = (wy9) ytd.a(parcel, wy9.CREATOR);
                    b8d.b();
                } else if (i == 4) {
                    Status status11 = (Status) ytd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    b8d.b();
                } else if (i == 6) {
                    Status status12 = (Status) ytd.a(parcel, Status.CREATOR);
                    pbe pbeVar = (pbe) ytd.a(parcel, pbe.CREATOR);
                    b8d.b();
                } else if (i == 8) {
                    Status status13 = (Status) ytd.a(parcel, Status.CREATOR);
                    f0e f0eVar = (f0e) ytd.a(parcel, f0e.CREATOR);
                    b8d.b();
                } else if (i == 10) {
                    Status status14 = (Status) ytd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    b8d.b();
                } else if (i == 11) {
                    Status status15 = (Status) ytd.a(parcel, Status.CREATOR);
                    b8d.b();
                } else if (i == 15) {
                    Status status16 = (Status) ytd.a(parcel, Status.CREATOR);
                    epe epeVar = (epe) ytd.a(parcel, epe.CREATOR);
                    b8d.b();
                } else if (i == 16) {
                    Status status17 = (Status) ytd.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    b8d.b();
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
                    Status status18 = (Status) xtd.a(parcel, Status.CREATOR);
                    st5 st5Var = (st5) xtd.a(parcel, st5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, st5Var);
                        return true;
                    }
                    throw new BadParcelableException(io9.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) xtd.a(parcel, Status.CREATOR);
                    o74 o74Var = (o74) xtd.a(parcel, o74.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, o74Var);
                        return true;
                    }
                    throw new BadParcelableException(io9.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) ztd.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) ztd.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = ztd.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = ztd.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) ztd.a(parcel, Status.CREATOR);
                        nue nueVar = (nue) ztd.a(parcel, nue.CREATOR);
                        Bundle bundle6 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) ztd.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) ztd.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) ztd.a(parcel, Status.CREATOR);
                        y4f y4fVar = (y4f) ztd.a(parcel, y4f.CREATOR);
                        Bundle bundle9 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) ztd.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) ztd.a(parcel, Status.CREATOR);
                        tmd tmdVar = (tmd) ztd.a(parcel, tmd.CREATOR);
                        Bundle bundle11 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) ztd.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        R((Status) ztd.a(parcel, Status.CREATOR), (d88) ztd.a(parcel, d88.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) ztd.a(parcel, Status.CREATOR);
                        cmf cmfVar = (cmf) ztd.a(parcel, cmf.CREATOR);
                        Bundle bundle14 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) ztd.a(parcel, Status.CREATOR);
                        xcf xcfVar = (xcf) ztd.a(parcel, xcf.CREATOR);
                        Bundle bundle15 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) ztd.a(parcel, Status.CREATOR);
                        xhf xhfVar = (xhf) ztd.a(parcel, xhf.CREATOR);
                        Bundle bundle16 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) ztd.a(parcel, Status.CREATOR);
                        c88 c88Var = (c88) ztd.a(parcel, c88.CREATOR);
                        Bundle bundle18 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, d88 d88Var) {
    }

    public void S(int i, boolean z) {
    }

    public acd(byte b) {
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
