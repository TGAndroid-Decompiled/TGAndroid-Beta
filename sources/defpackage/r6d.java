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
public abstract class r6d extends Binder implements IInterface {
    public final byte a;

    public r6d(String str, byte b) {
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
        int i = eod.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, pq5 pq5Var);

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

    public abstract void f(Status status, w54 w54Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        ho createFromParcel;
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
                l8d l8dVar = (l8d) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = g7d.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    t7d createFromParcel3 = parcel.readInt() == 0 ? null : t7d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            mh0 mh0Var = q6d.l;
                            Log.i(mh0Var.b, mh0Var.b("Verification support info received.", new Object[0]));
                            mh0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            mh0 mh0Var2 = q6d.l;
                            Log.w(mh0Var2.b, mh0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        u2f.a(createFromParcel2, createFromParcel3, l8dVar.b);
                        return true;
                    }
                    throw new BadParcelableException(ck9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = g7d.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    l7d createFromParcel5 = parcel.readInt() == 0 ? null : l7d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        m6d.a();
                    } else {
                        throw new BadParcelableException(ck9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = g7d.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    x7d createFromParcel7 = parcel.readInt() == 0 ? null : x7d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        m6d.a();
                    } else {
                        throw new BadParcelableException(ck9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                jpd jpdVar = (jpd) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = rgd.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        jpdVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(ck9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                ipe ipeVar = (ipe) this;
                switch (i) {
                    case 1:
                        ipeVar.b.a((Status) ynd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) ynd.a(parcel, Status.CREATOR);
                        m6d.a();
                        break;
                    case 3:
                        Status status2 = (Status) ynd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        m6d.a();
                        break;
                    case 4:
                        Status status3 = (Status) ynd.a(parcel, Status.CREATOR);
                        m6d.a();
                        break;
                    case 5:
                        Status status4 = (Status) ynd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        m6d.a();
                        break;
                    case 6:
                        Status status5 = (Status) ynd.a(parcel, Status.CREATOR);
                        z0e[] z0eVarArr = (z0e[]) parcel.createTypedArray(z0e.CREATOR);
                        m6d.a();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) ynd.a(parcel, DataHolder.CREATOR);
                        m6d.a();
                        break;
                    case 8:
                        Status status6 = (Status) ynd.a(parcel, Status.CREATOR);
                        hod hodVar = (hod) ynd.a(parcel, hod.CREATOR);
                        m6d.a();
                        break;
                    case 9:
                        Status status7 = (Status) ynd.a(parcel, Status.CREATOR);
                        hod hodVar2 = (hod) ynd.a(parcel, hod.CREATOR);
                        m6d.a();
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
                ss5 ss5Var = (ss5) this;
                TaskCompletionSource taskCompletionSource = ss5Var.c;
                byte b = ss5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) eod.a(parcel, Status.CREATOR);
                        n88 n88Var = (n88) eod.a(parcel, n88.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                u2f.a(status8, n88Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        pb9 pb9Var = (pb9) eod.a(parcel, pb9.CREATOR);
                        a(parcel);
                        ((Status) eod.a(parcel, Status.CREATOR)).getClass();
                        m6d.a();
                        break;
                    case 3:
                        ij2 ij2Var = (ij2) eod.a(parcel, ij2.CREATOR);
                        a(parcel);
                        ((Status) eod.a(parcel, Status.CREATOR)).getClass();
                        m6d.a();
                        break;
                    case 4:
                        o88 o88Var = (o88) eod.a(parcel, o88.CREATOR);
                        a(parcel);
                        ((Status) eod.a(parcel, Status.CREATOR)).getClass();
                        m6d.a();
                        break;
                    case 5:
                        eb9 eb9Var = (eb9) eod.a(parcel, eb9.CREATOR);
                        a(parcel);
                        ((Status) eod.a(parcel, Status.CREATOR)).getClass();
                        m6d.a();
                        break;
                    case 6:
                        l13 l13Var = (l13) eod.a(parcel, l13.CREATOR);
                        a(parcel);
                        ((Status) eod.a(parcel, Status.CREATOR)).getClass();
                        m6d.a();
                        break;
                    case 7:
                        Status status9 = (Status) eod.a(parcel, Status.CREATOR);
                        g13 g13Var = (g13) eod.a(parcel, g13.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                u2f.a(status9, g13Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        db9 db9Var = (db9) eod.a(parcel, db9.CREATOR);
                        a(parcel);
                        ((Status) eod.a(parcel, Status.CREATOR)).getClass();
                        m6d.a();
                        break;
                    case 9:
                        bj2 bj2Var = (bj2) eod.a(parcel, bj2.CREATOR);
                        a(parcel);
                        ((Status) eod.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        pna pnaVar = (pna) eod.a(parcel, pna.CREATOR);
                        a(parcel);
                        ((Status) eod.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        cj2 cj2Var = (cj2) eod.a(parcel, cj2.CREATOR);
                        a(parcel);
                        ((Status) eod.a(parcel, Status.CREATOR)).getClass();
                        m6d.a();
                        break;
                    case 12:
                        bq5 bq5Var = (bq5) eod.a(parcel, bq5.CREATOR);
                        a(parcel);
                        ((Status) eod.a(parcel, Status.CREATOR)).getClass();
                        m6d.a();
                        break;
                    case 13:
                        w74 w74Var = (w74) eod.a(parcel, w74.CREATOR);
                        a(parcel);
                        ((Status) eod.a(parcel, Status.CREATOR)).getClass();
                        m6d.a();
                        break;
                    case 14:
                        n33 n33Var = (n33) eod.a(parcel, n33.CREATOR);
                        a(parcel);
                        ((Status) eod.a(parcel, Status.CREATOR)).getClass();
                        m6d.a();
                        break;
                    case 15:
                        yi2 yi2Var = (yi2) eod.a(parcel, yi2.CREATOR);
                        a(parcel);
                        ((Status) eod.a(parcel, Status.CREATOR)).getClass();
                        m6d.a();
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
                sgf sgfVar = (sgf) this;
                if (i == 1) {
                    sgfVar.b.a(new wef((Status) nod.a(parcel, Status.CREATOR), (icd) nod.a(parcel, icd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    m6d.a();
                } else if (i == 3) {
                    Status status10 = (Status) nod.a(parcel, Status.CREATOR);
                    ou9 ou9Var = (ou9) nod.a(parcel, ou9.CREATOR);
                    m6d.a();
                } else if (i == 4) {
                    Status status11 = (Status) nod.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    m6d.a();
                } else if (i == 6) {
                    Status status12 = (Status) nod.a(parcel, Status.CREATOR);
                    e6e e6eVar = (e6e) nod.a(parcel, e6e.CREATOR);
                    m6d.a();
                } else if (i == 8) {
                    Status status13 = (Status) nod.a(parcel, Status.CREATOR);
                    tud tudVar = (tud) nod.a(parcel, tud.CREATOR);
                    m6d.a();
                } else if (i == 10) {
                    Status status14 = (Status) nod.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    m6d.a();
                } else if (i == 11) {
                    Status status15 = (Status) nod.a(parcel, Status.CREATOR);
                    m6d.a();
                } else if (i == 15) {
                    Status status16 = (Status) nod.a(parcel, Status.CREATOR);
                    vje vjeVar = (vje) nod.a(parcel, vje.CREATOR);
                    m6d.a();
                } else if (i == 16) {
                    Status status17 = (Status) nod.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    m6d.a();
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
                    Status status18 = (Status) mod.a(parcel, Status.CREATOR);
                    pq5 pq5Var = (pq5) mod.a(parcel, pq5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, pq5Var);
                        return true;
                    }
                    throw new BadParcelableException(ck9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) mod.a(parcel, Status.CREATOR);
                    w54 w54Var = (w54) mod.a(parcel, w54.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, w54Var);
                        return true;
                    }
                    throw new BadParcelableException(ck9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) ood.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) ood.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = ood.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = ood.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) ood.a(parcel, Status.CREATOR);
                        epe epeVar = (epe) ood.a(parcel, epe.CREATOR);
                        Bundle bundle6 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) ood.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) ood.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) ood.a(parcel, Status.CREATOR);
                        oze ozeVar = (oze) ood.a(parcel, oze.CREATOR);
                        Bundle bundle9 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) ood.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) ood.a(parcel, Status.CREATOR);
                        ihd ihdVar = (ihd) ood.a(parcel, ihd.CREATOR);
                        Bundle bundle11 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) ood.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        R((Status) ood.a(parcel, Status.CREATOR), (s38) ood.a(parcel, s38.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) ood.a(parcel, Status.CREATOR);
                        tgf tgfVar = (tgf) ood.a(parcel, tgf.CREATOR);
                        Bundle bundle14 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) ood.a(parcel, Status.CREATOR);
                        o7f o7fVar = (o7f) ood.a(parcel, o7f.CREATOR);
                        Bundle bundle15 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) ood.a(parcel, Status.CREATOR);
                        ocf ocfVar = (ocf) ood.a(parcel, ocf.CREATOR);
                        Bundle bundle16 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) ood.a(parcel, Status.CREATOR);
                        r38 r38Var = (r38) ood.a(parcel, r38.CREATOR);
                        Bundle bundle18 = (Bundle) ood.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, s38 s38Var) {
    }

    public void S(int i, boolean z) {
    }

    public r6d(byte b) {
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
