package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class d8g extends n1g {
    public final byte b = 3;
    public final Object c;

    public d8g(zx1 zx1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = zx1Var;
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
                zx1 zx1Var = (zx1) obj;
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
                    pig.b(parcel);
                    zx1Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                oz7 oz7Var = new oz7(zx1Var);
                parcel2.writeNoException();
                pig.d(parcel2, oz7Var);
                return true;
            case 1:
                gha ghaVar = (gha) obj;
                switch (i) {
                    case 1:
                        oz7 oz7Var2 = new oz7(ghaVar);
                        parcel2.writeNoException();
                        pig.d(parcel2, oz7Var2);
                        return true;
                    case 2:
                        pig.b(parcel);
                        ((cf1) ghaVar).i((Bundle) pig.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        pig.b(parcel);
                        ((cf1) ghaVar).i((Bundle) pig.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = pig.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        pig.b(parcel);
                        cf1 cf1Var = (cf1) ghaVar;
                        oag oagVar = cf1Var.e;
                        if (oagVar != null) {
                            try {
                                dag dagVar = (dag) oagVar;
                                Parcel R = dagVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                dagVar.V(R, 6);
                            } catch (RemoteException e) {
                                cf1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", oag.class.getSimpleName());
                            }
                            cf1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        cf1 cf1Var2 = (cf1) ghaVar;
                        dvh.e("Must be called from the main thread.");
                        ai9 ai9Var = cf1Var2.j;
                        if (ai9Var == null) {
                            g = 0;
                        } else {
                            g = ai9Var.g() - cf1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        pig.b(parcel);
                        ((cf1) ghaVar).k = CastDevice.b((Bundle) pig.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        pig.b(parcel);
                        ((cf1) ghaVar).k = CastDevice.b((Bundle) pig.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        pig.b(parcel);
                        cf1 cf1Var3 = (cf1) ghaVar;
                        CastDevice b2 = CastDevice.b((Bundle) pig.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(cf1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = cf1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                cf1Var3.k = b2;
                                el6 el6Var = cf1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                el6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = cf1Var3.k) != null) {
                                    kii kiiVar = cf1Var3.h;
                                    if (kiiVar != null) {
                                        el6 el6Var2 = kii.v;
                                        Log.i(el6Var2.a, el6Var2.d("update Cast device to %s", castDevice));
                                        kiiVar.o = castDevice;
                                        kiiVar.b();
                                    }
                                    Iterator it = new HashSet(cf1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((uji) it.next()).getClass();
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
                n9g n9gVar = (n9g) obj;
                bf1 bf1Var = n9gVar.d;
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
                        String str3 = n9gVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = bf1Var.e;
                    parcel2.writeNoException();
                    int i4 = pig.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                pig.b(parcel);
                nr5 f = new cf1(n9gVar.a, n9gVar.b, readString, n9gVar.d, n9gVar.e, new kii(n9gVar.a, bf1Var, n9gVar.e)).f();
                parcel2.writeNoException();
                pig.d(parcel2, f);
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
                pig.b(parcel);
                c1h.a((c1h) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                cf1 cf1Var4 = (cf1) obj;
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
                            pig.b(parcel);
                            cf1.g(cf1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        pig.b(parcel);
                        ghg ghgVar = cf1Var4.i;
                        if (ghgVar != null && ghgVar.G == 2) {
                            xee b3 = yee.b();
                            b3.a = new cj9(ghgVar, readString2, false, (byte) 25);
                            b3.d = (char) 8409;
                            ghgVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    a96 a96Var = (a96) pig.a(parcel, a96.CREATOR);
                    pig.b(parcel);
                    ghg ghgVar2 = cf1Var4.i;
                    if (ghgVar2 != null && ghgVar2.G == 2) {
                        xee b4 = yee.b();
                        b4.a = new y7g((byte) 3, ghgVar2, a96Var, readString3);
                        b4.d = (char) 8406;
                        ghgVar2.e(1, b4.a()).addOnCompleteListener(new zfg(this));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                pig.b(parcel);
                ghg ghgVar3 = cf1Var4.i;
                if (ghgVar3 != null && ghgVar3.G == 2) {
                    xee b5 = yee.b();
                    b5.a = new neg(ghgVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    ghgVar3.e(1, b5.a()).addOnCompleteListener(new x6b(this, (byte) 25));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public d8g(cf1 cf1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = cf1Var;
    }

    public d8g(gha ghaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ghaVar;
    }

    public d8g(n9g n9gVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = n9gVar;
    }

    public d8g(c1h c1hVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = c1hVar;
    }
}
