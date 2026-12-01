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
public abstract class n9d extends Binder implements IInterface {
    public final byte a;

    public n9d(String str, byte b) {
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
        int i = ard.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, ps5 ps5Var);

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

    public abstract void f(Status status, t64 t64Var);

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
                hbd hbdVar = (hbd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = cad.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    pad createFromParcel3 = parcel.readInt() == 0 ? null : pad.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            wh0 wh0Var = m9d.l;
                            Log.i(wh0Var.b, wh0Var.b("Verification support info received.", new Object[0]));
                            wh0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            wh0 wh0Var2 = m9d.l;
                            Log.w(wh0Var2.b, wh0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        r5f.a(createFromParcel2, createFromParcel3, hbdVar.b);
                        return true;
                    }
                    throw new BadParcelableException(nm9.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = cad.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    had createFromParcel5 = parcel.readInt() == 0 ? null : had.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        u5d.b();
                    } else {
                        throw new BadParcelableException(nm9.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = cad.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    tad createFromParcel7 = parcel.readInt() == 0 ? null : tad.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        u5d.b();
                    } else {
                        throw new BadParcelableException(nm9.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                fsd fsdVar = (fsd) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = njd.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        fsdVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(nm9.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                dse dseVar = (dse) this;
                switch (i) {
                    case 1:
                        dseVar.b.a((Status) uqd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) uqd.a(parcel, Status.CREATOR);
                        u5d.b();
                        break;
                    case 3:
                        Status status2 = (Status) uqd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        u5d.b();
                        break;
                    case 4:
                        Status status3 = (Status) uqd.a(parcel, Status.CREATOR);
                        u5d.b();
                        break;
                    case 5:
                        Status status4 = (Status) uqd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        u5d.b();
                        break;
                    case 6:
                        Status status5 = (Status) uqd.a(parcel, Status.CREATOR);
                        w3e[] w3eVarArr = (w3e[]) parcel.createTypedArray(w3e.CREATOR);
                        u5d.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) uqd.a(parcel, DataHolder.CREATOR);
                        u5d.b();
                        break;
                    case 8:
                        Status status6 = (Status) uqd.a(parcel, Status.CREATOR);
                        drd drdVar = (drd) uqd.a(parcel, drd.CREATOR);
                        u5d.b();
                        break;
                    case 9:
                        Status status7 = (Status) uqd.a(parcel, Status.CREATOR);
                        drd drdVar2 = (drd) uqd.a(parcel, drd.CREATOR);
                        u5d.b();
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
                su5 su5Var = (su5) this;
                TaskCompletionSource taskCompletionSource = su5Var.c;
                byte b = su5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) ard.a(parcel, Status.CREATOR);
                        za8 za8Var = (za8) ard.a(parcel, za8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                r5f.a(status8, za8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        be9 be9Var = (be9) ard.a(parcel, be9.CREATOR);
                        a(parcel);
                        ((Status) ard.a(parcel, Status.CREATOR)).getClass();
                        u5d.b();
                        break;
                    case 3:
                        ck2 ck2Var = (ck2) ard.a(parcel, ck2.CREATOR);
                        a(parcel);
                        ((Status) ard.a(parcel, Status.CREATOR)).getClass();
                        u5d.b();
                        break;
                    case 4:
                        ab8 ab8Var = (ab8) ard.a(parcel, ab8.CREATOR);
                        a(parcel);
                        ((Status) ard.a(parcel, Status.CREATOR)).getClass();
                        u5d.b();
                        break;
                    case 5:
                        qd9 qd9Var = (qd9) ard.a(parcel, qd9.CREATOR);
                        a(parcel);
                        ((Status) ard.a(parcel, Status.CREATOR)).getClass();
                        u5d.b();
                        break;
                    case 6:
                        g23 g23Var = (g23) ard.a(parcel, g23.CREATOR);
                        a(parcel);
                        ((Status) ard.a(parcel, Status.CREATOR)).getClass();
                        u5d.b();
                        break;
                    case 7:
                        Status status9 = (Status) ard.a(parcel, Status.CREATOR);
                        a23 a23Var = (a23) ard.a(parcel, a23.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                r5f.a(status9, a23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        pd9 pd9Var = (pd9) ard.a(parcel, pd9.CREATOR);
                        a(parcel);
                        ((Status) ard.a(parcel, Status.CREATOR)).getClass();
                        u5d.b();
                        break;
                    case 9:
                        vj2 vj2Var = (vj2) ard.a(parcel, vj2.CREATOR);
                        a(parcel);
                        ((Status) ard.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        eqa eqaVar = (eqa) ard.a(parcel, eqa.CREATOR);
                        a(parcel);
                        ((Status) ard.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        wj2 wj2Var = (wj2) ard.a(parcel, wj2.CREATOR);
                        a(parcel);
                        ((Status) ard.a(parcel, Status.CREATOR)).getClass();
                        u5d.b();
                        break;
                    case 12:
                        bs5 bs5Var = (bs5) ard.a(parcel, bs5.CREATOR);
                        a(parcel);
                        ((Status) ard.a(parcel, Status.CREATOR)).getClass();
                        u5d.b();
                        break;
                    case 13:
                        t84 t84Var = (t84) ard.a(parcel, t84.CREATOR);
                        a(parcel);
                        ((Status) ard.a(parcel, Status.CREATOR)).getClass();
                        u5d.b();
                        break;
                    case 14:
                        k43 k43Var = (k43) ard.a(parcel, k43.CREATOR);
                        a(parcel);
                        ((Status) ard.a(parcel, Status.CREATOR)).getClass();
                        u5d.b();
                        break;
                    case 15:
                        sj2 sj2Var = (sj2) ard.a(parcel, sj2.CREATOR);
                        a(parcel);
                        ((Status) ard.a(parcel, Status.CREATOR)).getClass();
                        u5d.b();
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
                njf njfVar = (njf) this;
                if (i == 1) {
                    njfVar.b.a(new rhf((Status) jrd.a(parcel, Status.CREATOR), (efd) jrd.a(parcel, efd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    u5d.b();
                } else if (i == 3) {
                    Status status10 = (Status) jrd.a(parcel, Status.CREATOR);
                    zw9 zw9Var = (zw9) jrd.a(parcel, zw9.CREATOR);
                    u5d.b();
                } else if (i == 4) {
                    Status status11 = (Status) jrd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    u5d.b();
                } else if (i == 6) {
                    Status status12 = (Status) jrd.a(parcel, Status.CREATOR);
                    b9e b9eVar = (b9e) jrd.a(parcel, b9e.CREATOR);
                    u5d.b();
                } else if (i == 8) {
                    Status status13 = (Status) jrd.a(parcel, Status.CREATOR);
                    qxd qxdVar = (qxd) jrd.a(parcel, qxd.CREATOR);
                    u5d.b();
                } else if (i == 10) {
                    Status status14 = (Status) jrd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    u5d.b();
                } else if (i == 11) {
                    Status status15 = (Status) jrd.a(parcel, Status.CREATOR);
                    u5d.b();
                } else if (i == 15) {
                    Status status16 = (Status) jrd.a(parcel, Status.CREATOR);
                    rme rmeVar = (rme) jrd.a(parcel, rme.CREATOR);
                    u5d.b();
                } else if (i == 16) {
                    Status status17 = (Status) jrd.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    u5d.b();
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
                    Status status18 = (Status) ird.a(parcel, Status.CREATOR);
                    ps5 ps5Var = (ps5) ird.a(parcel, ps5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, ps5Var);
                        return true;
                    }
                    throw new BadParcelableException(nm9.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) ird.a(parcel, Status.CREATOR);
                    t64 t64Var = (t64) ird.a(parcel, t64.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, t64Var);
                        return true;
                    }
                    throw new BadParcelableException(nm9.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) krd.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) krd.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = krd.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = krd.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) krd.a(parcel, Status.CREATOR);
                        zre zreVar = (zre) krd.a(parcel, zre.CREATOR);
                        Bundle bundle6 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) krd.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) krd.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) krd.a(parcel, Status.CREATOR);
                        k2f k2fVar = (k2f) krd.a(parcel, k2f.CREATOR);
                        Bundle bundle9 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) krd.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) krd.a(parcel, Status.CREATOR);
                        ekd ekdVar = (ekd) krd.a(parcel, ekd.CREATOR);
                        Bundle bundle11 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) krd.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        R((Status) krd.a(parcel, Status.CREATOR), (e68) krd.a(parcel, e68.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) krd.a(parcel, Status.CREATOR);
                        ojf ojfVar = (ojf) krd.a(parcel, ojf.CREATOR);
                        Bundle bundle14 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) krd.a(parcel, Status.CREATOR);
                        jaf jafVar = (jaf) krd.a(parcel, jaf.CREATOR);
                        Bundle bundle15 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) krd.a(parcel, Status.CREATOR);
                        jff jffVar = (jff) krd.a(parcel, jff.CREATOR);
                        Bundle bundle16 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) krd.a(parcel, Status.CREATOR);
                        d68 d68Var = (d68) krd.a(parcel, d68.CREATOR);
                        Bundle bundle18 = (Bundle) krd.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, e68 e68Var) {
    }

    public void S(int i, boolean z) {
    }

    public n9d(byte b) {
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
