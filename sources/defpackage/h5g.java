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
public abstract class h5g extends Binder implements IInterface {
    public final byte a;

    public h5g(String str, byte b) {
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
        int i = qmg.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, iw5 iw5Var);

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

    public abstract void f(Status status, u84 u84Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        up createFromParcel;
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
                b7g b7gVar = (b7g) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = w5g.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    j6g createFromParcel3 = parcel.readInt() == 0 ? null : j6g.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? up.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            lj0 lj0Var = g5g.l;
                            Log.i(lj0Var.b, lj0Var.b("Verification support info received.", new Object[0]));
                            lj0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            lj0 lj0Var2 = g5g.l;
                            Log.w(lj0Var2.b, lj0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        o3i.a(createFromParcel2, createFromParcel3, b7gVar.b);
                        return true;
                    }
                    throw new BadParcelableException(mob.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = w5g.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    b6g createFromParcel5 = parcel.readInt() == 0 ? null : b6g.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? up.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        i3g.b();
                    } else {
                        throw new BadParcelableException(mob.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = w5g.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    n6g createFromParcel7 = parcel.readInt() == 0 ? null : n6g.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? up.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        i3g.b();
                    } else {
                        throw new BadParcelableException(mob.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                vng vngVar = (vng) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = efg.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        vngVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(mob.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                pnh pnhVar = (pnh) this;
                switch (i) {
                    case 1:
                        pnhVar.b.a((Status) kmg.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) kmg.a(parcel, Status.CREATOR);
                        i3g.b();
                        break;
                    case 3:
                        Status status2 = (Status) kmg.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        i3g.b();
                        break;
                    case 4:
                        Status status3 = (Status) kmg.a(parcel, Status.CREATOR);
                        i3g.b();
                        break;
                    case 5:
                        Status status4 = (Status) kmg.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        i3g.b();
                        break;
                    case 6:
                        Status status5 = (Status) kmg.a(parcel, Status.CREATOR);
                        kzg[] kzgVarArr = (kzg[]) parcel.createTypedArray(kzg.CREATOR);
                        i3g.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) kmg.a(parcel, DataHolder.CREATOR);
                        i3g.b();
                        break;
                    case 8:
                        Status status6 = (Status) kmg.a(parcel, Status.CREATOR);
                        tmg tmgVar = (tmg) kmg.a(parcel, tmg.CREATOR);
                        i3g.b();
                        break;
                    case 9:
                        Status status7 = (Status) kmg.a(parcel, Status.CREATOR);
                        tmg tmgVar2 = (tmg) kmg.a(parcel, tmg.CREATOR);
                        i3g.b();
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
                ty5 ty5Var = (ty5) this;
                TaskCompletionSource taskCompletionSource = ty5Var.c;
                byte b = ty5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) qmg.a(parcel, Status.CREATOR);
                        ug8 ug8Var = (ug8) qmg.a(parcel, ug8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                o3i.a(status8, ug8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        ej9 ej9Var = (ej9) qmg.a(parcel, ej9.CREATOR);
                        a(parcel);
                        ((Status) qmg.a(parcel, Status.CREATOR)).getClass();
                        i3g.b();
                        break;
                    case 3:
                        tk2 tk2Var = (tk2) qmg.a(parcel, tk2.CREATOR);
                        a(parcel);
                        ((Status) qmg.a(parcel, Status.CREATOR)).getClass();
                        i3g.b();
                        break;
                    case 4:
                        vg8 vg8Var = (vg8) qmg.a(parcel, vg8.CREATOR);
                        a(parcel);
                        ((Status) qmg.a(parcel, Status.CREATOR)).getClass();
                        i3g.b();
                        break;
                    case 5:
                        ti9 ti9Var = (ti9) qmg.a(parcel, ti9.CREATOR);
                        a(parcel);
                        ((Status) qmg.a(parcel, Status.CREATOR)).getClass();
                        i3g.b();
                        break;
                    case 6:
                        z23 z23Var = (z23) qmg.a(parcel, z23.CREATOR);
                        a(parcel);
                        ((Status) qmg.a(parcel, Status.CREATOR)).getClass();
                        i3g.b();
                        break;
                    case 7:
                        Status status9 = (Status) qmg.a(parcel, Status.CREATOR);
                        u23 u23Var = (u23) qmg.a(parcel, u23.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                o3i.a(status9, u23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        si9 si9Var = (si9) qmg.a(parcel, si9.CREATOR);
                        a(parcel);
                        ((Status) qmg.a(parcel, Status.CREATOR)).getClass();
                        i3g.b();
                        break;
                    case 9:
                        ok2 ok2Var = (ok2) qmg.a(parcel, ok2.CREATOR);
                        a(parcel);
                        ((Status) qmg.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        mua muaVar = (mua) qmg.a(parcel, mua.CREATOR);
                        a(parcel);
                        ((Status) qmg.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        pk2 pk2Var = (pk2) qmg.a(parcel, pk2.CREATOR);
                        a(parcel);
                        ((Status) qmg.a(parcel, Status.CREATOR)).getClass();
                        i3g.b();
                        break;
                    case 12:
                        sv5 sv5Var = (sv5) qmg.a(parcel, sv5.CREATOR);
                        a(parcel);
                        ((Status) qmg.a(parcel, Status.CREATOR)).getClass();
                        i3g.b();
                        break;
                    case 13:
                        bb4 bb4Var = (bb4) qmg.a(parcel, bb4.CREATOR);
                        a(parcel);
                        ((Status) qmg.a(parcel, Status.CREATOR)).getClass();
                        i3g.b();
                        break;
                    case 14:
                        c53 c53Var = (c53) qmg.a(parcel, c53.CREATOR);
                        a(parcel);
                        ((Status) qmg.a(parcel, Status.CREATOR)).getClass();
                        i3g.b();
                        break;
                    case 15:
                        lk2 lk2Var = (lk2) qmg.a(parcel, lk2.CREATOR);
                        a(parcel);
                        ((Status) qmg.a(parcel, Status.CREATOR)).getClass();
                        i3g.b();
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
                yei yeiVar = (yei) this;
                if (i == 1) {
                    yeiVar.b.a(new cdi((Status) zmg.a(parcel, Status.CREATOR), (yag) zmg.a(parcel, yag.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    i3g.b();
                } else if (i == 3) {
                    Status status10 = (Status) zmg.a(parcel, Status.CREATOR);
                    b2a b2aVar = (b2a) zmg.a(parcel, b2a.CREATOR);
                    i3g.b();
                } else if (i == 4) {
                    Status status11 = (Status) zmg.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    i3g.b();
                } else if (i == 6) {
                    Status status12 = (Status) zmg.a(parcel, Status.CREATOR);
                    p4h p4hVar = (p4h) zmg.a(parcel, p4h.CREATOR);
                    i3g.b();
                } else if (i == 8) {
                    Status status13 = (Status) zmg.a(parcel, Status.CREATOR);
                    etg etgVar = (etg) zmg.a(parcel, etg.CREATOR);
                    i3g.b();
                } else if (i == 10) {
                    Status status14 = (Status) zmg.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    i3g.b();
                } else if (i == 11) {
                    Status status15 = (Status) zmg.a(parcel, Status.CREATOR);
                    i3g.b();
                } else if (i == 15) {
                    Status status16 = (Status) zmg.a(parcel, Status.CREATOR);
                    dih dihVar = (dih) zmg.a(parcel, dih.CREATOR);
                    i3g.b();
                } else if (i == 16) {
                    Status status17 = (Status) zmg.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    i3g.b();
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
                    Status status18 = (Status) ymg.a(parcel, Status.CREATOR);
                    iw5 iw5Var = (iw5) ymg.a(parcel, iw5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, iw5Var);
                        return true;
                    }
                    throw new BadParcelableException(mob.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) ymg.a(parcel, Status.CREATOR);
                    u84 u84Var = (u84) ymg.a(parcel, u84.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, u84Var);
                        return true;
                    }
                    throw new BadParcelableException(mob.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) ang.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) ang.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = ang.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = ang.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) ang.a(parcel, Status.CREATOR);
                        lnh lnhVar = (lnh) ang.a(parcel, lnh.CREATOR);
                        Bundle bundle6 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) ang.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) ang.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) ang.a(parcel, Status.CREATOR);
                        vxh vxhVar = (vxh) ang.a(parcel, vxh.CREATOR);
                        Bundle bundle9 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) ang.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) ang.a(parcel, Status.CREATOR);
                        vfg vfgVar = (vfg) ang.a(parcel, vfg.CREATOR);
                        Bundle bundle11 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) ang.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        R((Status) ang.a(parcel, Status.CREATOR), (fc8) ang.a(parcel, fc8.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) ang.a(parcel, Status.CREATOR);
                        zei zeiVar = (zei) ang.a(parcel, zei.CREATOR);
                        Bundle bundle14 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) ang.a(parcel, Status.CREATOR);
                        u5i u5iVar = (u5i) ang.a(parcel, u5i.CREATOR);
                        Bundle bundle15 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) ang.a(parcel, Status.CREATOR);
                        vai vaiVar = (vai) ang.a(parcel, vai.CREATOR);
                        Bundle bundle16 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) ang.a(parcel, Status.CREATOR);
                        ec8 ec8Var = (ec8) ang.a(parcel, ec8.CREATOR);
                        Bundle bundle18 = (Bundle) ang.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, fc8 fc8Var) {
    }

    public void S(int i, boolean z) {
    }

    public h5g(byte b) {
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
