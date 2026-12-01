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
public abstract class j9d extends Binder implements IInterface {
    public final byte a;

    public j9d(String str, byte b) {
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
        int i = wqd.a;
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
                dbd dbdVar = (dbd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = y9d.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    lad createFromParcel3 = parcel.readInt() == 0 ? null : lad.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            wh0 wh0Var = i9d.l;
                            Log.i(wh0Var.b, wh0Var.b("Verification support info received.", new Object[0]));
                            wh0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            wh0 wh0Var2 = i9d.l;
                            Log.w(wh0Var2.b, wh0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        n5f.a(createFromParcel2, createFromParcel3, dbdVar.b);
                        return true;
                    }
                    throw new BadParcelableException(jm9.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = y9d.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    dad createFromParcel5 = parcel.readInt() == 0 ? null : dad.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        p5d.b();
                    } else {
                        throw new BadParcelableException(jm9.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = y9d.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    pad createFromParcel7 = parcel.readInt() == 0 ? null : pad.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        p5d.b();
                    } else {
                        throw new BadParcelableException(jm9.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                bsd bsdVar = (bsd) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = jjd.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        bsdVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(jm9.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                zre zreVar = (zre) this;
                switch (i) {
                    case 1:
                        zreVar.b.a((Status) qqd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) qqd.a(parcel, Status.CREATOR);
                        p5d.b();
                        break;
                    case 3:
                        Status status2 = (Status) qqd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        p5d.b();
                        break;
                    case 4:
                        Status status3 = (Status) qqd.a(parcel, Status.CREATOR);
                        p5d.b();
                        break;
                    case 5:
                        Status status4 = (Status) qqd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        p5d.b();
                        break;
                    case 6:
                        Status status5 = (Status) qqd.a(parcel, Status.CREATOR);
                        s3e[] s3eVarArr = (s3e[]) parcel.createTypedArray(s3e.CREATOR);
                        p5d.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) qqd.a(parcel, DataHolder.CREATOR);
                        p5d.b();
                        break;
                    case 8:
                        Status status6 = (Status) qqd.a(parcel, Status.CREATOR);
                        zqd zqdVar = (zqd) qqd.a(parcel, zqd.CREATOR);
                        p5d.b();
                        break;
                    case 9:
                        Status status7 = (Status) qqd.a(parcel, Status.CREATOR);
                        zqd zqdVar2 = (zqd) qqd.a(parcel, zqd.CREATOR);
                        p5d.b();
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
                        Status status8 = (Status) wqd.a(parcel, Status.CREATOR);
                        va8 va8Var = (va8) wqd.a(parcel, va8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                n5f.a(status8, va8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        xd9 xd9Var = (xd9) wqd.a(parcel, xd9.CREATOR);
                        a(parcel);
                        ((Status) wqd.a(parcel, Status.CREATOR)).getClass();
                        p5d.b();
                        break;
                    case 3:
                        ck2 ck2Var = (ck2) wqd.a(parcel, ck2.CREATOR);
                        a(parcel);
                        ((Status) wqd.a(parcel, Status.CREATOR)).getClass();
                        p5d.b();
                        break;
                    case 4:
                        wa8 wa8Var = (wa8) wqd.a(parcel, wa8.CREATOR);
                        a(parcel);
                        ((Status) wqd.a(parcel, Status.CREATOR)).getClass();
                        p5d.b();
                        break;
                    case 5:
                        md9 md9Var = (md9) wqd.a(parcel, md9.CREATOR);
                        a(parcel);
                        ((Status) wqd.a(parcel, Status.CREATOR)).getClass();
                        p5d.b();
                        break;
                    case 6:
                        g23 g23Var = (g23) wqd.a(parcel, g23.CREATOR);
                        a(parcel);
                        ((Status) wqd.a(parcel, Status.CREATOR)).getClass();
                        p5d.b();
                        break;
                    case 7:
                        Status status9 = (Status) wqd.a(parcel, Status.CREATOR);
                        a23 a23Var = (a23) wqd.a(parcel, a23.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                n5f.a(status9, a23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        ld9 ld9Var = (ld9) wqd.a(parcel, ld9.CREATOR);
                        a(parcel);
                        ((Status) wqd.a(parcel, Status.CREATOR)).getClass();
                        p5d.b();
                        break;
                    case 9:
                        vj2 vj2Var = (vj2) wqd.a(parcel, vj2.CREATOR);
                        a(parcel);
                        ((Status) wqd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        aqa aqaVar = (aqa) wqd.a(parcel, aqa.CREATOR);
                        a(parcel);
                        ((Status) wqd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        wj2 wj2Var = (wj2) wqd.a(parcel, wj2.CREATOR);
                        a(parcel);
                        ((Status) wqd.a(parcel, Status.CREATOR)).getClass();
                        p5d.b();
                        break;
                    case 12:
                        bs5 bs5Var = (bs5) wqd.a(parcel, bs5.CREATOR);
                        a(parcel);
                        ((Status) wqd.a(parcel, Status.CREATOR)).getClass();
                        p5d.b();
                        break;
                    case 13:
                        t84 t84Var = (t84) wqd.a(parcel, t84.CREATOR);
                        a(parcel);
                        ((Status) wqd.a(parcel, Status.CREATOR)).getClass();
                        p5d.b();
                        break;
                    case 14:
                        k43 k43Var = (k43) wqd.a(parcel, k43.CREATOR);
                        a(parcel);
                        ((Status) wqd.a(parcel, Status.CREATOR)).getClass();
                        p5d.b();
                        break;
                    case 15:
                        sj2 sj2Var = (sj2) wqd.a(parcel, sj2.CREATOR);
                        a(parcel);
                        ((Status) wqd.a(parcel, Status.CREATOR)).getClass();
                        p5d.b();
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
                jjf jjfVar = (jjf) this;
                if (i == 1) {
                    jjfVar.b.a(new nhf((Status) frd.a(parcel, Status.CREATOR), (afd) frd.a(parcel, afd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    p5d.b();
                } else if (i == 3) {
                    Status status10 = (Status) frd.a(parcel, Status.CREATOR);
                    vw9 vw9Var = (vw9) frd.a(parcel, vw9.CREATOR);
                    p5d.b();
                } else if (i == 4) {
                    Status status11 = (Status) frd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    p5d.b();
                } else if (i == 6) {
                    Status status12 = (Status) frd.a(parcel, Status.CREATOR);
                    x8e x8eVar = (x8e) frd.a(parcel, x8e.CREATOR);
                    p5d.b();
                } else if (i == 8) {
                    Status status13 = (Status) frd.a(parcel, Status.CREATOR);
                    mxd mxdVar = (mxd) frd.a(parcel, mxd.CREATOR);
                    p5d.b();
                } else if (i == 10) {
                    Status status14 = (Status) frd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    p5d.b();
                } else if (i == 11) {
                    Status status15 = (Status) frd.a(parcel, Status.CREATOR);
                    p5d.b();
                } else if (i == 15) {
                    Status status16 = (Status) frd.a(parcel, Status.CREATOR);
                    nme nmeVar = (nme) frd.a(parcel, nme.CREATOR);
                    p5d.b();
                } else if (i == 16) {
                    Status status17 = (Status) frd.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    p5d.b();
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
                    Status status18 = (Status) erd.a(parcel, Status.CREATOR);
                    ps5 ps5Var = (ps5) erd.a(parcel, ps5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, ps5Var);
                        return true;
                    }
                    throw new BadParcelableException(jm9.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) erd.a(parcel, Status.CREATOR);
                    t64 t64Var = (t64) erd.a(parcel, t64.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, t64Var);
                        return true;
                    }
                    throw new BadParcelableException(jm9.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) grd.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) grd.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = grd.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = grd.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) grd.a(parcel, Status.CREATOR);
                        vre vreVar = (vre) grd.a(parcel, vre.CREATOR);
                        Bundle bundle6 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) grd.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) grd.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) grd.a(parcel, Status.CREATOR);
                        g2f g2fVar = (g2f) grd.a(parcel, g2f.CREATOR);
                        Bundle bundle9 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) grd.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) grd.a(parcel, Status.CREATOR);
                        akd akdVar = (akd) grd.a(parcel, akd.CREATOR);
                        Bundle bundle11 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) grd.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        R((Status) grd.a(parcel, Status.CREATOR), (a68) grd.a(parcel, a68.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) grd.a(parcel, Status.CREATOR);
                        kjf kjfVar = (kjf) grd.a(parcel, kjf.CREATOR);
                        Bundle bundle14 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) grd.a(parcel, Status.CREATOR);
                        faf fafVar = (faf) grd.a(parcel, faf.CREATOR);
                        Bundle bundle15 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) grd.a(parcel, Status.CREATOR);
                        fff fffVar = (fff) grd.a(parcel, fff.CREATOR);
                        Bundle bundle16 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) grd.a(parcel, Status.CREATOR);
                        z58 z58Var = (z58) grd.a(parcel, z58.CREATOR);
                        Bundle bundle18 = (Bundle) grd.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, a68 a68Var) {
    }

    public void S(int i, boolean z) {
    }

    public j9d(byte b) {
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
