package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class mjg extends xcg {
    public final byte b = 3;
    public final Object c;

    public mjg(zw1 zw1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = zw1Var;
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
                zw1 zw1Var = (zw1) obj;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return false;
                        }
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                    } else {
                        int readInt = parcel.readInt();
                        ytg.b(parcel);
                        zw1Var.getClass();
                        Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                        parcel2.writeNoException();
                    }
                } else {
                    nw7 nw7Var = new nw7(zw1Var);
                    parcel2.writeNoException();
                    ytg.d(parcel2, nw7Var);
                }
                return true;
            case 1:
                tca tcaVar = (tca) obj;
                switch (i) {
                    case 1:
                        nw7 nw7Var2 = new nw7(tcaVar);
                        parcel2.writeNoException();
                        ytg.d(parcel2, nw7Var2);
                        break;
                    case 2:
                        ytg.b(parcel);
                        ((oe1) tcaVar).i((Bundle) ytg.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        break;
                    case 3:
                        ytg.b(parcel);
                        ((oe1) tcaVar).i((Bundle) ytg.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i3 = ytg.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        ytg.b(parcel);
                        oe1 oe1Var = (oe1) tcaVar;
                        xlg xlgVar = oe1Var.e;
                        if (xlgVar != null) {
                            try {
                                mlg mlgVar = (mlg) xlgVar;
                                Parcel R = mlgVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                mlgVar.V(R, 6);
                            } catch (RemoteException e) {
                                oe1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", xlg.class.getSimpleName());
                            }
                            oe1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        oe1 oe1Var2 = (oe1) tcaVar;
                        z6i.e("Must be called from the main thread.");
                        ie9 ie9Var = oe1Var2.j;
                        if (ie9Var == null) {
                            g = 0;
                        } else {
                            g = ie9Var.g() - oe1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        ytg.b(parcel);
                        ((oe1) tcaVar).k = CastDevice.b((Bundle) ytg.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        break;
                    case 8:
                        ytg.b(parcel);
                        ((oe1) tcaVar).k = CastDevice.b((Bundle) ytg.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        break;
                    case 9:
                        ytg.b(parcel);
                        oe1 oe1Var3 = (oe1) tcaVar;
                        CastDevice b2 = CastDevice.b((Bundle) ytg.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(oe1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = oe1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                oe1Var3.k = b2;
                                ii6 ii6Var = oe1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                ii6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = oe1Var3.k) != null) {
                                    pti ptiVar = oe1Var3.h;
                                    if (ptiVar != null) {
                                        ii6 ii6Var2 = pti.v;
                                        Log.i(ii6Var2.a, ii6Var2.d("update Cast device to %s", castDevice));
                                        ptiVar.o = castDevice;
                                        ptiVar.b();
                                    }
                                    Iterator it = new HashSet(oe1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((zui) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                    default:
                        return false;
                }
                return true;
            case 2:
                wkg wkgVar = (wkg) obj;
                ne1 ne1Var = wkgVar.d;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            parcel2.writeNoException();
                            parcel2.writeInt(12451000);
                        } else {
                            String str3 = wkgVar.b;
                            parcel2.writeNoException();
                            parcel2.writeString(str3);
                        }
                    } else {
                        boolean z = ne1Var.e;
                        parcel2.writeNoException();
                        int i4 = ytg.a;
                        parcel2.writeInt(z ? 1 : 0);
                    }
                } else {
                    String readString = parcel.readString();
                    ytg.b(parcel);
                    jo5 f = new oe1(wkgVar.a, wkgVar.b, readString, wkgVar.d, wkgVar.e, new pti(wkgVar.a, ne1Var, wkgVar.e)).f();
                    parcel2.writeNoException();
                    ytg.d(parcel2, f);
                }
                return true;
            case 3:
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                } else {
                    long readLong = parcel.readLong();
                    long readLong2 = parcel.readLong();
                    ytg.b(parcel);
                    kch.a((kch) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                    parcel2.writeNoException();
                }
                return true;
            default:
                oe1 oe1Var4 = (oe1) obj;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    return false;
                                }
                                parcel2.writeNoException();
                                parcel2.writeInt(12451000);
                            } else {
                                int readInt2 = parcel.readInt();
                                ytg.b(parcel);
                                oe1.g(oe1Var4, readInt2);
                                parcel2.writeNoException();
                            }
                        } else {
                            String readString2 = parcel.readString();
                            ytg.b(parcel);
                            psg psgVar = oe1Var4.i;
                            if (psgVar != null && psgVar.G == 2) {
                                wqe b3 = xqe.b();
                                b3.a = new rpg(psgVar, readString2, (byte) 1);
                                b3.d = (char) 8409;
                                psgVar.e(1, b3.a());
                            }
                            parcel2.writeNoException();
                        }
                    } else {
                        String readString3 = parcel.readString();
                        t56 t56Var = (t56) ytg.a(parcel, t56.CREATOR);
                        ytg.b(parcel);
                        psg psgVar2 = oe1Var4.i;
                        if (psgVar2 != null && psgVar2.G == 2) {
                            wqe b4 = xqe.b();
                            b4.a = new qqf(psgVar2, readString3, t56Var, (byte) 8);
                            b4.d = (char) 8406;
                            psgVar2.e(1, b4.a()).addOnCompleteListener(new y6g(this, (byte) 13));
                        }
                        parcel2.writeNoException();
                    }
                } else {
                    String readString4 = parcel.readString();
                    String readString5 = parcel.readString();
                    ytg.b(parcel);
                    psg psgVar3 = oe1Var4.i;
                    if (psgVar3 != null && psgVar3.G == 2) {
                        wqe b5 = xqe.b();
                        b5.a = new xpg(psgVar3, readString4, readString5, (byte) 0);
                        b5.d = (char) 8407;
                        psgVar3.e(1, b5.a()).addOnCompleteListener(new ina(this, (byte) 27));
                    }
                    parcel2.writeNoException();
                }
                return true;
        }
    }

    public mjg(oe1 oe1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = oe1Var;
    }

    public mjg(tca tcaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = tcaVar;
    }

    public mjg(wkg wkgVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = wkgVar;
    }

    public mjg(kch kchVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = kchVar;
    }
}
