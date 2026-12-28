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
public final class k37 extends Binder implements ar5 {
    public static final int b = 0;
    public final WeakReference a;

    public k37(l37 l37Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(l37Var);
    }

    public final void a(wq5 wq5Var) {
        l37 l37Var = (l37) this.a.get();
        if (l37Var != null && wq5Var != null) {
            l37Var.f.register(wq5Var, new w47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (l37Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        wq5 wq5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        do8 do8Var = null;
        wq5 wq5Var2 = null;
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
                                l37 l37Var = (l37) this.a.get();
                                if (l37Var != null && (bundle = l37Var.e) != null) {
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
                            l37 l37Var2 = (l37) this.a.get();
                            if (l37Var2 != null) {
                                i3 = l37Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        l37 l37Var3 = (l37) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    l37 l37Var4 = (l37) this.a.get();
                    if (l37Var4 != null) {
                        i3 = l37Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                l37 l37Var5 = (l37) this.a.get();
                if (l37Var5 != null) {
                    do8Var = l37Var5.g;
                    xz6 xz6Var = l37Var5.i;
                    if (do8Var != null) {
                        float f = do8Var.d;
                        long j2 = do8Var.n;
                        int i4 = do8Var.a;
                        long j3 = do8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (xz6Var != null) {
                                Bundle bundle3 = xz6Var.a;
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
                            long j6 = do8Var.c;
                            long j7 = do8Var.e;
                            int i5 = do8Var.f;
                            CharSequence charSequence = do8Var.h;
                            List list = do8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            do8Var = new do8(do8Var.a, j, j6, do8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, do8Var.s, do8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (do8Var != null) {
                    parcel2.writeInt(1);
                    do8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof wq5)) {
                    wq5Var2 = (wq5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    wq5Var2 = obj;
                }
            }
            l37 l37Var6 = (l37) this.a.get();
            if (l37Var6 != null && wq5Var2 != null) {
                l37Var6.f.unregister(wq5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (l37Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof wq5)) {
                wq5Var = (wq5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                wq5Var = obj2;
            }
        }
        a(wq5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
