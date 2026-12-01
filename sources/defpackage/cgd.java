package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class cgd extends m9d {
    public final byte b = 4;
    public final Object c;

    public cgd(x22 x22Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = x22Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        int i2;
        long g;
        Object[] objArr;
        String str;
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                x22 x22Var = (x22) obj;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return false;
                        }
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    }
                    int readInt = parcel.readInt();
                    sqd.b(parcel);
                    x22Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                iv7 iv7Var = new iv7(x22Var);
                parcel2.writeNoException();
                sqd.d(parcel2, iv7Var);
                return true;
            case 1:
                sda sdaVar = (sda) obj;
                switch (i) {
                    case 1:
                        iv7 iv7Var2 = new iv7(sdaVar);
                        parcel2.writeNoException();
                        sqd.d(parcel2, iv7Var2);
                        return true;
                    case 2:
                        sqd.b(parcel);
                        ((ae1) sdaVar).i((Bundle) sqd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        sqd.b(parcel);
                        ((ae1) sdaVar).i((Bundle) sqd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = sqd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        sqd.b(parcel);
                        ae1 ae1Var = (ae1) sdaVar;
                        qid qidVar = ae1Var.e;
                        if (qidVar != null) {
                            try {
                                fid fidVar = (fid) qidVar;
                                Parcel R = fidVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                fidVar.V(R, 6);
                            } catch (RemoteException e) {
                                ae1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", qid.class.getSimpleName());
                            }
                            ae1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        ae1 ae1Var2 = (ae1) sdaVar;
                        w1f.e("Must be called from the main thread.");
                        oe9 oe9Var = ae1Var2.j;
                        if (oe9Var == null) {
                            g = 0;
                        } else {
                            g = oe9Var.g() - ae1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        sqd.b(parcel);
                        ((ae1) sdaVar).k = CastDevice.b((Bundle) sqd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        sqd.b(parcel);
                        ((ae1) sdaVar).k = CastDevice.b((Bundle) sqd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        sqd.b(parcel);
                        ae1 ae1Var3 = (ae1) sdaVar;
                        CastDevice b2 = CastDevice.b((Bundle) sqd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(ae1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = ae1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                ae1Var3.k = b2;
                                ph6 ph6Var = ae1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                ph6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = ae1Var3.k) != null) {
                                    rqf rqfVar = ae1Var3.h;
                                    if (rqfVar != null) {
                                        ph6 ph6Var2 = rqf.v;
                                        Log.i(ph6Var2.a, ph6Var2.d("update Cast device to %s", castDevice));
                                        rqfVar.o = castDevice;
                                        rqfVar.b();
                                    }
                                    Iterator it = new HashSet(ae1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((bsf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    default:
                        return false;
                }
            case 2:
                phd phdVar = (phd) obj;
                zd1 zd1Var = phdVar.d;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            parcel2.writeNoException();
                            parcel2.writeInt(12451000);
                            return true;
                        }
                        String str3 = phdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = zd1Var.e;
                    parcel2.writeNoException();
                    int i4 = sqd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                sqd.b(parcel);
                bo5 f = new ae1(phdVar.a, phdVar.b, readString, phdVar.d, phdVar.e, new rqf(phdVar.a, zd1Var, phdVar.e)).f();
                parcel2.writeNoException();
                sqd.d(parcel2, f);
                return true;
            case 3:
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                long readLong = parcel.readLong();
                long readLong2 = parcel.readLong();
                sqd.b(parcel);
                h9e.a((h9e) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                ae1 ae1Var4 = (ae1) obj;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    return false;
                                }
                                parcel2.writeNoException();
                                parcel2.writeInt(12451000);
                                return true;
                            }
                            int readInt2 = parcel.readInt();
                            sqd.b(parcel);
                            ae1.g(ae1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        sqd.b(parcel);
                        kpd kpdVar = ae1Var4.i;
                        if (kpdVar != null && kpdVar.G == 2) {
                            zob b3 = apb.b();
                            b3.a = new pob(kpdVar, readString2, false, (byte) 14);
                            b3.d = (char) 8409;
                            kpdVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    i56 i56Var = (i56) sqd.a(parcel, i56.CREATOR);
                    sqd.b(parcel);
                    kpd kpdVar2 = ae1Var4.i;
                    if (kpdVar2 != null && kpdVar2.G == 2) {
                        zob b4 = apb.b();
                        b4.a = new gs9(kpdVar2, readString3, i56Var, (byte) 22);
                        b4.d = (char) 8406;
                        kpdVar2.e(1, b4.a()).addOnCompleteListener(new u3e(this));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                sqd.b(parcel);
                kpd kpdVar3 = ae1Var4.i;
                if (kpdVar3 != null && kpdVar3.G == 2) {
                    zob b5 = apb.b();
                    b5.a = new qmd(kpdVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    kpdVar3.e(1, b5.a()).addOnCompleteListener(new nsd(this, (byte) 8));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public cgd(ae1 ae1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = ae1Var;
    }

    public cgd(sda sdaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = sdaVar;
    }

    public cgd(phd phdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = phdVar;
    }

    public cgd(h9e h9eVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = h9eVar;
    }
}
