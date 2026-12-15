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
public final class m37 extends Binder implements zq5 {
    public static final int b = 0;
    public final WeakReference a;

    public m37(n37 n37Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(n37Var);
    }

    public final void a(vq5 vq5Var) {
        n37 n37Var = (n37) this.a.get();
        if (n37Var != null && vq5Var != null) {
            n37Var.f.register(vq5Var, new y47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (n37Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        vq5 vq5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        po8 po8Var = null;
        vq5 vq5Var2 = null;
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
                                n37 n37Var = (n37) this.a.get();
                                if (n37Var != null && (bundle = n37Var.e) != null) {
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
                            n37 n37Var2 = (n37) this.a.get();
                            if (n37Var2 != null) {
                                i3 = n37Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        n37 n37Var3 = (n37) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    n37 n37Var4 = (n37) this.a.get();
                    if (n37Var4 != null) {
                        i3 = n37Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                n37 n37Var5 = (n37) this.a.get();
                if (n37Var5 != null) {
                    po8Var = n37Var5.g;
                    xz6 xz6Var = n37Var5.i;
                    if (po8Var != null) {
                        float f = po8Var.d;
                        long j2 = po8Var.n;
                        int i4 = po8Var.a;
                        long j3 = po8Var.b;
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
                            long j6 = po8Var.c;
                            long j7 = po8Var.e;
                            int i5 = po8Var.f;
                            CharSequence charSequence = po8Var.h;
                            List list = po8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            po8Var = new po8(po8Var.a, j, j6, po8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, po8Var.s, po8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (po8Var != null) {
                    parcel2.writeInt(1);
                    po8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof vq5)) {
                    vq5Var2 = (vq5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    vq5Var2 = obj;
                }
            }
            n37 n37Var6 = (n37) this.a.get();
            if (n37Var6 != null && vq5Var2 != null) {
                n37Var6.f.unregister(vq5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (n37Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof vq5)) {
                vq5Var = (vq5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                vq5Var = obj2;
            }
        }
        a(vq5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
