package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class gxd extends oqd {
    public final byte b = 3;
    public final Object c;

    public gxd(zz1 zz1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = zz1Var;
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
                zz1 zz1Var = (zz1) obj;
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
                    r7e.b(parcel);
                    zz1Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                m68 m68Var = new m68(zz1Var);
                parcel2.writeNoException();
                r7e.d(parcel2, m68Var);
                return true;
            case 1:
                rqa rqaVar = (rqa) obj;
                switch (i) {
                    case 1:
                        m68 m68Var2 = new m68(rqaVar);
                        parcel2.writeNoException();
                        r7e.d(parcel2, m68Var2);
                        return true;
                    case 2:
                        r7e.b(parcel);
                        ((pg1) rqaVar).i((Bundle) r7e.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        r7e.b(parcel);
                        ((pg1) rqaVar).i((Bundle) r7e.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = r7e.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        r7e.b(parcel);
                        pg1 pg1Var = (pg1) rqaVar;
                        rzd rzdVar = pg1Var.e;
                        if (rzdVar != null) {
                            try {
                                gzd gzdVar = (gzd) rzdVar;
                                Parcel R = gzdVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                gzdVar.V(R, 6);
                            } catch (RemoteException e) {
                                pg1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", rzd.class.getSimpleName());
                            }
                            pg1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        pg1 pg1Var2 = (pg1) rqaVar;
                        rjf.e("Must be called from the main thread.");
                        lq9 lq9Var = pg1Var2.j;
                        if (lq9Var == null) {
                            g = 0;
                        } else {
                            g = lq9Var.g() - pg1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        r7e.b(parcel);
                        ((pg1) rqaVar).k = CastDevice.b((Bundle) r7e.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        r7e.b(parcel);
                        ((pg1) rqaVar).k = CastDevice.b((Bundle) r7e.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        r7e.b(parcel);
                        pg1 pg1Var3 = (pg1) rqaVar;
                        CastDevice b2 = CastDevice.b((Bundle) r7e.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(pg1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = pg1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                pg1Var3.k = b2;
                                pr6 pr6Var = pg1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                pr6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = pg1Var3.k) != null) {
                                    n7g n7gVar = pg1Var3.h;
                                    if (n7gVar != null) {
                                        pr6 pr6Var2 = n7g.v;
                                        Log.i(pr6Var2.a, pr6Var2.d("update Cast device to %s", castDevice));
                                        n7gVar.o = castDevice;
                                        n7gVar.b();
                                    }
                                    Iterator it = new HashSet(pg1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((x8g) it.next()).getClass();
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
                qyd qydVar = (qyd) obj;
                og1 og1Var = qydVar.d;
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
                        String str3 = qydVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = og1Var.e;
                    parcel2.writeNoException();
                    int i4 = r7e.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                r7e.b(parcel);
                hx5 f = new pg1(qydVar.a, qydVar.b, readString, qydVar.d, qydVar.e, new n7g(qydVar.a, og1Var, qydVar.e)).f();
                parcel2.writeNoException();
                r7e.d(parcel2, f);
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
                r7e.b(parcel);
                fqe.a((fqe) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                pg1 pg1Var4 = (pg1) obj;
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
                            r7e.b(parcel);
                            pg1.g(pg1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        r7e.b(parcel);
                        i6e i6eVar = pg1Var4.i;
                        if (i6eVar != null && i6eVar.G == 2) {
                            z2c b3 = a3c.b();
                            b3.a = new t7b(i6eVar, readString2, (byte) 19);
                            b3.d = (char) 8409;
                            i6eVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    hf6 hf6Var = (hf6) r7e.a(parcel, hf6.CREATOR);
                    r7e.b(parcel);
                    i6e i6eVar2 = pg1Var4.i;
                    if (i6eVar2 != null && i6eVar2.G == 2) {
                        z2c b4 = a3c.b();
                        b4.a = new xg8(i6eVar2, readString3, hf6Var, false, (byte) 28);
                        b4.d = (char) 8406;
                        i6eVar2.e(1, b4.a()).addOnCompleteListener(new kkd(this, (byte) 13));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                r7e.b(parcel);
                i6e i6eVar3 = pg1Var4.i;
                if (i6eVar3 != null && i6eVar3.G == 2) {
                    z2c b5 = a3c.b();
                    b5.a = new p3e(i6eVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    i6eVar3.e(1, b5.a()).addOnCompleteListener(new awd(this, (byte) 11));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public gxd(pg1 pg1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = pg1Var;
    }

    public gxd(rqa rqaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = rqaVar;
    }

    public gxd(qyd qydVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = qydVar;
    }

    public gxd(fqe fqeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = fqeVar;
    }
}
