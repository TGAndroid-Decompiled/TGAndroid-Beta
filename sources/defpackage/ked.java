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
public abstract class ked extends Binder implements IInterface {
    public final byte a;

    public ked(String str, byte b) {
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
        int i = xvd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, xv5 xv5Var);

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

    public abstract void f(Status status, j84 j84Var);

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
                egd egdVar = (egd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = zed.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    mfd createFromParcel3 = parcel.readInt() == 0 ? null : mfd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            vi0 vi0Var = jed.l;
                            Log.i(vi0Var.b, vi0Var.b("Verification support info received.", new Object[0]));
                            vi0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            vi0 vi0Var2 = jed.l;
                            Log.w(vi0Var2.b, vi0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        taf.a(createFromParcel2, createFromParcel3, egdVar.b);
                        return true;
                    }
                    throw new BadParcelableException(ms9.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = zed.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    efd createFromParcel5 = parcel.readInt() == 0 ? null : efd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        oad.b();
                    } else {
                        throw new BadParcelableException(ms9.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = zed.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    qfd createFromParcel7 = parcel.readInt() == 0 ? null : qfd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        oad.b();
                    } else {
                        throw new BadParcelableException(ms9.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                cxd cxdVar = (cxd) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = lod.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        cxdVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(ms9.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                axe axeVar = (axe) this;
                switch (i) {
                    case 1:
                        axeVar.b.a((Status) rvd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) rvd.a(parcel, Status.CREATOR);
                        oad.b();
                        break;
                    case 3:
                        Status status2 = (Status) rvd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        oad.b();
                        break;
                    case 4:
                        Status status3 = (Status) rvd.a(parcel, Status.CREATOR);
                        oad.b();
                        break;
                    case 5:
                        Status status4 = (Status) rvd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        oad.b();
                        break;
                    case 6:
                        Status status5 = (Status) rvd.a(parcel, Status.CREATOR);
                        t8e[] t8eVarArr = (t8e[]) parcel.createTypedArray(t8e.CREATOR);
                        oad.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) rvd.a(parcel, DataHolder.CREATOR);
                        oad.b();
                        break;
                    case 8:
                        Status status6 = (Status) rvd.a(parcel, Status.CREATOR);
                        awd awdVar = (awd) rvd.a(parcel, awd.CREATOR);
                        oad.b();
                        break;
                    case 9:
                        Status status7 = (Status) rvd.a(parcel, Status.CREATOR);
                        awd awdVar2 = (awd) rvd.a(parcel, awd.CREATOR);
                        oad.b();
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
                zx5 zx5Var = (zx5) this;
                TaskCompletionSource taskCompletionSource = zx5Var.c;
                byte b = zx5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) xvd.a(parcel, Status.CREATOR);
                        cf8 cf8Var = (cf8) xvd.a(parcel, cf8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                taf.a(status8, cf8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        di9 di9Var = (di9) xvd.a(parcel, di9.CREATOR);
                        a(parcel);
                        ((Status) xvd.a(parcel, Status.CREATOR)).getClass();
                        oad.b();
                        break;
                    case 3:
                        kl2 kl2Var = (kl2) xvd.a(parcel, kl2.CREATOR);
                        a(parcel);
                        ((Status) xvd.a(parcel, Status.CREATOR)).getClass();
                        oad.b();
                        break;
                    case 4:
                        df8 df8Var = (df8) xvd.a(parcel, df8.CREATOR);
                        a(parcel);
                        ((Status) xvd.a(parcel, Status.CREATOR)).getClass();
                        oad.b();
                        break;
                    case 5:
                        sh9 sh9Var = (sh9) xvd.a(parcel, sh9.CREATOR);
                        a(parcel);
                        ((Status) xvd.a(parcel, Status.CREATOR)).getClass();
                        oad.b();
                        break;
                    case 6:
                        v33 v33Var = (v33) xvd.a(parcel, v33.CREATOR);
                        a(parcel);
                        ((Status) xvd.a(parcel, Status.CREATOR)).getClass();
                        oad.b();
                        break;
                    case 7:
                        Status status9 = (Status) xvd.a(parcel, Status.CREATOR);
                        p33 p33Var = (p33) xvd.a(parcel, p33.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                taf.a(status9, p33Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        rh9 rh9Var = (rh9) xvd.a(parcel, rh9.CREATOR);
                        a(parcel);
                        ((Status) xvd.a(parcel, Status.CREATOR)).getClass();
                        oad.b();
                        break;
                    case 9:
                        dl2 dl2Var = (dl2) xvd.a(parcel, dl2.CREATOR);
                        a(parcel);
                        ((Status) xvd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        lua luaVar = (lua) xvd.a(parcel, lua.CREATOR);
                        a(parcel);
                        ((Status) xvd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        el2 el2Var = (el2) xvd.a(parcel, el2.CREATOR);
                        a(parcel);
                        ((Status) xvd.a(parcel, Status.CREATOR)).getClass();
                        oad.b();
                        break;
                    case 12:
                        jv5 jv5Var = (jv5) xvd.a(parcel, jv5.CREATOR);
                        a(parcel);
                        ((Status) xvd.a(parcel, Status.CREATOR)).getClass();
                        oad.b();
                        break;
                    case 13:
                        ja4 ja4Var = (ja4) xvd.a(parcel, ja4.CREATOR);
                        a(parcel);
                        ((Status) xvd.a(parcel, Status.CREATOR)).getClass();
                        oad.b();
                        break;
                    case 14:
                        z53 z53Var = (z53) xvd.a(parcel, z53.CREATOR);
                        a(parcel);
                        ((Status) xvd.a(parcel, Status.CREATOR)).getClass();
                        oad.b();
                        break;
                    case 15:
                        al2 al2Var = (al2) xvd.a(parcel, al2.CREATOR);
                        a(parcel);
                        ((Status) xvd.a(parcel, Status.CREATOR)).getClass();
                        oad.b();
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
                kof kofVar = (kof) this;
                if (i == 1) {
                    kofVar.b.a(new omf((Status) gwd.a(parcel, Status.CREATOR), (ckd) gwd.a(parcel, ckd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    oad.b();
                } else if (i == 3) {
                    Status status10 = (Status) gwd.a(parcel, Status.CREATOR);
                    z0a z0aVar = (z0a) gwd.a(parcel, z0a.CREATOR);
                    oad.b();
                } else if (i == 4) {
                    Status status11 = (Status) gwd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    oad.b();
                } else if (i == 6) {
                    Status status12 = (Status) gwd.a(parcel, Status.CREATOR);
                    yde ydeVar = (yde) gwd.a(parcel, yde.CREATOR);
                    oad.b();
                } else if (i == 8) {
                    Status status13 = (Status) gwd.a(parcel, Status.CREATOR);
                    n2e n2eVar = (n2e) gwd.a(parcel, n2e.CREATOR);
                    oad.b();
                } else if (i == 10) {
                    Status status14 = (Status) gwd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    oad.b();
                } else if (i == 11) {
                    Status status15 = (Status) gwd.a(parcel, Status.CREATOR);
                    oad.b();
                } else if (i == 15) {
                    Status status16 = (Status) gwd.a(parcel, Status.CREATOR);
                    ore oreVar = (ore) gwd.a(parcel, ore.CREATOR);
                    oad.b();
                } else if (i == 16) {
                    Status status17 = (Status) gwd.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    oad.b();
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
                    Status status18 = (Status) fwd.a(parcel, Status.CREATOR);
                    xv5 xv5Var = (xv5) fwd.a(parcel, xv5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, xv5Var);
                        return true;
                    }
                    throw new BadParcelableException(ms9.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) fwd.a(parcel, Status.CREATOR);
                    j84 j84Var = (j84) fwd.a(parcel, j84.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, j84Var);
                        return true;
                    }
                    throw new BadParcelableException(ms9.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) hwd.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) hwd.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = hwd.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = hwd.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) hwd.a(parcel, Status.CREATOR);
                        wwe wweVar = (wwe) hwd.a(parcel, wwe.CREATOR);
                        Bundle bundle6 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) hwd.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) hwd.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) hwd.a(parcel, Status.CREATOR);
                        g7f g7fVar = (g7f) hwd.a(parcel, g7f.CREATOR);
                        Bundle bundle9 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) hwd.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) hwd.a(parcel, Status.CREATOR);
                        cpd cpdVar = (cpd) hwd.a(parcel, cpd.CREATOR);
                        Bundle bundle11 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) hwd.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        R((Status) hwd.a(parcel, Status.CREATOR), (ha8) hwd.a(parcel, ha8.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) hwd.a(parcel, Status.CREATOR);
                        lof lofVar = (lof) hwd.a(parcel, lof.CREATOR);
                        Bundle bundle14 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) hwd.a(parcel, Status.CREATOR);
                        gff gffVar = (gff) hwd.a(parcel, gff.CREATOR);
                        Bundle bundle15 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) hwd.a(parcel, Status.CREATOR);
                        gkf gkfVar = (gkf) hwd.a(parcel, gkf.CREATOR);
                        Bundle bundle16 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) hwd.a(parcel, Status.CREATOR);
                        ga8 ga8Var = (ga8) hwd.a(parcel, ga8.CREATOR);
                        Bundle bundle18 = (Bundle) hwd.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, ha8 ha8Var) {
    }

    public void S(int i, boolean z) {
    }

    public ked(byte b) {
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
