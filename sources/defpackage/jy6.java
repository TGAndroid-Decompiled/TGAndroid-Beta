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
public final class jy6 extends Binder implements ml5 {
    public static final int b = 0;
    public final WeakReference a;

    public jy6(ky6 ky6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(ky6Var);
    }

    public final void a(il5 il5Var) {
        ky6 ky6Var = (ky6) this.a.get();
        if (ky6Var != null && il5Var != null) {
            ky6Var.f.register(il5Var, new vz6("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (ky6Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        il5 il5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        uh8 uh8Var = null;
        il5 il5Var2 = null;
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
                                ky6 ky6Var = (ky6) this.a.get();
                                if (ky6Var != null && (bundle = ky6Var.e) != null) {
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
                            ky6 ky6Var2 = (ky6) this.a.get();
                            if (ky6Var2 != null) {
                                i3 = ky6Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        ky6 ky6Var3 = (ky6) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    ky6 ky6Var4 = (ky6) this.a.get();
                    if (ky6Var4 != null) {
                        i3 = ky6Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                ky6 ky6Var5 = (ky6) this.a.get();
                if (ky6Var5 != null) {
                    uh8Var = ky6Var5.g;
                    tu6 tu6Var = ky6Var5.i;
                    if (uh8Var != null) {
                        float f = uh8Var.d;
                        long j2 = uh8Var.n;
                        int i4 = uh8Var.a;
                        long j3 = uh8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (tu6Var != null) {
                                Bundle bundle3 = tu6Var.a;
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
                            long j6 = uh8Var.c;
                            long j7 = uh8Var.e;
                            int i5 = uh8Var.f;
                            CharSequence charSequence = uh8Var.h;
                            List list = uh8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            uh8Var = new uh8(uh8Var.a, j, j6, uh8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, uh8Var.s, uh8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (uh8Var != null) {
                    parcel2.writeInt(1);
                    uh8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof il5)) {
                    il5Var2 = (il5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    il5Var2 = obj;
                }
            }
            ky6 ky6Var6 = (ky6) this.a.get();
            if (ky6Var6 != null && il5Var2 != null) {
                ky6Var6.f.unregister(il5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (ky6Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof il5)) {
                il5Var = (il5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                il5Var = obj2;
            }
        }
        a(il5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
