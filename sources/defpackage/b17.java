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
public final class b17 extends Binder implements ho5 {
    public static final int b = 0;
    public final WeakReference a;

    public b17(c17 c17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(c17Var);
    }

    public final void a(do5 do5Var) {
        c17 c17Var = (c17) this.a.get();
        if (c17Var != null && do5Var != null) {
            c17Var.f.register(do5Var, new n27("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (c17Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        do5 do5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        xk8 xk8Var = null;
        do5 do5Var2 = null;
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
                                c17 c17Var = (c17) this.a.get();
                                if (c17Var != null && (bundle = c17Var.e) != null) {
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
                            c17 c17Var2 = (c17) this.a.get();
                            if (c17Var2 != null) {
                                i3 = c17Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        c17 c17Var3 = (c17) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    c17 c17Var4 = (c17) this.a.get();
                    if (c17Var4 != null) {
                        i3 = c17Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                c17 c17Var5 = (c17) this.a.get();
                if (c17Var5 != null) {
                    xk8Var = c17Var5.g;
                    lx6 lx6Var = c17Var5.i;
                    if (xk8Var != null) {
                        float f = xk8Var.d;
                        long j2 = xk8Var.n;
                        int i4 = xk8Var.a;
                        long j3 = xk8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (lx6Var != null) {
                                Bundle bundle3 = lx6Var.a;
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
                            long j6 = xk8Var.c;
                            long j7 = xk8Var.e;
                            int i5 = xk8Var.f;
                            CharSequence charSequence = xk8Var.h;
                            List list = xk8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            xk8Var = new xk8(xk8Var.a, j, j6, xk8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, xk8Var.s, xk8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (xk8Var != null) {
                    parcel2.writeInt(1);
                    xk8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof do5)) {
                    do5Var2 = (do5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    do5Var2 = obj;
                }
            }
            c17 c17Var6 = (c17) this.a.get();
            if (c17Var6 != null && do5Var2 != null) {
                c17Var6.f.unregister(do5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (c17Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof do5)) {
                do5Var = (do5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                do5Var = obj2;
            }
        }
        a(do5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
