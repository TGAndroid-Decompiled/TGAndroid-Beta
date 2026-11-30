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
public final class kz6 extends Binder implements qm5 {
    public static final int b = 0;
    public final WeakReference a;

    public kz6(lz6 lz6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(lz6Var);
    }

    public final void a(mm5 mm5Var) {
        lz6 lz6Var = (lz6) this.a.get();
        if (lz6Var != null && mm5Var != null) {
            lz6Var.f.register(mm5Var, new w07("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (lz6Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        mm5 mm5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        cj8 cj8Var = null;
        mm5 mm5Var2 = null;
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
                                lz6 lz6Var = (lz6) this.a.get();
                                if (lz6Var != null && (bundle = lz6Var.e) != null) {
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
                            lz6 lz6Var2 = (lz6) this.a.get();
                            if (lz6Var2 != null) {
                                i3 = lz6Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        lz6 lz6Var3 = (lz6) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    lz6 lz6Var4 = (lz6) this.a.get();
                    if (lz6Var4 != null) {
                        i3 = lz6Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                lz6 lz6Var5 = (lz6) this.a.get();
                if (lz6Var5 != null) {
                    cj8Var = lz6Var5.g;
                    wv6 wv6Var = lz6Var5.i;
                    if (cj8Var != null) {
                        float f = cj8Var.d;
                        long j2 = cj8Var.n;
                        int i4 = cj8Var.a;
                        long j3 = cj8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (wv6Var != null) {
                                Bundle bundle3 = wv6Var.a;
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
                            long j6 = cj8Var.c;
                            long j7 = cj8Var.e;
                            int i5 = cj8Var.f;
                            CharSequence charSequence = cj8Var.h;
                            List list = cj8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            cj8Var = new cj8(cj8Var.a, j, j6, cj8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, cj8Var.s, cj8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (cj8Var != null) {
                    parcel2.writeInt(1);
                    cj8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof mm5)) {
                    mm5Var2 = (mm5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    mm5Var2 = obj;
                }
            }
            lz6 lz6Var6 = (lz6) this.a.get();
            if (lz6Var6 != null && mm5Var2 != null) {
                lz6Var6.f.unregister(mm5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (lz6Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof mm5)) {
                mm5Var = (mm5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                mm5Var = obj2;
            }
        }
        a(mm5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
