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
public abstract class d7d extends Binder implements IInterface {
    public final byte a;

    public d7d(String str, byte b) {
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
        int i = qod.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, lr5 lr5Var);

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

    public abstract void f(Status status, r64 r64Var);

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
                x8d x8dVar = (x8d) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = s7d.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    f8d createFromParcel3 = parcel.readInt() == 0 ? null : f8d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            mi0 mi0Var = c7d.l;
                            Log.i(mi0Var.b, mi0Var.b("Verification support info received.", new Object[0]));
                            mi0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            mi0 mi0Var2 = c7d.l;
                            Log.w(mi0Var2.b, mi0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        g3f.a(createFromParcel2, createFromParcel3, x8dVar.b);
                        return true;
                    }
                    throw new BadParcelableException(mk9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = s7d.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    x7d createFromParcel5 = parcel.readInt() == 0 ? null : x7d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        w3d.b();
                    } else {
                        throw new BadParcelableException(mk9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = s7d.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    j8d createFromParcel7 = parcel.readInt() == 0 ? null : j8d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        w3d.b();
                    } else {
                        throw new BadParcelableException(mk9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                vpd vpdVar = (vpd) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = dhd.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        vpdVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(mk9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                upe upeVar = (upe) this;
                switch (i) {
                    case 1:
                        upeVar.b.a((Status) kod.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) kod.a(parcel, Status.CREATOR);
                        w3d.b();
                        break;
                    case 3:
                        Status status2 = (Status) kod.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        w3d.b();
                        break;
                    case 4:
                        Status status3 = (Status) kod.a(parcel, Status.CREATOR);
                        w3d.b();
                        break;
                    case 5:
                        Status status4 = (Status) kod.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        w3d.b();
                        break;
                    case 6:
                        Status status5 = (Status) kod.a(parcel, Status.CREATOR);
                        m1e[] m1eVarArr = (m1e[]) parcel.createTypedArray(m1e.CREATOR);
                        w3d.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) kod.a(parcel, DataHolder.CREATOR);
                        w3d.b();
                        break;
                    case 8:
                        Status status6 = (Status) kod.a(parcel, Status.CREATOR);
                        tod todVar = (tod) kod.a(parcel, tod.CREATOR);
                        w3d.b();
                        break;
                    case 9:
                        Status status7 = (Status) kod.a(parcel, Status.CREATOR);
                        tod todVar2 = (tod) kod.a(parcel, tod.CREATOR);
                        w3d.b();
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
                nt5 nt5Var = (nt5) this;
                TaskCompletionSource taskCompletionSource = nt5Var.c;
                byte b = nt5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) qod.a(parcel, Status.CREATOR);
                        y88 y88Var = (y88) qod.a(parcel, y88.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                g3f.a(status8, y88Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        zb9 zb9Var = (zb9) qod.a(parcel, zb9.CREATOR);
                        a(parcel);
                        ((Status) qod.a(parcel, Status.CREATOR)).getClass();
                        w3d.b();
                        break;
                    case 3:
                        hk2 hk2Var = (hk2) qod.a(parcel, hk2.CREATOR);
                        a(parcel);
                        ((Status) qod.a(parcel, Status.CREATOR)).getClass();
                        w3d.b();
                        break;
                    case 4:
                        z88 z88Var = (z88) qod.a(parcel, z88.CREATOR);
                        a(parcel);
                        ((Status) qod.a(parcel, Status.CREATOR)).getClass();
                        w3d.b();
                        break;
                    case 5:
                        ob9 ob9Var = (ob9) qod.a(parcel, ob9.CREATOR);
                        a(parcel);
                        ((Status) qod.a(parcel, Status.CREATOR)).getClass();
                        w3d.b();
                        break;
                    case 6:
                        i23 i23Var = (i23) qod.a(parcel, i23.CREATOR);
                        a(parcel);
                        ((Status) qod.a(parcel, Status.CREATOR)).getClass();
                        w3d.b();
                        break;
                    case 7:
                        Status status9 = (Status) qod.a(parcel, Status.CREATOR);
                        c23 c23Var = (c23) qod.a(parcel, c23.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                g3f.a(status9, c23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        nb9 nb9Var = (nb9) qod.a(parcel, nb9.CREATOR);
                        a(parcel);
                        ((Status) qod.a(parcel, Status.CREATOR)).getClass();
                        w3d.b();
                        break;
                    case 9:
                        ak2 ak2Var = (ak2) qod.a(parcel, ak2.CREATOR);
                        a(parcel);
                        ((Status) qod.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        yna ynaVar = (yna) qod.a(parcel, yna.CREATOR);
                        a(parcel);
                        ((Status) qod.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        bk2 bk2Var = (bk2) qod.a(parcel, bk2.CREATOR);
                        a(parcel);
                        ((Status) qod.a(parcel, Status.CREATOR)).getClass();
                        w3d.b();
                        break;
                    case 12:
                        xq5 xq5Var = (xq5) qod.a(parcel, xq5.CREATOR);
                        a(parcel);
                        ((Status) qod.a(parcel, Status.CREATOR)).getClass();
                        w3d.b();
                        break;
                    case 13:
                        q84 q84Var = (q84) qod.a(parcel, q84.CREATOR);
                        a(parcel);
                        ((Status) qod.a(parcel, Status.CREATOR)).getClass();
                        w3d.b();
                        break;
                    case 14:
                        l43 l43Var = (l43) qod.a(parcel, l43.CREATOR);
                        a(parcel);
                        ((Status) qod.a(parcel, Status.CREATOR)).getClass();
                        w3d.b();
                        break;
                    case 15:
                        xj2 xj2Var = (xj2) qod.a(parcel, xj2.CREATOR);
                        a(parcel);
                        ((Status) qod.a(parcel, Status.CREATOR)).getClass();
                        w3d.b();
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
                ehf ehfVar = (ehf) this;
                if (i == 1) {
                    ehfVar.b.a(new iff((Status) zod.a(parcel, Status.CREATOR), (ucd) zod.a(parcel, ucd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    w3d.b();
                } else if (i == 3) {
                    Status status10 = (Status) zod.a(parcel, Status.CREATOR);
                    yu9 yu9Var = (yu9) zod.a(parcel, yu9.CREATOR);
                    w3d.b();
                } else if (i == 4) {
                    Status status11 = (Status) zod.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    w3d.b();
                } else if (i == 6) {
                    Status status12 = (Status) zod.a(parcel, Status.CREATOR);
                    r6e r6eVar = (r6e) zod.a(parcel, r6e.CREATOR);
                    w3d.b();
                } else if (i == 8) {
                    Status status13 = (Status) zod.a(parcel, Status.CREATOR);
                    gvd gvdVar = (gvd) zod.a(parcel, gvd.CREATOR);
                    w3d.b();
                } else if (i == 10) {
                    Status status14 = (Status) zod.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    w3d.b();
                } else if (i == 11) {
                    Status status15 = (Status) zod.a(parcel, Status.CREATOR);
                    w3d.b();
                } else if (i == 15) {
                    Status status16 = (Status) zod.a(parcel, Status.CREATOR);
                    ike ikeVar = (ike) zod.a(parcel, ike.CREATOR);
                    w3d.b();
                } else if (i == 16) {
                    Status status17 = (Status) zod.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    w3d.b();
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
                    Status status18 = (Status) yod.a(parcel, Status.CREATOR);
                    lr5 lr5Var = (lr5) yod.a(parcel, lr5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, lr5Var);
                        return true;
                    }
                    throw new BadParcelableException(mk9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) yod.a(parcel, Status.CREATOR);
                    r64 r64Var = (r64) yod.a(parcel, r64.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, r64Var);
                        return true;
                    }
                    throw new BadParcelableException(mk9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) apd.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) apd.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = apd.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = apd.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) apd.a(parcel, Status.CREATOR);
                        qpe qpeVar = (qpe) apd.a(parcel, qpe.CREATOR);
                        Bundle bundle6 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) apd.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) apd.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) apd.a(parcel, Status.CREATOR);
                        a0f a0fVar = (a0f) apd.a(parcel, a0f.CREATOR);
                        Bundle bundle9 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) apd.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) apd.a(parcel, Status.CREATOR);
                        uhd uhdVar = (uhd) apd.a(parcel, uhd.CREATOR);
                        Bundle bundle11 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) apd.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        R((Status) apd.a(parcel, Status.CREATOR), (c48) apd.a(parcel, c48.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) apd.a(parcel, Status.CREATOR);
                        fhf fhfVar = (fhf) apd.a(parcel, fhf.CREATOR);
                        Bundle bundle14 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) apd.a(parcel, Status.CREATOR);
                        a8f a8fVar = (a8f) apd.a(parcel, a8f.CREATOR);
                        Bundle bundle15 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) apd.a(parcel, Status.CREATOR);
                        adf adfVar = (adf) apd.a(parcel, adf.CREATOR);
                        Bundle bundle16 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) apd.a(parcel, Status.CREATOR);
                        b48 b48Var = (b48) apd.a(parcel, b48.CREATOR);
                        Bundle bundle18 = (Bundle) apd.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, c48 c48Var) {
    }

    public void S(int i, boolean z) {
    }

    public d7d(byte b) {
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

    public d7d(byte b, boolean z) {
        this.a = b;
    }
}
