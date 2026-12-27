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
public abstract class dbf extends Binder implements IInterface {
    public final byte a;

    public dbf(String str, byte b) {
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
        int i = osf.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, w16 w16Var);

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

    public abstract void f(Status status, ic4 ic4Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        hq createFromParcel;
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
                xcf xcfVar = (xcf) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = sbf.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    fcf createFromParcel3 = parcel.readInt() == 0 ? null : fcf.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            ek0 ek0Var = cbf.l;
                            Log.i(ek0Var.b, ek0Var.b("Verification support info received.", new Object[0]));
                            ek0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            ek0 ek0Var2 = cbf.l;
                            Log.w(ek0Var2.b, ek0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        t8h.a(createFromParcel2, createFromParcel3, xcfVar.b);
                        return true;
                    }
                    throw new BadParcelableException(ayb.i(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = sbf.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    xbf createFromParcel5 = parcel.readInt() == 0 ? null : xbf.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        yaf.a();
                    } else {
                        throw new BadParcelableException(ayb.i(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = sbf.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    jcf createFromParcel7 = parcel.readInt() == 0 ? null : jcf.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        yaf.a();
                    } else {
                        throw new BadParcelableException(ayb.i(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                ttf ttfVar = (ttf) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = clf.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        ttfVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(ayb.i(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                otg otgVar = (otg) this;
                switch (i) {
                    case 1:
                        otgVar.b.a((Status) isf.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) isf.a(parcel, Status.CREATOR);
                        yaf.a();
                        break;
                    case 3:
                        Status status2 = (Status) isf.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        yaf.a();
                        break;
                    case 4:
                        Status status3 = (Status) isf.a(parcel, Status.CREATOR);
                        yaf.a();
                        break;
                    case 5:
                        Status status4 = (Status) isf.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        yaf.a();
                        break;
                    case 6:
                        Status status5 = (Status) isf.a(parcel, Status.CREATOR);
                        j5g[] j5gVarArr = (j5g[]) parcel.createTypedArray(j5g.CREATOR);
                        yaf.a();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) isf.a(parcel, DataHolder.CREATOR);
                        yaf.a();
                        break;
                    case 8:
                        Status status6 = (Status) isf.a(parcel, Status.CREATOR);
                        rsf rsfVar = (rsf) isf.a(parcel, rsf.CREATOR);
                        yaf.a();
                        break;
                    case 9:
                        Status status7 = (Status) isf.a(parcel, Status.CREATOR);
                        rsf rsfVar2 = (rsf) isf.a(parcel, rsf.CREATOR);
                        yaf.a();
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
                g46 g46Var = (g46) this;
                TaskCompletionSource taskCompletionSource = g46Var.c;
                byte b = g46Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) osf.a(parcel, Status.CREATOR);
                        gn8 gn8Var = (gn8) osf.a(parcel, gn8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                t8h.a(status8, gn8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        rq9 rq9Var = (rq9) osf.a(parcel, rq9.CREATOR);
                        a(parcel);
                        ((Status) osf.a(parcel, Status.CREATOR)).getClass();
                        yaf.a();
                        break;
                    case 3:
                        in2 in2Var = (in2) osf.a(parcel, in2.CREATOR);
                        a(parcel);
                        ((Status) osf.a(parcel, Status.CREATOR)).getClass();
                        yaf.a();
                        break;
                    case 4:
                        hn8 hn8Var = (hn8) osf.a(parcel, hn8.CREATOR);
                        a(parcel);
                        ((Status) osf.a(parcel, Status.CREATOR)).getClass();
                        yaf.a();
                        break;
                    case 5:
                        gq9 gq9Var = (gq9) osf.a(parcel, gq9.CREATOR);
                        a(parcel);
                        ((Status) osf.a(parcel, Status.CREATOR)).getClass();
                        yaf.a();
                        break;
                    case 6:
                        u53 u53Var = (u53) osf.a(parcel, u53.CREATOR);
                        a(parcel);
                        ((Status) osf.a(parcel, Status.CREATOR)).getClass();
                        yaf.a();
                        break;
                    case 7:
                        Status status9 = (Status) osf.a(parcel, Status.CREATOR);
                        o53 o53Var = (o53) osf.a(parcel, o53.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                t8h.a(status9, o53Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        fq9 fq9Var = (fq9) osf.a(parcel, fq9.CREATOR);
                        a(parcel);
                        ((Status) osf.a(parcel, Status.CREATOR)).getClass();
                        yaf.a();
                        break;
                    case 9:
                        bn2 bn2Var = (bn2) osf.a(parcel, bn2.CREATOR);
                        a(parcel);
                        ((Status) osf.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        r3b r3bVar = (r3b) osf.a(parcel, r3b.CREATOR);
                        a(parcel);
                        ((Status) osf.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        cn2 cn2Var = (cn2) osf.a(parcel, cn2.CREATOR);
                        a(parcel);
                        ((Status) osf.a(parcel, Status.CREATOR)).getClass();
                        yaf.a();
                        break;
                    case 12:
                        g16 g16Var = (g16) osf.a(parcel, g16.CREATOR);
                        a(parcel);
                        ((Status) osf.a(parcel, Status.CREATOR)).getClass();
                        yaf.a();
                        break;
                    case 13:
                        pe4 pe4Var = (pe4) osf.a(parcel, pe4.CREATOR);
                        a(parcel);
                        ((Status) osf.a(parcel, Status.CREATOR)).getClass();
                        yaf.a();
                        break;
                    case 14:
                        x73 x73Var = (x73) osf.a(parcel, x73.CREATOR);
                        a(parcel);
                        ((Status) osf.a(parcel, Status.CREATOR)).getClass();
                        yaf.a();
                        break;
                    case 15:
                        ym2 ym2Var = (ym2) osf.a(parcel, ym2.CREATOR);
                        a(parcel);
                        ((Status) osf.a(parcel, Status.CREATOR)).getClass();
                        yaf.a();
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
                xkh xkhVar = (xkh) this;
                if (i == 1) {
                    xkhVar.b.a(new bjh((Status) xsf.a(parcel, Status.CREATOR), (ygf) xsf.a(parcel, ygf.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    yaf.a();
                } else if (i == 3) {
                    Status status10 = (Status) xsf.a(parcel, Status.CREATOR);
                    x9a x9aVar = (x9a) xsf.a(parcel, x9a.CREATOR);
                    yaf.a();
                } else if (i == 4) {
                    Status status11 = (Status) xsf.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    yaf.a();
                } else if (i == 6) {
                    Status status12 = (Status) xsf.a(parcel, Status.CREATOR);
                    nag nagVar = (nag) xsf.a(parcel, nag.CREATOR);
                    yaf.a();
                } else if (i == 8) {
                    Status status13 = (Status) xsf.a(parcel, Status.CREATOR);
                    dzf dzfVar = (dzf) xsf.a(parcel, dzf.CREATOR);
                    yaf.a();
                } else if (i == 10) {
                    Status status14 = (Status) xsf.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    yaf.a();
                } else if (i == 11) {
                    Status status15 = (Status) xsf.a(parcel, Status.CREATOR);
                    yaf.a();
                } else if (i == 15) {
                    Status status16 = (Status) xsf.a(parcel, Status.CREATOR);
                    cog cogVar = (cog) xsf.a(parcel, cog.CREATOR);
                    yaf.a();
                } else if (i == 16) {
                    Status status17 = (Status) xsf.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    yaf.a();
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
                    Status status18 = (Status) wsf.a(parcel, Status.CREATOR);
                    w16 w16Var = (w16) wsf.a(parcel, w16.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, w16Var);
                        return true;
                    }
                    throw new BadParcelableException(ayb.i(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) wsf.a(parcel, Status.CREATOR);
                    ic4 ic4Var = (ic4) wsf.a(parcel, ic4.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, ic4Var);
                        return true;
                    }
                    throw new BadParcelableException(ayb.i(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) ysf.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) ysf.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = ysf.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = ysf.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) ysf.a(parcel, Status.CREATOR);
                        ktg ktgVar = (ktg) ysf.a(parcel, ktg.CREATOR);
                        Bundle bundle6 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) ysf.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) ysf.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) ysf.a(parcel, Status.CREATOR);
                        u3h u3hVar = (u3h) ysf.a(parcel, u3h.CREATOR);
                        Bundle bundle9 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) ysf.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) ysf.a(parcel, Status.CREATOR);
                        tlf tlfVar = (tlf) ysf.a(parcel, tlf.CREATOR);
                        Bundle bundle11 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) ysf.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        R((Status) ysf.a(parcel, Status.CREATOR), (li8) ysf.a(parcel, li8.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) ysf.a(parcel, Status.CREATOR);
                        ykh ykhVar = (ykh) ysf.a(parcel, ykh.CREATOR);
                        Bundle bundle14 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) ysf.a(parcel, Status.CREATOR);
                        tbh tbhVar = (tbh) ysf.a(parcel, tbh.CREATOR);
                        Bundle bundle15 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) ysf.a(parcel, Status.CREATOR);
                        ugh ughVar = (ugh) ysf.a(parcel, ugh.CREATOR);
                        Bundle bundle16 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) ysf.a(parcel, Status.CREATOR);
                        ki8 ki8Var = (ki8) ysf.a(parcel, ki8.CREATOR);
                        Bundle bundle18 = (Bundle) ysf.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, li8 li8Var) {
    }

    public void S(int i, boolean z) {
    }

    public dbf(byte b) {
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
