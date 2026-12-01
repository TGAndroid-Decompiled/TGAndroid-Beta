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
public final class j07 extends Binder implements on5 {
    public static final int b = 0;
    public final WeakReference a;

    public j07(k07 k07Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(k07Var);
    }

    public final void a(kn5 kn5Var) {
        k07 k07Var = (k07) this.a.get();
        if (k07Var != null && kn5Var != null) {
            k07Var.f.register(kn5Var, new v17("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (k07Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        kn5 kn5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        gk8 gk8Var = null;
        kn5 kn5Var2 = null;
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
                                k07 k07Var = (k07) this.a.get();
                                if (k07Var != null && (bundle = k07Var.e) != null) {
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
                            k07 k07Var2 = (k07) this.a.get();
                            if (k07Var2 != null) {
                                i3 = k07Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        k07 k07Var3 = (k07) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    k07 k07Var4 = (k07) this.a.get();
                    if (k07Var4 != null) {
                        i3 = k07Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                k07 k07Var5 = (k07) this.a.get();
                if (k07Var5 != null) {
                    gk8Var = k07Var5.g;
                    uw6 uw6Var = k07Var5.i;
                    if (gk8Var != null) {
                        float f = gk8Var.d;
                        long j2 = gk8Var.n;
                        int i4 = gk8Var.a;
                        long j3 = gk8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (uw6Var != null) {
                                Bundle bundle3 = uw6Var.a;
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
                            long j6 = gk8Var.c;
                            long j7 = gk8Var.e;
                            int i5 = gk8Var.f;
                            CharSequence charSequence = gk8Var.h;
                            List list = gk8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            gk8Var = new gk8(gk8Var.a, j, j6, gk8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, gk8Var.s, gk8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (gk8Var != null) {
                    parcel2.writeInt(1);
                    gk8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof kn5)) {
                    kn5Var2 = (kn5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    kn5Var2 = obj;
                }
            }
            k07 k07Var6 = (k07) this.a.get();
            if (k07Var6 != null && kn5Var2 != null) {
                k07Var6.f.unregister(kn5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (k07Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof kn5)) {
                kn5Var = (kn5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                kn5Var = obj2;
            }
        }
        a(kn5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
