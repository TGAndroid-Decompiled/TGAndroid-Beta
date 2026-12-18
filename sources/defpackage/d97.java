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
public final class d97 extends Binder implements rv5 {
    public static final int b = 0;
    public final WeakReference a;

    public d97(e97 e97Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(e97Var);
    }

    public final void a(nv5 nv5Var) {
        e97 e97Var = (e97) this.a.get();
        if (e97Var != null && nv5Var != null) {
            e97Var.f.register(nv5Var, new oa7("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (e97Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        nv5 nv5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        fv8 fv8Var = null;
        nv5 nv5Var2 = null;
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
                                e97 e97Var = (e97) this.a.get();
                                if (e97Var != null && (bundle = e97Var.e) != null) {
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
                            e97 e97Var2 = (e97) this.a.get();
                            if (e97Var2 != null) {
                                i3 = e97Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        e97 e97Var3 = (e97) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    e97 e97Var4 = (e97) this.a.get();
                    if (e97Var4 != null) {
                        i3 = e97Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                e97 e97Var5 = (e97) this.a.get();
                if (e97Var5 != null) {
                    fv8Var = e97Var5.g;
                    p57 p57Var = e97Var5.i;
                    if (fv8Var != null) {
                        float f = fv8Var.d;
                        long j2 = fv8Var.n;
                        int i4 = fv8Var.a;
                        long j3 = fv8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (p57Var != null) {
                                Bundle bundle3 = p57Var.a;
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
                            long j6 = fv8Var.c;
                            long j7 = fv8Var.e;
                            int i5 = fv8Var.f;
                            CharSequence charSequence = fv8Var.h;
                            List list = fv8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            fv8Var = new fv8(fv8Var.a, j, j6, fv8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, fv8Var.s, fv8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (fv8Var != null) {
                    parcel2.writeInt(1);
                    fv8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof nv5)) {
                    nv5Var2 = (nv5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    nv5Var2 = obj;
                }
            }
            e97 e97Var6 = (e97) this.a.get();
            if (e97Var6 != null && nv5Var2 != null) {
                e97Var6.f.unregister(nv5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (e97Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof nv5)) {
                nv5Var = (nv5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                nv5Var = obj2;
            }
        }
        a(nv5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
