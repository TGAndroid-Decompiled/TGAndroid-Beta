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
public abstract class oqd extends Binder implements IInterface {
    public final byte a;

    public oqd(String str, byte b) {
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
        int i = y7e.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, a26 a26Var);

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

    public abstract void f(Status status, nc4 nc4Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        jq createFromParcel;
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
                isd isdVar = (isd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = drd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    qrd createFromParcel3 = parcel.readInt() == 0 ? null : qrd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            hk0 hk0Var = nqd.l;
                            Log.i(hk0Var.b, hk0Var.b("Verification support info received.", new Object[0]));
                            hk0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            hk0 hk0Var2 = nqd.l;
                            Log.w(hk0Var2.b, hk0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        fnf.a(createFromParcel2, createFromParcel3, isdVar.b);
                        return true;
                    }
                    throw new BadParcelableException(bxb.i(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = drd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    ird createFromParcel5 = parcel.readInt() == 0 ? null : ird.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        pod.b();
                    } else {
                        throw new BadParcelableException(bxb.i(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = drd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    urd createFromParcel7 = parcel.readInt() == 0 ? null : urd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        pod.b();
                    } else {
                        throw new BadParcelableException(bxb.i(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                d9e d9eVar = (d9e) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = m0e.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        d9eVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(bxb.i(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                z8f z8fVar = (z8f) this;
                switch (i) {
                    case 1:
                        z8fVar.b.a((Status) s7e.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) s7e.a(parcel, Status.CREATOR);
                        pod.b();
                        break;
                    case 3:
                        Status status2 = (Status) s7e.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        pod.b();
                        break;
                    case 4:
                        Status status3 = (Status) s7e.a(parcel, Status.CREATOR);
                        pod.b();
                        break;
                    case 5:
                        Status status4 = (Status) s7e.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        pod.b();
                        break;
                    case 6:
                        Status status5 = (Status) s7e.a(parcel, Status.CREATOR);
                        uke[] ukeVarArr = (uke[]) parcel.createTypedArray(uke.CREATOR);
                        pod.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) s7e.a(parcel, DataHolder.CREATOR);
                        pod.b();
                        break;
                    case 8:
                        Status status6 = (Status) s7e.a(parcel, Status.CREATOR);
                        b8e b8eVar = (b8e) s7e.a(parcel, b8e.CREATOR);
                        pod.b();
                        break;
                    case 9:
                        Status status7 = (Status) s7e.a(parcel, Status.CREATOR);
                        b8e b8eVar2 = (b8e) s7e.a(parcel, b8e.CREATOR);
                        pod.b();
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
                l46 l46Var = (l46) this;
                TaskCompletionSource taskCompletionSource = l46Var.c;
                byte b = l46Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) y7e.a(parcel, Status.CREATOR);
                        km8 km8Var = (km8) y7e.a(parcel, km8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                fnf.a(status8, km8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        xp9 xp9Var = (xp9) y7e.a(parcel, xp9.CREATOR);
                        a(parcel);
                        ((Status) y7e.a(parcel, Status.CREATOR)).getClass();
                        pod.b();
                        break;
                    case 3:
                        on2 on2Var = (on2) y7e.a(parcel, on2.CREATOR);
                        a(parcel);
                        ((Status) y7e.a(parcel, Status.CREATOR)).getClass();
                        pod.b();
                        break;
                    case 4:
                        lm8 lm8Var = (lm8) y7e.a(parcel, lm8.CREATOR);
                        a(parcel);
                        ((Status) y7e.a(parcel, Status.CREATOR)).getClass();
                        pod.b();
                        break;
                    case 5:
                        mp9 mp9Var = (mp9) y7e.a(parcel, mp9.CREATOR);
                        a(parcel);
                        ((Status) y7e.a(parcel, Status.CREATOR)).getClass();
                        pod.b();
                        break;
                    case 6:
                        a63 a63Var = (a63) y7e.a(parcel, a63.CREATOR);
                        a(parcel);
                        ((Status) y7e.a(parcel, Status.CREATOR)).getClass();
                        pod.b();
                        break;
                    case 7:
                        Status status9 = (Status) y7e.a(parcel, Status.CREATOR);
                        u53 u53Var = (u53) y7e.a(parcel, u53.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                fnf.a(status9, u53Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        lp9 lp9Var = (lp9) y7e.a(parcel, lp9.CREATOR);
                        a(parcel);
                        ((Status) y7e.a(parcel, Status.CREATOR)).getClass();
                        pod.b();
                        break;
                    case 9:
                        hn2 hn2Var = (hn2) y7e.a(parcel, hn2.CREATOR);
                        a(parcel);
                        ((Status) y7e.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        z2b z2bVar = (z2b) y7e.a(parcel, z2b.CREATOR);
                        a(parcel);
                        ((Status) y7e.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        in2 in2Var = (in2) y7e.a(parcel, in2.CREATOR);
                        a(parcel);
                        ((Status) y7e.a(parcel, Status.CREATOR)).getClass();
                        pod.b();
                        break;
                    case 12:
                        k16 k16Var = (k16) y7e.a(parcel, k16.CREATOR);
                        a(parcel);
                        ((Status) y7e.a(parcel, Status.CREATOR)).getClass();
                        pod.b();
                        break;
                    case 13:
                        ue4 ue4Var = (ue4) y7e.a(parcel, ue4.CREATOR);
                        a(parcel);
                        ((Status) y7e.a(parcel, Status.CREATOR)).getClass();
                        pod.b();
                        break;
                    case 14:
                        e83 e83Var = (e83) y7e.a(parcel, e83.CREATOR);
                        a(parcel);
                        ((Status) y7e.a(parcel, Status.CREATOR)).getClass();
                        pod.b();
                        break;
                    case 15:
                        en2 en2Var = (en2) y7e.a(parcel, en2.CREATOR);
                        a(parcel);
                        ((Status) y7e.a(parcel, Status.CREATOR)).getClass();
                        pod.b();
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
                i0g i0gVar = (i0g) this;
                if (i == 1) {
                    i0gVar.b.a(new myf((Status) h8e.a(parcel, Status.CREATOR), (iwd) h8e.a(parcel, iwd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    pod.b();
                } else if (i == 3) {
                    Status status10 = (Status) h8e.a(parcel, Status.CREATOR);
                    f9a f9aVar = (f9a) h8e.a(parcel, f9a.CREATOR);
                    pod.b();
                } else if (i == 4) {
                    Status status11 = (Status) h8e.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    pod.b();
                } else if (i == 6) {
                    Status status12 = (Status) h8e.a(parcel, Status.CREATOR);
                    ype ypeVar = (ype) h8e.a(parcel, ype.CREATOR);
                    pod.b();
                } else if (i == 8) {
                    Status status13 = (Status) h8e.a(parcel, Status.CREATOR);
                    oee oeeVar = (oee) h8e.a(parcel, oee.CREATOR);
                    pod.b();
                } else if (i == 10) {
                    Status status14 = (Status) h8e.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    pod.b();
                } else if (i == 11) {
                    Status status15 = (Status) h8e.a(parcel, Status.CREATOR);
                    pod.b();
                } else if (i == 15) {
                    Status status16 = (Status) h8e.a(parcel, Status.CREATOR);
                    n3f n3fVar = (n3f) h8e.a(parcel, n3f.CREATOR);
                    pod.b();
                } else if (i == 16) {
                    Status status17 = (Status) h8e.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    pod.b();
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
                    Status status18 = (Status) g8e.a(parcel, Status.CREATOR);
                    a26 a26Var = (a26) g8e.a(parcel, a26.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, a26Var);
                        return true;
                    }
                    throw new BadParcelableException(bxb.i(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) g8e.a(parcel, Status.CREATOR);
                    nc4 nc4Var = (nc4) g8e.a(parcel, nc4.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, nc4Var);
                        return true;
                    }
                    throw new BadParcelableException(bxb.i(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) i8e.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) i8e.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = i8e.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = i8e.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) i8e.a(parcel, Status.CREATOR);
                        v8f v8fVar = (v8f) i8e.a(parcel, v8f.CREATOR);
                        Bundle bundle6 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) i8e.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) i8e.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) i8e.a(parcel, Status.CREATOR);
                        fjf fjfVar = (fjf) i8e.a(parcel, fjf.CREATOR);
                        Bundle bundle9 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) i8e.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) i8e.a(parcel, Status.CREATOR);
                        d1e d1eVar = (d1e) i8e.a(parcel, d1e.CREATOR);
                        Bundle bundle11 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) i8e.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        R((Status) i8e.a(parcel, Status.CREATOR), (qh8) i8e.a(parcel, qh8.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) i8e.a(parcel, Status.CREATOR);
                        j0g j0gVar = (j0g) i8e.a(parcel, j0g.CREATOR);
                        Bundle bundle14 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) i8e.a(parcel, Status.CREATOR);
                        erf erfVar = (erf) i8e.a(parcel, erf.CREATOR);
                        Bundle bundle15 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) i8e.a(parcel, Status.CREATOR);
                        fwf fwfVar = (fwf) i8e.a(parcel, fwf.CREATOR);
                        Bundle bundle16 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) i8e.a(parcel, Status.CREATOR);
                        ph8 ph8Var = (ph8) i8e.a(parcel, ph8.CREATOR);
                        Bundle bundle18 = (Bundle) i8e.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, qh8 qh8Var) {
    }

    public void S(int i, boolean z) {
    }

    public oqd(byte b) {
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

    public oqd(byte b, boolean z) {
        this.a = b;
    }
}
