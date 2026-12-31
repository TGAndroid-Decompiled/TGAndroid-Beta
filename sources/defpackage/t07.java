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
public final class t07 extends Binder implements wn5 {
    public static final int b = 0;
    public final WeakReference a;

    public t07(u07 u07Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(u07Var);
    }

    public final void a(sn5 sn5Var) {
        u07 u07Var = (u07) this.a.get();
        if (u07Var != null && sn5Var != null) {
            u07Var.f.register(sn5Var, new h27("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (u07Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        sn5 sn5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        bl8 bl8Var = null;
        sn5 sn5Var2 = null;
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
                                u07 u07Var = (u07) this.a.get();
                                if (u07Var != null && (bundle = u07Var.e) != null) {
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
                            u07 u07Var2 = (u07) this.a.get();
                            if (u07Var2 != null) {
                                i3 = u07Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        u07 u07Var3 = (u07) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    u07 u07Var4 = (u07) this.a.get();
                    if (u07Var4 != null) {
                        i3 = u07Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                u07 u07Var5 = (u07) this.a.get();
                if (u07Var5 != null) {
                    bl8Var = u07Var5.g;
                    hx6 hx6Var = u07Var5.i;
                    if (bl8Var != null) {
                        float f = bl8Var.d;
                        long j2 = bl8Var.n;
                        int i4 = bl8Var.a;
                        long j3 = bl8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (hx6Var != null) {
                                Bundle bundle3 = hx6Var.a;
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
                            long j6 = bl8Var.c;
                            long j7 = bl8Var.e;
                            int i5 = bl8Var.f;
                            CharSequence charSequence = bl8Var.h;
                            List list = bl8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            bl8Var = new bl8(bl8Var.a, j, j6, bl8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, bl8Var.s, bl8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (bl8Var != null) {
                    parcel2.writeInt(1);
                    bl8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof sn5)) {
                    sn5Var2 = (sn5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    sn5Var2 = obj;
                }
            }
            u07 u07Var6 = (u07) this.a.get();
            if (u07Var6 != null && sn5Var2 != null) {
                u07Var6.f.unregister(sn5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (u07Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof sn5)) {
                sn5Var = (sn5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                sn5Var = obj2;
            }
        }
        a(sn5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
