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
public abstract class scd extends Binder implements IInterface {
    public final byte a;

    public scd(String str, byte b) {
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
        int i = gud.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, cv5 cv5Var);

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

    public abstract void f(Status status, v74 v74Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        hp createFromParcel;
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
                med medVar = (med) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = hdd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    udd createFromParcel3 = parcel.readInt() == 0 ? null : udd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            vi0 vi0Var = rcd.l;
                            Log.i(vi0Var.b, vi0Var.b("Verification support info received.", new Object[0]));
                            vi0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            vi0 vi0Var2 = rcd.l;
                            Log.w(vi0Var2.b, vi0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        z8f.a(createFromParcel2, createFromParcel3, medVar.b);
                        return true;
                    }
                    throw new BadParcelableException(gp9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = hdd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    mdd createFromParcel5 = parcel.readInt() == 0 ? null : mdd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        t8d.b();
                    } else {
                        throw new BadParcelableException(gp9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = hdd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    ydd createFromParcel7 = parcel.readInt() == 0 ? null : ydd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        t8d.b();
                    } else {
                        throw new BadParcelableException(gp9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                lvd lvdVar = (lvd) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = tmd.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        lvdVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(gp9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                hve hveVar = (hve) this;
                switch (i) {
                    case 1:
                        hveVar.b.a((Status) aud.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) aud.a(parcel, Status.CREATOR);
                        t8d.b();
                        break;
                    case 3:
                        Status status2 = (Status) aud.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        t8d.b();
                        break;
                    case 4:
                        Status status3 = (Status) aud.a(parcel, Status.CREATOR);
                        t8d.b();
                        break;
                    case 5:
                        Status status4 = (Status) aud.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        t8d.b();
                        break;
                    case 6:
                        Status status5 = (Status) aud.a(parcel, Status.CREATOR);
                        b7e[] b7eVarArr = (b7e[]) parcel.createTypedArray(b7e.CREATOR);
                        t8d.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) aud.a(parcel, DataHolder.CREATOR);
                        t8d.b();
                        break;
                    case 8:
                        Status status6 = (Status) aud.a(parcel, Status.CREATOR);
                        jud judVar = (jud) aud.a(parcel, jud.CREATOR);
                        t8d.b();
                        break;
                    case 9:
                        Status status7 = (Status) aud.a(parcel, Status.CREATOR);
                        jud judVar2 = (jud) aud.a(parcel, jud.CREATOR);
                        t8d.b();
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
                dx5 dx5Var = (dx5) this;
                TaskCompletionSource taskCompletionSource = dx5Var.c;
                byte b = dx5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) gud.a(parcel, Status.CREATOR);
                        ae8 ae8Var = (ae8) gud.a(parcel, ae8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                z8f.a(status8, ae8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        bh9 bh9Var = (bh9) gud.a(parcel, bh9.CREATOR);
                        a(parcel);
                        ((Status) gud.a(parcel, Status.CREATOR)).getClass();
                        t8d.b();
                        break;
                    case 3:
                        yk2 yk2Var = (yk2) gud.a(parcel, yk2.CREATOR);
                        a(parcel);
                        ((Status) gud.a(parcel, Status.CREATOR)).getClass();
                        t8d.b();
                        break;
                    case 4:
                        be8 be8Var = (be8) gud.a(parcel, be8.CREATOR);
                        a(parcel);
                        ((Status) gud.a(parcel, Status.CREATOR)).getClass();
                        t8d.b();
                        break;
                    case 5:
                        qg9 qg9Var = (qg9) gud.a(parcel, qg9.CREATOR);
                        a(parcel);
                        ((Status) gud.a(parcel, Status.CREATOR)).getClass();
                        t8d.b();
                        break;
                    case 6:
                        i33 i33Var = (i33) gud.a(parcel, i33.CREATOR);
                        a(parcel);
                        ((Status) gud.a(parcel, Status.CREATOR)).getClass();
                        t8d.b();
                        break;
                    case 7:
                        Status status9 = (Status) gud.a(parcel, Status.CREATOR);
                        c33 c33Var = (c33) gud.a(parcel, c33.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                z8f.a(status9, c33Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        pg9 pg9Var = (pg9) gud.a(parcel, pg9.CREATOR);
                        a(parcel);
                        ((Status) gud.a(parcel, Status.CREATOR)).getClass();
                        t8d.b();
                        break;
                    case 9:
                        rk2 rk2Var = (rk2) gud.a(parcel, rk2.CREATOR);
                        a(parcel);
                        ((Status) gud.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        cta ctaVar = (cta) gud.a(parcel, cta.CREATOR);
                        a(parcel);
                        ((Status) gud.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        sk2 sk2Var = (sk2) gud.a(parcel, sk2.CREATOR);
                        a(parcel);
                        ((Status) gud.a(parcel, Status.CREATOR)).getClass();
                        t8d.b();
                        break;
                    case 12:
                        ou5 ou5Var = (ou5) gud.a(parcel, ou5.CREATOR);
                        a(parcel);
                        ((Status) gud.a(parcel, Status.CREATOR)).getClass();
                        t8d.b();
                        break;
                    case 13:
                        v94 v94Var = (v94) gud.a(parcel, v94.CREATOR);
                        a(parcel);
                        ((Status) gud.a(parcel, Status.CREATOR)).getClass();
                        t8d.b();
                        break;
                    case 14:
                        l53 l53Var = (l53) gud.a(parcel, l53.CREATOR);
                        a(parcel);
                        ((Status) gud.a(parcel, Status.CREATOR)).getClass();
                        t8d.b();
                        break;
                    case 15:
                        ok2 ok2Var = (ok2) gud.a(parcel, ok2.CREATOR);
                        a(parcel);
                        ((Status) gud.a(parcel, Status.CREATOR)).getClass();
                        t8d.b();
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
                smf smfVar = (smf) this;
                if (i == 1) {
                    smfVar.b.a(new wkf((Status) pud.a(parcel, Status.CREATOR), (iid) pud.a(parcel, iid.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    t8d.b();
                } else if (i == 3) {
                    Status status10 = (Status) pud.a(parcel, Status.CREATOR);
                    tz9 tz9Var = (tz9) pud.a(parcel, tz9.CREATOR);
                    t8d.b();
                } else if (i == 4) {
                    Status status11 = (Status) pud.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    t8d.b();
                } else if (i == 6) {
                    Status status12 = (Status) pud.a(parcel, Status.CREATOR);
                    gce gceVar = (gce) pud.a(parcel, gce.CREATOR);
                    t8d.b();
                } else if (i == 8) {
                    Status status13 = (Status) pud.a(parcel, Status.CREATOR);
                    v0e v0eVar = (v0e) pud.a(parcel, v0e.CREATOR);
                    t8d.b();
                } else if (i == 10) {
                    Status status14 = (Status) pud.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    t8d.b();
                } else if (i == 11) {
                    Status status15 = (Status) pud.a(parcel, Status.CREATOR);
                    t8d.b();
                } else if (i == 15) {
                    Status status16 = (Status) pud.a(parcel, Status.CREATOR);
                    vpe vpeVar = (vpe) pud.a(parcel, vpe.CREATOR);
                    t8d.b();
                } else if (i == 16) {
                    Status status17 = (Status) pud.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    t8d.b();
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
                    Status status18 = (Status) oud.a(parcel, Status.CREATOR);
                    cv5 cv5Var = (cv5) oud.a(parcel, cv5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, cv5Var);
                        return true;
                    }
                    throw new BadParcelableException(gp9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) oud.a(parcel, Status.CREATOR);
                    v74 v74Var = (v74) oud.a(parcel, v74.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, v74Var);
                        return true;
                    }
                    throw new BadParcelableException(gp9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) qud.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) qud.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = qud.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = qud.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) qud.a(parcel, Status.CREATOR);
                        dve dveVar = (dve) qud.a(parcel, dve.CREATOR);
                        Bundle bundle6 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) qud.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) qud.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) qud.a(parcel, Status.CREATOR);
                        n5f n5fVar = (n5f) qud.a(parcel, n5f.CREATOR);
                        Bundle bundle9 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) qud.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) qud.a(parcel, Status.CREATOR);
                        knd kndVar = (knd) qud.a(parcel, knd.CREATOR);
                        Bundle bundle11 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) qud.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        R((Status) qud.a(parcel, Status.CREATOR), (f98) qud.a(parcel, f98.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) qud.a(parcel, Status.CREATOR);
                        tmf tmfVar = (tmf) qud.a(parcel, tmf.CREATOR);
                        Bundle bundle14 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) qud.a(parcel, Status.CREATOR);
                        odf odfVar = (odf) qud.a(parcel, odf.CREATOR);
                        Bundle bundle15 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) qud.a(parcel, Status.CREATOR);
                        oif oifVar = (oif) qud.a(parcel, oif.CREATOR);
                        Bundle bundle16 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) qud.a(parcel, Status.CREATOR);
                        e98 e98Var = (e98) qud.a(parcel, e98.CREATOR);
                        Bundle bundle18 = (Bundle) qud.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, f98 f98Var) {
    }

    public void S(int i, boolean z) {
    }

    public scd(byte b) {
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
