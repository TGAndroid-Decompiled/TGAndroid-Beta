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
public abstract class hid extends Binder implements IInterface {
    public final byte a;

    public hid(String str, byte b) {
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
        int i = vzd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, mw5 mw5Var);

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
                bkd bkdVar = (bkd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = wid.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    jjd createFromParcel3 = parcel.readInt() == 0 ? null : jjd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            vi0 vi0Var = gid.l;
                            Log.i(vi0Var.b, vi0Var.b("Verification support info received.", new Object[0]));
                            vi0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            vi0 vi0Var2 = gid.l;
                            Log.w(vi0Var2.b, vi0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        oef.a(createFromParcel2, createFromParcel3, bkdVar.b);
                        return true;
                    }
                    throw new BadParcelableException(nu9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = wid.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    bjd createFromParcel5 = parcel.readInt() == 0 ? null : bjd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        hed.b();
                    } else {
                        throw new BadParcelableException(nu9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = wid.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    njd createFromParcel7 = parcel.readInt() == 0 ? null : njd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        hed.b();
                    } else {
                        throw new BadParcelableException(nu9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                b1e b1eVar = (b1e) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = hsd.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        b1eVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(nu9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                w0f w0fVar = (w0f) this;
                switch (i) {
                    case 1:
                        w0fVar.b.a((Status) pzd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) pzd.a(parcel, Status.CREATOR);
                        hed.b();
                        break;
                    case 3:
                        Status status2 = (Status) pzd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        hed.b();
                        break;
                    case 4:
                        Status status3 = (Status) pzd.a(parcel, Status.CREATOR);
                        hed.b();
                        break;
                    case 5:
                        Status status4 = (Status) pzd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        hed.b();
                        break;
                    case 6:
                        Status status5 = (Status) pzd.a(parcel, Status.CREATOR);
                        pce[] pceVarArr = (pce[]) parcel.createTypedArray(pce.CREATOR);
                        hed.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) pzd.a(parcel, DataHolder.CREATOR);
                        hed.b();
                        break;
                    case 8:
                        Status status6 = (Status) pzd.a(parcel, Status.CREATOR);
                        yzd yzdVar = (yzd) pzd.a(parcel, yzd.CREATOR);
                        hed.b();
                        break;
                    case 9:
                        Status status7 = (Status) pzd.a(parcel, Status.CREATOR);
                        yzd yzdVar2 = (yzd) pzd.a(parcel, yzd.CREATOR);
                        hed.b();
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
                py5 py5Var = (py5) this;
                TaskCompletionSource taskCompletionSource = py5Var.c;
                byte b = py5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) vzd.a(parcel, Status.CREATOR);
                        wg8 wg8Var = (wg8) vzd.a(parcel, wg8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                oef.a(status8, wg8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        ek9 ek9Var = (ek9) vzd.a(parcel, ek9.CREATOR);
                        a(parcel);
                        ((Status) vzd.a(parcel, Status.CREATOR)).getClass();
                        hed.b();
                        break;
                    case 3:
                        kl2 kl2Var = (kl2) vzd.a(parcel, kl2.CREATOR);
                        a(parcel);
                        ((Status) vzd.a(parcel, Status.CREATOR)).getClass();
                        hed.b();
                        break;
                    case 4:
                        xg8 xg8Var = (xg8) vzd.a(parcel, xg8.CREATOR);
                        a(parcel);
                        ((Status) vzd.a(parcel, Status.CREATOR)).getClass();
                        hed.b();
                        break;
                    case 5:
                        tj9 tj9Var = (tj9) vzd.a(parcel, tj9.CREATOR);
                        a(parcel);
                        ((Status) vzd.a(parcel, Status.CREATOR)).getClass();
                        hed.b();
                        break;
                    case 6:
                        r33 r33Var = (r33) vzd.a(parcel, r33.CREATOR);
                        a(parcel);
                        ((Status) vzd.a(parcel, Status.CREATOR)).getClass();
                        hed.b();
                        break;
                    case 7:
                        Status status9 = (Status) vzd.a(parcel, Status.CREATOR);
                        m33 m33Var = (m33) vzd.a(parcel, m33.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                oef.a(status9, m33Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        sj9 sj9Var = (sj9) vzd.a(parcel, sj9.CREATOR);
                        a(parcel);
                        ((Status) vzd.a(parcel, Status.CREATOR)).getClass();
                        hed.b();
                        break;
                    case 9:
                        dl2 dl2Var = (dl2) vzd.a(parcel, dl2.CREATOR);
                        a(parcel);
                        ((Status) vzd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        iwa iwaVar = (iwa) vzd.a(parcel, iwa.CREATOR);
                        a(parcel);
                        ((Status) vzd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        el2 el2Var = (el2) vzd.a(parcel, el2.CREATOR);
                        a(parcel);
                        ((Status) vzd.a(parcel, Status.CREATOR)).getClass();
                        hed.b();
                        break;
                    case 12:
                        yv5 yv5Var = (yv5) vzd.a(parcel, yv5.CREATOR);
                        a(parcel);
                        ((Status) vzd.a(parcel, Status.CREATOR)).getClass();
                        hed.b();
                        break;
                    case 13:
                        ja4 ja4Var = (ja4) vzd.a(parcel, ja4.CREATOR);
                        a(parcel);
                        ((Status) vzd.a(parcel, Status.CREATOR)).getClass();
                        hed.b();
                        break;
                    case 14:
                        u53 u53Var = (u53) vzd.a(parcel, u53.CREATOR);
                        a(parcel);
                        ((Status) vzd.a(parcel, Status.CREATOR)).getClass();
                        hed.b();
                        break;
                    case 15:
                        al2 al2Var = (al2) vzd.a(parcel, al2.CREATOR);
                        a(parcel);
                        ((Status) vzd.a(parcel, Status.CREATOR)).getClass();
                        hed.b();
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
                hsf hsfVar = (hsf) this;
                if (i == 1) {
                    hsfVar.b.a(new lqf((Status) f0e.a(parcel, Status.CREATOR), (xnd) f0e.a(parcel, xnd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    hed.b();
                } else if (i == 3) {
                    Status status10 = (Status) f0e.a(parcel, Status.CREATOR);
                    y2a y2aVar = (y2a) f0e.a(parcel, y2a.CREATOR);
                    hed.b();
                } else if (i == 4) {
                    Status status11 = (Status) f0e.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    hed.b();
                } else if (i == 6) {
                    Status status12 = (Status) f0e.a(parcel, Status.CREATOR);
                    vhe vheVar = (vhe) f0e.a(parcel, vhe.CREATOR);
                    hed.b();
                } else if (i == 8) {
                    Status status13 = (Status) f0e.a(parcel, Status.CREATOR);
                    k6e k6eVar = (k6e) f0e.a(parcel, k6e.CREATOR);
                    hed.b();
                } else if (i == 10) {
                    Status status14 = (Status) f0e.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    hed.b();
                } else if (i == 11) {
                    Status status15 = (Status) f0e.a(parcel, Status.CREATOR);
                    hed.b();
                } else if (i == 15) {
                    Status status16 = (Status) f0e.a(parcel, Status.CREATOR);
                    kve kveVar = (kve) f0e.a(parcel, kve.CREATOR);
                    hed.b();
                } else if (i == 16) {
                    Status status17 = (Status) f0e.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    hed.b();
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
                    Status status18 = (Status) e0e.a(parcel, Status.CREATOR);
                    mw5 mw5Var = (mw5) e0e.a(parcel, mw5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, mw5Var);
                        return true;
                    }
                    throw new BadParcelableException(nu9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) e0e.a(parcel, Status.CREATOR);
                    j84 j84Var = (j84) e0e.a(parcel, j84.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, j84Var);
                        return true;
                    }
                    throw new BadParcelableException(nu9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) g0e.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) g0e.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = g0e.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = g0e.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) g0e.a(parcel, Status.CREATOR);
                        s0f s0fVar = (s0f) g0e.a(parcel, s0f.CREATOR);
                        Bundle bundle6 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) g0e.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) g0e.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) g0e.a(parcel, Status.CREATOR);
                        dbf dbfVar = (dbf) g0e.a(parcel, dbf.CREATOR);
                        Bundle bundle9 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) g0e.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) g0e.a(parcel, Status.CREATOR);
                        ysd ysdVar = (ysd) g0e.a(parcel, ysd.CREATOR);
                        Bundle bundle11 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) g0e.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        R((Status) g0e.a(parcel, Status.CREATOR), (cc8) g0e.a(parcel, cc8.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) g0e.a(parcel, Status.CREATOR);
                        isf isfVar = (isf) g0e.a(parcel, isf.CREATOR);
                        Bundle bundle14 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) g0e.a(parcel, Status.CREATOR);
                        djf djfVar = (djf) g0e.a(parcel, djf.CREATOR);
                        Bundle bundle15 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) g0e.a(parcel, Status.CREATOR);
                        dof dofVar = (dof) g0e.a(parcel, dof.CREATOR);
                        Bundle bundle16 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) g0e.a(parcel, Status.CREATOR);
                        bc8 bc8Var = (bc8) g0e.a(parcel, bc8.CREATOR);
                        Bundle bundle18 = (Bundle) g0e.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, cc8 cc8Var) {
    }

    public void S(int i, boolean z) {
    }

    public hid(byte b) {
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
