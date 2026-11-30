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
public abstract class j8d extends Binder implements IInterface {
    public final byte a;

    public j8d(String str, byte b) {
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
        int i = wpd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, tr5 tr5Var);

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

    public abstract void f(Status status, y54 y54Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        io createFromParcel;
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
                dad dadVar = (dad) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = y8d.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    l9d createFromParcel3 = parcel.readInt() == 0 ? null : l9d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? io.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            mh0 mh0Var = i8d.l;
                            Log.i(mh0Var.b, mh0Var.b("Verification support info received.", new Object[0]));
                            mh0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            mh0 mh0Var2 = i8d.l;
                            Log.w(mh0Var2.b, mh0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        n4f.a(createFromParcel2, createFromParcel3, dadVar.b);
                        return true;
                    }
                    throw new BadParcelableException(jl9.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = y8d.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    d9d createFromParcel5 = parcel.readInt() == 0 ? null : d9d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? io.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        p4d.b();
                    } else {
                        throw new BadParcelableException(jl9.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = y8d.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    p9d createFromParcel7 = parcel.readInt() == 0 ? null : p9d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? io.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        p4d.b();
                    } else {
                        throw new BadParcelableException(jl9.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                brd brdVar = (brd) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = jid.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        brdVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(jl9.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                are areVar = (are) this;
                switch (i) {
                    case 1:
                        areVar.b.a((Status) qpd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) qpd.a(parcel, Status.CREATOR);
                        p4d.b();
                        break;
                    case 3:
                        Status status2 = (Status) qpd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        p4d.b();
                        break;
                    case 4:
                        Status status3 = (Status) qpd.a(parcel, Status.CREATOR);
                        p4d.b();
                        break;
                    case 5:
                        Status status4 = (Status) qpd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        p4d.b();
                        break;
                    case 6:
                        Status status5 = (Status) qpd.a(parcel, Status.CREATOR);
                        s2e[] s2eVarArr = (s2e[]) parcel.createTypedArray(s2e.CREATOR);
                        p4d.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) qpd.a(parcel, DataHolder.CREATOR);
                        p4d.b();
                        break;
                    case 8:
                        Status status6 = (Status) qpd.a(parcel, Status.CREATOR);
                        zpd zpdVar = (zpd) qpd.a(parcel, zpd.CREATOR);
                        p4d.b();
                        break;
                    case 9:
                        Status status7 = (Status) qpd.a(parcel, Status.CREATOR);
                        zpd zpdVar2 = (zpd) qpd.a(parcel, zpd.CREATOR);
                        p4d.b();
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
                vt5 vt5Var = (vt5) this;
                TaskCompletionSource taskCompletionSource = vt5Var.c;
                byte b = vt5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) wpd.a(parcel, Status.CREATOR);
                        u98 u98Var = (u98) wpd.a(parcel, u98.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                n4f.a(status8, u98Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        wc9 wc9Var = (wc9) wpd.a(parcel, wc9.CREATOR);
                        a(parcel);
                        ((Status) wpd.a(parcel, Status.CREATOR)).getClass();
                        p4d.b();
                        break;
                    case 3:
                        jj2 jj2Var = (jj2) wpd.a(parcel, jj2.CREATOR);
                        a(parcel);
                        ((Status) wpd.a(parcel, Status.CREATOR)).getClass();
                        p4d.b();
                        break;
                    case 4:
                        v98 v98Var = (v98) wpd.a(parcel, v98.CREATOR);
                        a(parcel);
                        ((Status) wpd.a(parcel, Status.CREATOR)).getClass();
                        p4d.b();
                        break;
                    case 5:
                        lc9 lc9Var = (lc9) wpd.a(parcel, lc9.CREATOR);
                        a(parcel);
                        ((Status) wpd.a(parcel, Status.CREATOR)).getClass();
                        p4d.b();
                        break;
                    case 6:
                        m13 m13Var = (m13) wpd.a(parcel, m13.CREATOR);
                        a(parcel);
                        ((Status) wpd.a(parcel, Status.CREATOR)).getClass();
                        p4d.b();
                        break;
                    case 7:
                        Status status9 = (Status) wpd.a(parcel, Status.CREATOR);
                        h13 h13Var = (h13) wpd.a(parcel, h13.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                n4f.a(status9, h13Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        kc9 kc9Var = (kc9) wpd.a(parcel, kc9.CREATOR);
                        a(parcel);
                        ((Status) wpd.a(parcel, Status.CREATOR)).getClass();
                        p4d.b();
                        break;
                    case 9:
                        cj2 cj2Var = (cj2) wpd.a(parcel, cj2.CREATOR);
                        a(parcel);
                        ((Status) wpd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        woa woaVar = (woa) wpd.a(parcel, woa.CREATOR);
                        a(parcel);
                        ((Status) wpd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        dj2 dj2Var = (dj2) wpd.a(parcel, dj2.CREATOR);
                        a(parcel);
                        ((Status) wpd.a(parcel, Status.CREATOR)).getClass();
                        p4d.b();
                        break;
                    case 12:
                        fr5 fr5Var = (fr5) wpd.a(parcel, fr5.CREATOR);
                        a(parcel);
                        ((Status) wpd.a(parcel, Status.CREATOR)).getClass();
                        p4d.b();
                        break;
                    case 13:
                        y74 y74Var = (y74) wpd.a(parcel, y74.CREATOR);
                        a(parcel);
                        ((Status) wpd.a(parcel, Status.CREATOR)).getClass();
                        p4d.b();
                        break;
                    case 14:
                        p33 p33Var = (p33) wpd.a(parcel, p33.CREATOR);
                        a(parcel);
                        ((Status) wpd.a(parcel, Status.CREATOR)).getClass();
                        p4d.b();
                        break;
                    case 15:
                        zi2 zi2Var = (zi2) wpd.a(parcel, zi2.CREATOR);
                        a(parcel);
                        ((Status) wpd.a(parcel, Status.CREATOR)).getClass();
                        p4d.b();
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
                kif kifVar = (kif) this;
                if (i == 1) {
                    kifVar.b.a(new ogf((Status) fqd.a(parcel, Status.CREATOR), (aed) fqd.a(parcel, aed.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    p4d.b();
                } else if (i == 3) {
                    Status status10 = (Status) fqd.a(parcel, Status.CREATOR);
                    wv9 wv9Var = (wv9) fqd.a(parcel, wv9.CREATOR);
                    p4d.b();
                } else if (i == 4) {
                    Status status11 = (Status) fqd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    p4d.b();
                } else if (i == 6) {
                    Status status12 = (Status) fqd.a(parcel, Status.CREATOR);
                    x7e x7eVar = (x7e) fqd.a(parcel, x7e.CREATOR);
                    p4d.b();
                } else if (i == 8) {
                    Status status13 = (Status) fqd.a(parcel, Status.CREATOR);
                    mwd mwdVar = (mwd) fqd.a(parcel, mwd.CREATOR);
                    p4d.b();
                } else if (i == 10) {
                    Status status14 = (Status) fqd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    p4d.b();
                } else if (i == 11) {
                    Status status15 = (Status) fqd.a(parcel, Status.CREATOR);
                    p4d.b();
                } else if (i == 15) {
                    Status status16 = (Status) fqd.a(parcel, Status.CREATOR);
                    ole oleVar = (ole) fqd.a(parcel, ole.CREATOR);
                    p4d.b();
                } else if (i == 16) {
                    Status status17 = (Status) fqd.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    p4d.b();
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
                    Status status18 = (Status) eqd.a(parcel, Status.CREATOR);
                    tr5 tr5Var = (tr5) eqd.a(parcel, tr5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, tr5Var);
                        return true;
                    }
                    throw new BadParcelableException(jl9.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) eqd.a(parcel, Status.CREATOR);
                    y54 y54Var = (y54) eqd.a(parcel, y54.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, y54Var);
                        return true;
                    }
                    throw new BadParcelableException(jl9.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) gqd.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) gqd.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = gqd.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = gqd.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) gqd.a(parcel, Status.CREATOR);
                        wqe wqeVar = (wqe) gqd.a(parcel, wqe.CREATOR);
                        Bundle bundle6 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) gqd.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) gqd.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) gqd.a(parcel, Status.CREATOR);
                        h1f h1fVar = (h1f) gqd.a(parcel, h1f.CREATOR);
                        Bundle bundle9 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) gqd.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) gqd.a(parcel, Status.CREATOR);
                        ajd ajdVar = (ajd) gqd.a(parcel, ajd.CREATOR);
                        Bundle bundle11 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) gqd.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        R((Status) gqd.a(parcel, Status.CREATOR), (z48) gqd.a(parcel, z48.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) gqd.a(parcel, Status.CREATOR);
                        lif lifVar = (lif) gqd.a(parcel, lif.CREATOR);
                        Bundle bundle14 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) gqd.a(parcel, Status.CREATOR);
                        g9f g9fVar = (g9f) gqd.a(parcel, g9f.CREATOR);
                        Bundle bundle15 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) gqd.a(parcel, Status.CREATOR);
                        gef gefVar = (gef) gqd.a(parcel, gef.CREATOR);
                        Bundle bundle16 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) gqd.a(parcel, Status.CREATOR);
                        y48 y48Var = (y48) gqd.a(parcel, y48.CREATOR);
                        Bundle bundle18 = (Bundle) gqd.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, z48 z48Var) {
    }

    public void S(int i, boolean z) {
    }

    public j8d(byte b) {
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

    public j8d(byte b, boolean z) {
        this.a = b;
    }
}
