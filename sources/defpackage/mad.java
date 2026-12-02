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
public abstract class mad extends Binder implements IInterface {
    public final byte a;

    public mad(String str, byte b) {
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
        int i = asd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, kt5 kt5Var);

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
        uo createFromParcel;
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
                gcd gcdVar = (gcd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = bbd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    obd createFromParcel3 = parcel.readInt() == 0 ? null : obd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? uo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            ji0 ji0Var = lad.l;
                            Log.i(ji0Var.b, ji0Var.b("Verification support info received.", new Object[0]));
                            ji0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            ji0 ji0Var2 = lad.l;
                            Log.w(ji0Var2.b, ji0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        q6f.a(createFromParcel2, createFromParcel3, gcdVar.b);
                        return true;
                    }
                    throw new BadParcelableException(dn9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = bbd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    gbd createFromParcel5 = parcel.readInt() == 0 ? null : gbd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? uo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        h7d.b();
                    } else {
                        throw new BadParcelableException(dn9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = bbd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    sbd createFromParcel7 = parcel.readInt() == 0 ? null : sbd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? uo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        h7d.b();
                    } else {
                        throw new BadParcelableException(dn9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                ftd ftdVar = (ftd) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = nkd.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        ftdVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(dn9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                cte cteVar = (cte) this;
                switch (i) {
                    case 1:
                        cteVar.b.a((Status) urd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) urd.a(parcel, Status.CREATOR);
                        h7d.b();
                        break;
                    case 3:
                        Status status2 = (Status) urd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        h7d.b();
                        break;
                    case 4:
                        Status status3 = (Status) urd.a(parcel, Status.CREATOR);
                        h7d.b();
                        break;
                    case 5:
                        Status status4 = (Status) urd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        h7d.b();
                        break;
                    case 6:
                        Status status5 = (Status) urd.a(parcel, Status.CREATOR);
                        v4e[] v4eVarArr = (v4e[]) parcel.createTypedArray(v4e.CREATOR);
                        h7d.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) urd.a(parcel, DataHolder.CREATOR);
                        h7d.b();
                        break;
                    case 8:
                        Status status6 = (Status) urd.a(parcel, Status.CREATOR);
                        dsd dsdVar = (dsd) urd.a(parcel, dsd.CREATOR);
                        h7d.b();
                        break;
                    case 9:
                        Status status7 = (Status) urd.a(parcel, Status.CREATOR);
                        dsd dsdVar2 = (dsd) urd.a(parcel, dsd.CREATOR);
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
                nv5 nv5Var = (nv5) this;
                TaskCompletionSource taskCompletionSource = nv5Var.c;
                byte b = nv5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) asd.a(parcel, Status.CREATOR);
                        pb8 pb8Var = (pb8) asd.a(parcel, pb8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                q6f.a(status8, pb8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        re9 re9Var = (re9) asd.a(parcel, re9.CREATOR);
                        a(parcel);
                        ((Status) asd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 3:
                        pk2 pk2Var = (pk2) asd.a(parcel, pk2.CREATOR);
                        a(parcel);
                        ((Status) asd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 4:
                        qb8 qb8Var = (qb8) asd.a(parcel, qb8.CREATOR);
                        a(parcel);
                        ((Status) asd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 5:
                        ge9 ge9Var = (ge9) asd.a(parcel, ge9.CREATOR);
                        a(parcel);
                        ((Status) asd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 6:
                        z23 z23Var = (z23) asd.a(parcel, z23.CREATOR);
                        a(parcel);
                        ((Status) asd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 7:
                        Status status9 = (Status) asd.a(parcel, Status.CREATOR);
                        t23 t23Var = (t23) asd.a(parcel, t23.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                q6f.a(status9, t23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        fe9 fe9Var = (fe9) asd.a(parcel, fe9.CREATOR);
                        a(parcel);
                        ((Status) asd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 9:
                        ik2 ik2Var = (ik2) asd.a(parcel, ik2.CREATOR);
                        a(parcel);
                        ((Status) asd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        uqa uqaVar = (uqa) asd.a(parcel, uqa.CREATOR);
                        a(parcel);
                        ((Status) asd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        jk2 jk2Var = (jk2) asd.a(parcel, jk2.CREATOR);
                        a(parcel);
                        ((Status) asd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 12:
                        ws5 ws5Var = (ws5) asd.a(parcel, ws5.CREATOR);
                        a(parcel);
                        ((Status) asd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 13:
                        o94 o94Var = (o94) asd.a(parcel, o94.CREATOR);
                        a(parcel);
                        ((Status) asd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 14:
                        d53 d53Var = (d53) asd.a(parcel, d53.CREATOR);
                        a(parcel);
                        ((Status) asd.a(parcel, Status.CREATOR)).getClass();
                        h7d.b();
                        break;
                    case 15:
                        fk2 fk2Var = (fk2) asd.a(parcel, fk2.CREATOR);
                        a(parcel);
                        ((Status) asd.a(parcel, Status.CREATOR)).getClass();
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
                nkf nkfVar = (nkf) this;
                if (i == 1) {
                    nkfVar.b.a(new rif((Status) jsd.a(parcel, Status.CREATOR), (dgd) jsd.a(parcel, dgd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    h7d.b();
                } else if (i == 3) {
                    Status status10 = (Status) jsd.a(parcel, Status.CREATOR);
                    px9 px9Var = (px9) jsd.a(parcel, px9.CREATOR);
                    h7d.b();
                } else if (i == 4) {
                    Status status11 = (Status) jsd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    h7d.b();
                } else if (i == 6) {
                    Status status12 = (Status) jsd.a(parcel, Status.CREATOR);
                    aae aaeVar = (aae) jsd.a(parcel, aae.CREATOR);
                    h7d.b();
                } else if (i == 8) {
                    Status status13 = (Status) jsd.a(parcel, Status.CREATOR);
                    qyd qydVar = (qyd) jsd.a(parcel, qyd.CREATOR);
                    h7d.b();
                } else if (i == 10) {
                    Status status14 = (Status) jsd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    h7d.b();
                } else if (i == 11) {
                    Status status15 = (Status) jsd.a(parcel, Status.CREATOR);
                    h7d.b();
                } else if (i == 15) {
                    Status status16 = (Status) jsd.a(parcel, Status.CREATOR);
                    qne qneVar = (qne) jsd.a(parcel, qne.CREATOR);
                    h7d.b();
                } else if (i == 16) {
                    Status status17 = (Status) jsd.a(parcel, Status.CREATOR);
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
                    Status status18 = (Status) isd.a(parcel, Status.CREATOR);
                    kt5 kt5Var = (kt5) isd.a(parcel, kt5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, kt5Var);
                        return true;
                    }
                    throw new BadParcelableException(dn9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) isd.a(parcel, Status.CREATOR);
                    o74 o74Var = (o74) isd.a(parcel, o74.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, o74Var);
                        return true;
                    }
                    throw new BadParcelableException(dn9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) ksd.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) ksd.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = ksd.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = ksd.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) ksd.a(parcel, Status.CREATOR);
                        yse yseVar = (yse) ksd.a(parcel, yse.CREATOR);
                        Bundle bundle6 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) ksd.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) ksd.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) ksd.a(parcel, Status.CREATOR);
                        i3f i3fVar = (i3f) ksd.a(parcel, i3f.CREATOR);
                        Bundle bundle9 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) ksd.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) ksd.a(parcel, Status.CREATOR);
                        eld eldVar = (eld) ksd.a(parcel, eld.CREATOR);
                        Bundle bundle11 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) ksd.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        R((Status) ksd.a(parcel, Status.CREATOR), (u68) ksd.a(parcel, u68.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) ksd.a(parcel, Status.CREATOR);
                        okf okfVar = (okf) ksd.a(parcel, okf.CREATOR);
                        Bundle bundle14 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) ksd.a(parcel, Status.CREATOR);
                        jbf jbfVar = (jbf) ksd.a(parcel, jbf.CREATOR);
                        Bundle bundle15 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) ksd.a(parcel, Status.CREATOR);
                        jgf jgfVar = (jgf) ksd.a(parcel, jgf.CREATOR);
                        Bundle bundle16 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) ksd.a(parcel, Status.CREATOR);
                        t68 t68Var = (t68) ksd.a(parcel, t68.CREATOR);
                        Bundle bundle18 = (Bundle) ksd.a(parcel, Bundle.CREATOR);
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

    public mad(byte b) {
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
