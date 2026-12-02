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
public final class c17 extends Binder implements io5 {
    public static final int b = 0;
    public final WeakReference a;

    public c17(d17 d17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(d17Var);
    }

    public final void a(eo5 eo5Var) {
        d17 d17Var = (d17) this.a.get();
        if (d17Var != null && eo5Var != null) {
            d17Var.f.register(eo5Var, new o27("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (d17Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        eo5 eo5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        yk8 yk8Var = null;
        eo5 eo5Var2 = null;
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
                                d17 d17Var = (d17) this.a.get();
                                if (d17Var != null && (bundle = d17Var.e) != null) {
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
                            d17 d17Var2 = (d17) this.a.get();
                            if (d17Var2 != null) {
                                i3 = d17Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        d17 d17Var3 = (d17) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    d17 d17Var4 = (d17) this.a.get();
                    if (d17Var4 != null) {
                        i3 = d17Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                d17 d17Var5 = (d17) this.a.get();
                if (d17Var5 != null) {
                    yk8Var = d17Var5.g;
                    mx6 mx6Var = d17Var5.i;
                    if (yk8Var != null) {
                        float f = yk8Var.d;
                        long j2 = yk8Var.n;
                        int i4 = yk8Var.a;
                        long j3 = yk8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (mx6Var != null) {
                                Bundle bundle3 = mx6Var.a;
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
                            long j6 = yk8Var.c;
                            long j7 = yk8Var.e;
                            int i5 = yk8Var.f;
                            CharSequence charSequence = yk8Var.h;
                            List list = yk8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            yk8Var = new yk8(yk8Var.a, j, j6, yk8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, yk8Var.s, yk8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (yk8Var != null) {
                    parcel2.writeInt(1);
                    yk8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof eo5)) {
                    eo5Var2 = (eo5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    eo5Var2 = obj;
                }
            }
            d17 d17Var6 = (d17) this.a.get();
            if (d17Var6 != null && eo5Var2 != null) {
                d17Var6.f.unregister(eo5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (d17Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof eo5)) {
                eo5Var = (eo5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                eo5Var = obj2;
            }
        }
        a(eo5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
