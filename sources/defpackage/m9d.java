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
public abstract class m9d extends Binder implements IInterface {
    public final byte a;

    public m9d(String str, byte b) {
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
        int i = zqd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, qs5 qs5Var);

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

    public abstract void f(Status status, u64 u64Var);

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
                gbd gbdVar = (gbd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = bad.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    oad createFromParcel3 = parcel.readInt() == 0 ? null : oad.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            wh0 wh0Var = l9d.l;
                            Log.i(wh0Var.b, wh0Var.b("Verification support info received.", new Object[0]));
                            wh0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            wh0 wh0Var2 = l9d.l;
                            Log.w(wh0Var2.b, wh0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        q5f.a(createFromParcel2, createFromParcel3, gbdVar.b);
                        return true;
                    }
                    throw new BadParcelableException(mm9.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = bad.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    gad createFromParcel5 = parcel.readInt() == 0 ? null : gad.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        s5d.b();
                    } else {
                        throw new BadParcelableException(mm9.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = bad.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    sad createFromParcel7 = parcel.readInt() == 0 ? null : sad.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        s5d.b();
                    } else {
                        throw new BadParcelableException(mm9.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                esd esdVar = (esd) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = mjd.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        esdVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(mm9.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                cse cseVar = (cse) this;
                switch (i) {
                    case 1:
                        cseVar.b.a((Status) tqd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) tqd.a(parcel, Status.CREATOR);
                        s5d.b();
                        break;
                    case 3:
                        Status status2 = (Status) tqd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        s5d.b();
                        break;
                    case 4:
                        Status status3 = (Status) tqd.a(parcel, Status.CREATOR);
                        s5d.b();
                        break;
                    case 5:
                        Status status4 = (Status) tqd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        s5d.b();
                        break;
                    case 6:
                        Status status5 = (Status) tqd.a(parcel, Status.CREATOR);
                        v3e[] v3eVarArr = (v3e[]) parcel.createTypedArray(v3e.CREATOR);
                        s5d.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) tqd.a(parcel, DataHolder.CREATOR);
                        s5d.b();
                        break;
                    case 8:
                        Status status6 = (Status) tqd.a(parcel, Status.CREATOR);
                        crd crdVar = (crd) tqd.a(parcel, crd.CREATOR);
                        s5d.b();
                        break;
                    case 9:
                        Status status7 = (Status) tqd.a(parcel, Status.CREATOR);
                        crd crdVar2 = (crd) tqd.a(parcel, crd.CREATOR);
                        s5d.b();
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
                tu5 tu5Var = (tu5) this;
                TaskCompletionSource taskCompletionSource = tu5Var.c;
                byte b = tu5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) zqd.a(parcel, Status.CREATOR);
                        ya8 ya8Var = (ya8) zqd.a(parcel, ya8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                q5f.a(status8, ya8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        ae9 ae9Var = (ae9) zqd.a(parcel, ae9.CREATOR);
                        a(parcel);
                        ((Status) zqd.a(parcel, Status.CREATOR)).getClass();
                        s5d.b();
                        break;
                    case 3:
                        ck2 ck2Var = (ck2) zqd.a(parcel, ck2.CREATOR);
                        a(parcel);
                        ((Status) zqd.a(parcel, Status.CREATOR)).getClass();
                        s5d.b();
                        break;
                    case 4:
                        za8 za8Var = (za8) zqd.a(parcel, za8.CREATOR);
                        a(parcel);
                        ((Status) zqd.a(parcel, Status.CREATOR)).getClass();
                        s5d.b();
                        break;
                    case 5:
                        pd9 pd9Var = (pd9) zqd.a(parcel, pd9.CREATOR);
                        a(parcel);
                        ((Status) zqd.a(parcel, Status.CREATOR)).getClass();
                        s5d.b();
                        break;
                    case 6:
                        g23 g23Var = (g23) zqd.a(parcel, g23.CREATOR);
                        a(parcel);
                        ((Status) zqd.a(parcel, Status.CREATOR)).getClass();
                        s5d.b();
                        break;
                    case 7:
                        Status status9 = (Status) zqd.a(parcel, Status.CREATOR);
                        a23 a23Var = (a23) zqd.a(parcel, a23.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                q5f.a(status9, a23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        od9 od9Var = (od9) zqd.a(parcel, od9.CREATOR);
                        a(parcel);
                        ((Status) zqd.a(parcel, Status.CREATOR)).getClass();
                        s5d.b();
                        break;
                    case 9:
                        vj2 vj2Var = (vj2) zqd.a(parcel, vj2.CREATOR);
                        a(parcel);
                        ((Status) zqd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        dqa dqaVar = (dqa) zqd.a(parcel, dqa.CREATOR);
                        a(parcel);
                        ((Status) zqd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        wj2 wj2Var = (wj2) zqd.a(parcel, wj2.CREATOR);
                        a(parcel);
                        ((Status) zqd.a(parcel, Status.CREATOR)).getClass();
                        s5d.b();
                        break;
                    case 12:
                        cs5 cs5Var = (cs5) zqd.a(parcel, cs5.CREATOR);
                        a(parcel);
                        ((Status) zqd.a(parcel, Status.CREATOR)).getClass();
                        s5d.b();
                        break;
                    case 13:
                        u84 u84Var = (u84) zqd.a(parcel, u84.CREATOR);
                        a(parcel);
                        ((Status) zqd.a(parcel, Status.CREATOR)).getClass();
                        s5d.b();
                        break;
                    case 14:
                        k43 k43Var = (k43) zqd.a(parcel, k43.CREATOR);
                        a(parcel);
                        ((Status) zqd.a(parcel, Status.CREATOR)).getClass();
                        s5d.b();
                        break;
                    case 15:
                        sj2 sj2Var = (sj2) zqd.a(parcel, sj2.CREATOR);
                        a(parcel);
                        ((Status) zqd.a(parcel, Status.CREATOR)).getClass();
                        s5d.b();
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
                mjf mjfVar = (mjf) this;
                if (i == 1) {
                    mjfVar.b.a(new qhf((Status) ird.a(parcel, Status.CREATOR), (dfd) ird.a(parcel, dfd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    s5d.b();
                } else if (i == 3) {
                    Status status10 = (Status) ird.a(parcel, Status.CREATOR);
                    yw9 yw9Var = (yw9) ird.a(parcel, yw9.CREATOR);
                    s5d.b();
                } else if (i == 4) {
                    Status status11 = (Status) ird.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    s5d.b();
                } else if (i == 6) {
                    Status status12 = (Status) ird.a(parcel, Status.CREATOR);
                    a9e a9eVar = (a9e) ird.a(parcel, a9e.CREATOR);
                    s5d.b();
                } else if (i == 8) {
                    Status status13 = (Status) ird.a(parcel, Status.CREATOR);
                    pxd pxdVar = (pxd) ird.a(parcel, pxd.CREATOR);
                    s5d.b();
                } else if (i == 10) {
                    Status status14 = (Status) ird.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    s5d.b();
                } else if (i == 11) {
                    Status status15 = (Status) ird.a(parcel, Status.CREATOR);
                    s5d.b();
                } else if (i == 15) {
                    Status status16 = (Status) ird.a(parcel, Status.CREATOR);
                    qme qmeVar = (qme) ird.a(parcel, qme.CREATOR);
                    s5d.b();
                } else if (i == 16) {
                    Status status17 = (Status) ird.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    s5d.b();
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
                    Status status18 = (Status) hrd.a(parcel, Status.CREATOR);
                    qs5 qs5Var = (qs5) hrd.a(parcel, qs5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, qs5Var);
                        return true;
                    }
                    throw new BadParcelableException(mm9.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) hrd.a(parcel, Status.CREATOR);
                    u64 u64Var = (u64) hrd.a(parcel, u64.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, u64Var);
                        return true;
                    }
                    throw new BadParcelableException(mm9.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) jrd.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) jrd.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = jrd.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = jrd.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) jrd.a(parcel, Status.CREATOR);
                        yre yreVar = (yre) jrd.a(parcel, yre.CREATOR);
                        Bundle bundle6 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) jrd.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) jrd.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) jrd.a(parcel, Status.CREATOR);
                        j2f j2fVar = (j2f) jrd.a(parcel, j2f.CREATOR);
                        Bundle bundle9 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) jrd.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) jrd.a(parcel, Status.CREATOR);
                        dkd dkdVar = (dkd) jrd.a(parcel, dkd.CREATOR);
                        Bundle bundle11 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) jrd.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        R((Status) jrd.a(parcel, Status.CREATOR), (c68) jrd.a(parcel, c68.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) jrd.a(parcel, Status.CREATOR);
                        njf njfVar = (njf) jrd.a(parcel, njf.CREATOR);
                        Bundle bundle14 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) jrd.a(parcel, Status.CREATOR);
                        iaf iafVar = (iaf) jrd.a(parcel, iaf.CREATOR);
                        Bundle bundle15 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) jrd.a(parcel, Status.CREATOR);
                        iff iffVar = (iff) jrd.a(parcel, iff.CREATOR);
                        Bundle bundle16 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) jrd.a(parcel, Status.CREATOR);
                        b68 b68Var = (b68) jrd.a(parcel, b68.CREATOR);
                        Bundle bundle18 = (Bundle) jrd.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, c68 c68Var) {
    }

    public void S(int i, boolean z) {
    }

    public m9d(byte b) {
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
