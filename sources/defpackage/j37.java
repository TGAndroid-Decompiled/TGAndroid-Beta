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
public final class j37 extends Binder implements wq5 {
    public static final int b = 0;
    public final WeakReference a;

    public j37(k37 k37Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(k37Var);
    }

    public final void a(sq5 sq5Var) {
        k37 k37Var = (k37) this.a.get();
        if (k37Var != null && sq5Var != null) {
            k37Var.f.register(sq5Var, new v47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (k37Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        sq5 sq5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        mo8 mo8Var = null;
        sq5 sq5Var2 = null;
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
                                k37 k37Var = (k37) this.a.get();
                                if (k37Var != null && (bundle = k37Var.e) != null) {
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
                            k37 k37Var2 = (k37) this.a.get();
                            if (k37Var2 != null) {
                                i3 = k37Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        k37 k37Var3 = (k37) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    k37 k37Var4 = (k37) this.a.get();
                    if (k37Var4 != null) {
                        i3 = k37Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                k37 k37Var5 = (k37) this.a.get();
                if (k37Var5 != null) {
                    mo8Var = k37Var5.g;
                    uz6 uz6Var = k37Var5.i;
                    if (mo8Var != null) {
                        float f = mo8Var.d;
                        long j2 = mo8Var.n;
                        int i4 = mo8Var.a;
                        long j3 = mo8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (uz6Var != null) {
                                Bundle bundle3 = uz6Var.a;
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
                            long j6 = mo8Var.c;
                            long j7 = mo8Var.e;
                            int i5 = mo8Var.f;
                            CharSequence charSequence = mo8Var.h;
                            List list = mo8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            mo8Var = new mo8(mo8Var.a, j, j6, mo8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, mo8Var.s, mo8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (mo8Var != null) {
                    parcel2.writeInt(1);
                    mo8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof sq5)) {
                    sq5Var2 = (sq5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    sq5Var2 = obj;
                }
            }
            k37 k37Var6 = (k37) this.a.get();
            if (k37Var6 != null && sq5Var2 != null) {
                k37Var6.f.unregister(sq5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (k37Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof sq5)) {
                sq5Var = (sq5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                sq5Var = obj2;
            }
        }
        a(sq5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
