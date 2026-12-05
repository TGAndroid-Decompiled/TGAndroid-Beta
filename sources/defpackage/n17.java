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
public final class n17 extends Binder implements qo5 {
    public static final int b = 0;
    public final WeakReference a;

    public n17(o17 o17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(o17Var);
    }

    public final void a(mo5 mo5Var) {
        o17 o17Var = (o17) this.a.get();
        if (o17Var != null && mo5Var != null) {
            o17Var.f.register(mo5Var, new z27("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (o17Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        mo5 mo5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        fm8 fm8Var = null;
        mo5 mo5Var2 = null;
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
                                o17 o17Var = (o17) this.a.get();
                                if (o17Var != null && (bundle = o17Var.e) != null) {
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
                            o17 o17Var2 = (o17) this.a.get();
                            if (o17Var2 != null) {
                                i3 = o17Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        o17 o17Var3 = (o17) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    o17 o17Var4 = (o17) this.a.get();
                    if (o17Var4 != null) {
                        i3 = o17Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                o17 o17Var5 = (o17) this.a.get();
                if (o17Var5 != null) {
                    fm8Var = o17Var5.g;
                    yx6 yx6Var = o17Var5.i;
                    if (fm8Var != null) {
                        float f = fm8Var.d;
                        long j2 = fm8Var.n;
                        int i4 = fm8Var.a;
                        long j3 = fm8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (yx6Var != null) {
                                Bundle bundle3 = yx6Var.a;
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
                            long j6 = fm8Var.c;
                            long j7 = fm8Var.e;
                            int i5 = fm8Var.f;
                            CharSequence charSequence = fm8Var.h;
                            List list = fm8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            fm8Var = new fm8(fm8Var.a, j, j6, fm8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, fm8Var.s, fm8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (fm8Var != null) {
                    parcel2.writeInt(1);
                    fm8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof mo5)) {
                    mo5Var2 = (mo5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    mo5Var2 = obj;
                }
            }
            o17 o17Var6 = (o17) this.a.get();
            if (o17Var6 != null && mo5Var2 != null) {
                o17Var6.f.unregister(mo5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (o17Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof mo5)) {
                mo5Var = (mo5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                mo5Var = obj2;
            }
        }
        a(mo5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
