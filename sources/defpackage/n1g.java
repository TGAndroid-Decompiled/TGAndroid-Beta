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
public abstract class n1g extends Binder implements IInterface {
    public final byte a;

    public n1g(String str, byte b) {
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
        int i = wig.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, gw5 gw5Var);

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

    public abstract void f(Status status, t84 t84Var);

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
                h3g h3gVar = (h3g) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = c2g.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    p2g createFromParcel3 = parcel.readInt() == 0 ? null : p2g.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? up.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            lj0 lj0Var = m1g.l;
                            Log.i(lj0Var.b, lj0Var.b("Verification support info received.", new Object[0]));
                            lj0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            lj0 lj0Var2 = m1g.l;
                            Log.w(lj0Var2.b, lj0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        wzh.a(createFromParcel2, createFromParcel3, h3gVar.b);
                        return true;
                    }
                    throw new BadParcelableException(emb.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = c2g.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    h2g createFromParcel5 = parcel.readInt() == 0 ? null : h2g.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? up.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        i1g.a();
                    } else {
                        throw new BadParcelableException(emb.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = c2g.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    t2g createFromParcel7 = parcel.readInt() == 0 ? null : t2g.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? up.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        i1g.a();
                    } else {
                        throw new BadParcelableException(emb.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                bkg bkgVar = (bkg) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = kbg.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        bkgVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(emb.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                vjh vjhVar = (vjh) this;
                switch (i) {
                    case 1:
                        vjhVar.b.a((Status) qig.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) qig.a(parcel, Status.CREATOR);
                        i1g.a();
                        break;
                    case 3:
                        Status status2 = (Status) qig.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        i1g.a();
                        break;
                    case 4:
                        Status status3 = (Status) qig.a(parcel, Status.CREATOR);
                        i1g.a();
                        break;
                    case 5:
                        Status status4 = (Status) qig.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        i1g.a();
                        break;
                    case 6:
                        Status status5 = (Status) qig.a(parcel, Status.CREATOR);
                        qvg[] qvgVarArr = (qvg[]) parcel.createTypedArray(qvg.CREATOR);
                        i1g.a();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) qig.a(parcel, DataHolder.CREATOR);
                        i1g.a();
                        break;
                    case 8:
                        Status status6 = (Status) qig.a(parcel, Status.CREATOR);
                        zig zigVar = (zig) qig.a(parcel, zig.CREATOR);
                        i1g.a();
                        break;
                    case 9:
                        Status status7 = (Status) qig.a(parcel, Status.CREATOR);
                        zig zigVar2 = (zig) qig.a(parcel, zig.CREATOR);
                        i1g.a();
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
                sy5 sy5Var = (sy5) this;
                TaskCompletionSource taskCompletionSource = sy5Var.c;
                byte b = sy5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) wig.a(parcel, Status.CREATOR);
                        cf8 cf8Var = (cf8) wig.a(parcel, cf8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                wzh.a(status8, cf8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        mh9 mh9Var = (mh9) wig.a(parcel, mh9.CREATOR);
                        a(parcel);
                        ((Status) wig.a(parcel, Status.CREATOR)).getClass();
                        i1g.a();
                        break;
                    case 3:
                        sk2 sk2Var = (sk2) wig.a(parcel, sk2.CREATOR);
                        a(parcel);
                        ((Status) wig.a(parcel, Status.CREATOR)).getClass();
                        i1g.a();
                        break;
                    case 4:
                        df8 df8Var = (df8) wig.a(parcel, df8.CREATOR);
                        a(parcel);
                        ((Status) wig.a(parcel, Status.CREATOR)).getClass();
                        i1g.a();
                        break;
                    case 5:
                        bh9 bh9Var = (bh9) wig.a(parcel, bh9.CREATOR);
                        a(parcel);
                        ((Status) wig.a(parcel, Status.CREATOR)).getClass();
                        i1g.a();
                        break;
                    case 6:
                        y23 y23Var = (y23) wig.a(parcel, y23.CREATOR);
                        a(parcel);
                        ((Status) wig.a(parcel, Status.CREATOR)).getClass();
                        i1g.a();
                        break;
                    case 7:
                        Status status9 = (Status) wig.a(parcel, Status.CREATOR);
                        t23 t23Var = (t23) wig.a(parcel, t23.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                wzh.a(status9, t23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        ah9 ah9Var = (ah9) wig.a(parcel, ah9.CREATOR);
                        a(parcel);
                        ((Status) wig.a(parcel, Status.CREATOR)).getClass();
                        i1g.a();
                        break;
                    case 9:
                        nk2 nk2Var = (nk2) wig.a(parcel, nk2.CREATOR);
                        a(parcel);
                        ((Status) wig.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        tsa tsaVar = (tsa) wig.a(parcel, tsa.CREATOR);
                        a(parcel);
                        ((Status) wig.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        ok2 ok2Var = (ok2) wig.a(parcel, ok2.CREATOR);
                        a(parcel);
                        ((Status) wig.a(parcel, Status.CREATOR)).getClass();
                        i1g.a();
                        break;
                    case 12:
                        qv5 qv5Var = (qv5) wig.a(parcel, qv5.CREATOR);
                        a(parcel);
                        ((Status) wig.a(parcel, Status.CREATOR)).getClass();
                        i1g.a();
                        break;
                    case 13:
                        ab4 ab4Var = (ab4) wig.a(parcel, ab4.CREATOR);
                        a(parcel);
                        ((Status) wig.a(parcel, Status.CREATOR)).getClass();
                        i1g.a();
                        break;
                    case 14:
                        b53 b53Var = (b53) wig.a(parcel, b53.CREATOR);
                        a(parcel);
                        ((Status) wig.a(parcel, Status.CREATOR)).getClass();
                        i1g.a();
                        break;
                    case 15:
                        kk2 kk2Var = (kk2) wig.a(parcel, kk2.CREATOR);
                        a(parcel);
                        ((Status) wig.a(parcel, Status.CREATOR)).getClass();
                        i1g.a();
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
                fbi fbiVar = (fbi) this;
                if (i == 1) {
                    fbiVar.b.a(new j9i((Status) fjg.a(parcel, Status.CREATOR), (e7g) fjg.a(parcel, e7g.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    i1g.a();
                } else if (i == 3) {
                    Status status10 = (Status) fjg.a(parcel, Status.CREATOR);
                    i0a i0aVar = (i0a) fjg.a(parcel, i0a.CREATOR);
                    i1g.a();
                } else if (i == 4) {
                    Status status11 = (Status) fjg.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    i1g.a();
                } else if (i == 6) {
                    Status status12 = (Status) fjg.a(parcel, Status.CREATOR);
                    v0h v0hVar = (v0h) fjg.a(parcel, v0h.CREATOR);
                    i1g.a();
                } else if (i == 8) {
                    Status status13 = (Status) fjg.a(parcel, Status.CREATOR);
                    kpg kpgVar = (kpg) fjg.a(parcel, kpg.CREATOR);
                    i1g.a();
                } else if (i == 10) {
                    Status status14 = (Status) fjg.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    i1g.a();
                } else if (i == 11) {
                    Status status15 = (Status) fjg.a(parcel, Status.CREATOR);
                    i1g.a();
                } else if (i == 15) {
                    Status status16 = (Status) fjg.a(parcel, Status.CREATOR);
                    jeh jehVar = (jeh) fjg.a(parcel, jeh.CREATOR);
                    i1g.a();
                } else if (i == 16) {
                    Status status17 = (Status) fjg.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    i1g.a();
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
                    Status status18 = (Status) ejg.a(parcel, Status.CREATOR);
                    gw5 gw5Var = (gw5) ejg.a(parcel, gw5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, gw5Var);
                        return true;
                    }
                    throw new BadParcelableException(emb.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) ejg.a(parcel, Status.CREATOR);
                    t84 t84Var = (t84) ejg.a(parcel, t84.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, t84Var);
                        return true;
                    }
                    throw new BadParcelableException(emb.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) gjg.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) gjg.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = gjg.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = gjg.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) gjg.a(parcel, Status.CREATOR);
                        rjh rjhVar = (rjh) gjg.a(parcel, rjh.CREATOR);
                        Bundle bundle6 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) gjg.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) gjg.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) gjg.a(parcel, Status.CREATOR);
                        buh buhVar = (buh) gjg.a(parcel, buh.CREATOR);
                        Bundle bundle9 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) gjg.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) gjg.a(parcel, Status.CREATOR);
                        bcg bcgVar = (bcg) gjg.a(parcel, bcg.CREATOR);
                        Bundle bundle11 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) gjg.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        R((Status) gjg.a(parcel, Status.CREATOR), (na8) gjg.a(parcel, na8.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) gjg.a(parcel, Status.CREATOR);
                        gbi gbiVar = (gbi) gjg.a(parcel, gbi.CREATOR);
                        Bundle bundle14 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) gjg.a(parcel, Status.CREATOR);
                        b2i b2iVar = (b2i) gjg.a(parcel, b2i.CREATOR);
                        Bundle bundle15 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) gjg.a(parcel, Status.CREATOR);
                        c7i c7iVar = (c7i) gjg.a(parcel, c7i.CREATOR);
                        Bundle bundle16 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) gjg.a(parcel, Status.CREATOR);
                        ma8 ma8Var = (ma8) gjg.a(parcel, ma8.CREATOR);
                        Bundle bundle18 = (Bundle) gjg.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, na8 na8Var) {
    }

    public void S(int i, boolean z) {
    }

    public n1g(byte b) {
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
