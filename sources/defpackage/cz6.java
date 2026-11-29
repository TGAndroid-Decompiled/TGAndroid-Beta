package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
public final class cz6 extends Binder implements hm5 {
    public static final int b = 0;
    public final WeakReference a;

    public cz6(dz6 dz6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(dz6Var);
    }

    public final void a(dm5 dm5Var) {
        dz6 dz6Var = (dz6) this.a.get();
        if (dz6Var != null && dm5Var != null) {
            dz6Var.f.register(dm5Var, new o07("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (dz6Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        dm5 dm5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        di8 di8Var = null;
        dm5 dm5Var2 = null;
        if (i != 3) {
            if (i != 4) {
                if (i != 28) {
                    int i3 = -1;
                    if (i != 37) {
                        if (i != 45) {
                            if (i != 47) {
                                if (i != 50) {
                                    if (i != 1598968902) {
                                        return super.onTransact(i, parcel, parcel2, i2);
                                    }
                                    parcel2.getClass();
                                    parcel2.writeString("android.support.v4.media.session.IMediaSession");
                                    return true;
                                }
                                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                                dz6 dz6Var = (dz6) this.a.get();
                                if (dz6Var != null && (bundle = dz6Var.e) != null) {
                                    bundle2 = new Bundle(bundle);
                                }
                                parcel2.getClass();
                                parcel2.writeNoException();
                                if (bundle2 != null) {
                                    parcel2.writeInt(1);
                                    bundle2.writeToParcel(parcel2, 1);
                                    return true;
                                }
                                parcel2.writeInt(0);
                                return true;
                            }
                            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                            dz6 dz6Var2 = (dz6) this.a.get();
                            if (dz6Var2 != null) {
                                i3 = dz6Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        dz6 dz6Var3 = (dz6) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    dz6 dz6Var4 = (dz6) this.a.get();
                    if (dz6Var4 != null) {
                        i3 = dz6Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                dz6 dz6Var5 = (dz6) this.a.get();
                if (dz6Var5 != null) {
                    di8Var = dz6Var5.g;
                    nv6 nv6Var = dz6Var5.i;
                    if (di8Var != null) {
                        float f = di8Var.d;
                        long j2 = di8Var.n;
                        int i4 = di8Var.a;
                        long j3 = di8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (nv6Var != null) {
                                Bundle bundle3 = nv6Var.a;
                                if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                    j4 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                                }
                            }
                            if (j4 >= 0 && j5 > j4) {
                                j = j4;
                            } else if (j5 < 0) {
                                j = 0;
                            } else {
                                j = j5;
                            }
                            ArrayList arrayList = new ArrayList();
                            long j6 = di8Var.c;
                            long j7 = di8Var.e;
                            int i5 = di8Var.f;
                            CharSequence charSequence = di8Var.h;
                            List list = di8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            di8Var = new di8(di8Var.a, j, j6, di8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, di8Var.s, di8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (di8Var != null) {
                    parcel2.writeInt(1);
                    di8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof dm5)) {
                    dm5Var2 = (dm5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    dm5Var2 = obj;
                }
            }
            dz6 dz6Var6 = (dz6) this.a.get();
            if (dz6Var6 != null && dm5Var2 != null) {
                dz6Var6.f.unregister(dm5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (dz6Var6.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
        IBinder readStrongBinder2 = parcel.readStrongBinder();
        if (readStrongBinder2 != null) {
            IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof dm5)) {
                dm5Var = (dm5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                dm5Var = obj2;
            }
        }
        a(dm5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
