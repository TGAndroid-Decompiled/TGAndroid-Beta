package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class qid extends acd {
    public final byte b = 2;
    public final Object c;

    public qid(k32 k32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = k32Var;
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
                k32 k32Var = (k32) obj;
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
                    itd.b(parcel);
                    k32Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                ix7 ix7Var = new ix7(k32Var);
                parcel2.writeNoException();
                itd.d(parcel2, ix7Var);
                return true;
            case 1:
                pfa pfaVar = (pfa) obj;
                switch (i) {
                    case 1:
                        ix7 ix7Var2 = new ix7(pfaVar);
                        parcel2.writeNoException();
                        itd.d(parcel2, ix7Var2);
                        return true;
                    case 2:
                        itd.b(parcel);
                        ((ne1) pfaVar).i((Bundle) itd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        itd.b(parcel);
                        ((ne1) pfaVar).i((Bundle) itd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = itd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        itd.b(parcel);
                        ne1 ne1Var = (ne1) pfaVar;
                        fld fldVar = ne1Var.e;
                        if (fldVar != null) {
                            try {
                                ukd ukdVar = (ukd) fldVar;
                                Parcel R = ukdVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                ukdVar.V(R, 6);
                            } catch (RemoteException e) {
                                ne1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", fld.class.getSimpleName());
                            }
                            ne1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        ne1 ne1Var2 = (ne1) pfaVar;
                        n4f.e("Must be called from the main thread.");
                        kg9 kg9Var = ne1Var2.j;
                        if (kg9Var == null) {
                            g = 0;
                        } else {
                            g = kg9Var.g() - ne1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        itd.b(parcel);
                        ((ne1) pfaVar).k = CastDevice.b((Bundle) itd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        itd.b(parcel);
                        ((ne1) pfaVar).k = CastDevice.b((Bundle) itd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        itd.b(parcel);
                        ne1 ne1Var3 = (ne1) pfaVar;
                        CastDevice b2 = CastDevice.b((Bundle) itd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(ne1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = ne1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                ne1Var3.k = b2;
                                ui6 ui6Var = ne1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                ui6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = ne1Var3.k) != null) {
                                    gtf gtfVar = ne1Var3.h;
                                    if (gtfVar != null) {
                                        ui6 ui6Var2 = gtf.v;
                                        Log.i(ui6Var2.a, ui6Var2.d("update Cast device to %s", castDevice));
                                        gtfVar.o = castDevice;
                                        gtfVar.b();
                                    }
                                    Iterator it = new HashSet(ne1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((ruf) it.next()).getClass();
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
                dkd dkdVar = (dkd) obj;
                me1 me1Var = dkdVar.d;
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
                        String str3 = dkdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = me1Var.e;
                    parcel2.writeNoException();
                    int i4 = itd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                itd.b(parcel);
                dp5 f = new ne1(dkdVar.a, dkdVar.b, readString, dkdVar.d, dkdVar.e, new gtf(dkdVar.a, me1Var, dkdVar.e)).f();
                parcel2.writeNoException();
                itd.d(parcel2, f);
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
                itd.b(parcel);
                wbe.a((wbe) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                ne1 ne1Var4 = (ne1) obj;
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
                            itd.b(parcel);
                            ne1.g(ne1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        itd.b(parcel);
                        asd asdVar = ne1Var4.i;
                        if (asdVar != null && asdVar.G == 2) {
                            grb b3 = hrb.b();
                            b3.a = new dkb(asdVar, readString2, false, (byte) 16);
                            b3.d = (char) 8409;
                            asdVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    m66 m66Var = (m66) itd.a(parcel, m66.CREATOR);
                    itd.b(parcel);
                    asd asdVar2 = ne1Var4.i;
                    if (asdVar2 != null && asdVar2.G == 2) {
                        grb b4 = hrb.b();
                        b4.a = new du9(asdVar2, readString3, m66Var, (byte) 22);
                        b4.d = (char) 8406;
                        asdVar2.e(1, b4.a()).addOnCompleteListener(new egd(this, (byte) 11));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                itd.b(parcel);
                asd asdVar3 = ne1Var4.i;
                if (asdVar3 != null && asdVar3.G == 2) {
                    grb b5 = hrb.b();
                    b5.a = new gpd(asdVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    asdVar3.e(1, b5.a()).addOnCompleteListener(new hkd(this, (byte) 10));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public qid(ne1 ne1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = ne1Var;
    }

    public qid(pfa pfaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = pfaVar;
    }

    public qid(dkd dkdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = dkdVar;
    }

    public qid(wbe wbeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = wbeVar;
    }
}
