package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class hjd extends scd {
    public final byte b = 3;
    public final Object c;

    public hjd(p32 p32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = p32Var;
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
                p32 p32Var = (p32) obj;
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
                    ztd.b(parcel);
                    p32Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                hy7 hy7Var = new hy7(p32Var);
                parcel2.writeNoException();
                ztd.d(parcel2, hy7Var);
                return true;
            case 1:
                nga ngaVar = (nga) obj;
                switch (i) {
                    case 1:
                        hy7 hy7Var2 = new hy7(ngaVar);
                        parcel2.writeNoException();
                        ztd.d(parcel2, hy7Var2);
                        return true;
                    case 2:
                        ztd.b(parcel);
                        ((we1) ngaVar).i((Bundle) ztd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        ztd.b(parcel);
                        ((we1) ngaVar).i((Bundle) ztd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = ztd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        ztd.b(parcel);
                        we1 we1Var = (we1) ngaVar;
                        wld wldVar = we1Var.e;
                        if (wldVar != null) {
                            try {
                                lld lldVar = (lld) wldVar;
                                Parcel R = lldVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                lldVar.V(R, 6);
                            } catch (RemoteException e) {
                                we1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", wld.class.getSimpleName());
                            }
                            we1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        we1 we1Var2 = (we1) ngaVar;
                        f5f.e("Must be called from the main thread.");
                        ph9 ph9Var = we1Var2.j;
                        if (ph9Var == null) {
                            g = 0;
                        } else {
                            g = ph9Var.g() - we1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        ztd.b(parcel);
                        ((we1) ngaVar).k = CastDevice.b((Bundle) ztd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        ztd.b(parcel);
                        ((we1) ngaVar).k = CastDevice.b((Bundle) ztd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        ztd.b(parcel);
                        we1 we1Var3 = (we1) ngaVar;
                        CastDevice b2 = CastDevice.b((Bundle) ztd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(we1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = we1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                we1Var3.k = b2;
                                dk6 dk6Var = we1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                dk6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = we1Var3.k) != null) {
                                    xtf xtfVar = we1Var3.h;
                                    if (xtfVar != null) {
                                        dk6 dk6Var2 = xtf.v;
                                        Log.i(dk6Var2.a, dk6Var2.d("update Cast device to %s", castDevice));
                                        xtfVar.o = castDevice;
                                        xtfVar.b();
                                    }
                                    Iterator it = new HashSet(we1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((ivf) it.next()).getClass();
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
                ukd ukdVar = (ukd) obj;
                ve1 ve1Var = ukdVar.d;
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
                        String str3 = ukdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = ve1Var.e;
                    parcel2.writeNoException();
                    int i4 = ztd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                ztd.b(parcel);
                mq5 f = new we1(ukdVar.a, ukdVar.b, readString, ukdVar.d, ukdVar.e, new xtf(ukdVar.a, ve1Var, ukdVar.e)).f();
                parcel2.writeNoException();
                ztd.d(parcel2, f);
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
                ztd.b(parcel);
                nce.a((nce) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                we1 we1Var4 = (we1) obj;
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
                            ztd.b(parcel);
                            we1.g(we1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        ztd.b(parcel);
                        rsd rsdVar = we1Var4.i;
                        if (rsdVar != null && rsdVar.G == 2) {
                            esb b3 = fsb.b();
                            b3.a = new qec(rsdVar, readString2, false, (byte) 14);
                            b3.d = (char) 8409;
                            rsdVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    w76 w76Var = (w76) ztd.a(parcel, w76.CREATOR);
                    ztd.b(parcel);
                    rsd rsdVar2 = we1Var4.i;
                    if (rsdVar2 != null && rsdVar2.G == 2) {
                        esb b4 = fsb.b();
                        b4.a = new op9(rsdVar2, readString3, w76Var, false, (byte) 23);
                        b4.d = (char) 8406;
                        rsdVar2.e(1, b4.a()).addOnCompleteListener(new lrd(this));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                ztd.b(parcel);
                rsd rsdVar3 = we1Var4.i;
                if (rsdVar3 != null && rsdVar3.G == 2) {
                    esb b5 = fsb.b();
                    b5.a = new xpd(rsdVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    rsdVar3.e(1, b5.a()).addOnCompleteListener(new ykd(this, (byte) 10));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public hjd(we1 we1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = we1Var;
    }

    public hjd(nga ngaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ngaVar;
    }

    public hjd(ukd ukdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = ukdVar;
    }

    public hjd(nce nceVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = nceVar;
    }
}
