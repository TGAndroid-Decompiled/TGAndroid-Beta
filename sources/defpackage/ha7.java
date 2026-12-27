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
public final class ha7 extends Binder implements pw5 {
    public static final int b = 0;
    public final WeakReference a;

    public ha7(ia7 ia7Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(ia7Var);
    }

    public final void a(lw5 lw5Var) {
        ia7 ia7Var = (ia7) this.a.get();
        if (ia7Var != null && lw5Var != null) {
            ia7Var.f.register(lw5Var, new tb7("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (ia7Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        lw5 lw5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        nw8 nw8Var = null;
        lw5 lw5Var2 = null;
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
                                ia7 ia7Var = (ia7) this.a.get();
                                if (ia7Var != null && (bundle = ia7Var.e) != null) {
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
                            ia7 ia7Var2 = (ia7) this.a.get();
                            if (ia7Var2 != null) {
                                i3 = ia7Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        ia7 ia7Var3 = (ia7) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    ia7 ia7Var4 = (ia7) this.a.get();
                    if (ia7Var4 != null) {
                        i3 = ia7Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                ia7 ia7Var5 = (ia7) this.a.get();
                if (ia7Var5 != null) {
                    nw8Var = ia7Var5.g;
                    u67 u67Var = ia7Var5.i;
                    if (nw8Var != null) {
                        float f = nw8Var.d;
                        long j2 = nw8Var.n;
                        int i4 = nw8Var.a;
                        long j3 = nw8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (u67Var != null) {
                                Bundle bundle3 = u67Var.a;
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
                            long j6 = nw8Var.c;
                            long j7 = nw8Var.e;
                            int i5 = nw8Var.f;
                            CharSequence charSequence = nw8Var.h;
                            List list = nw8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            nw8Var = new nw8(nw8Var.a, j, j6, nw8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, nw8Var.s, nw8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (nw8Var != null) {
                    parcel2.writeInt(1);
                    nw8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof lw5)) {
                    lw5Var2 = (lw5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    lw5Var2 = obj;
                }
            }
            ia7 ia7Var6 = (ia7) this.a.get();
            if (ia7Var6 != null && lw5Var2 != null) {
                ia7Var6.f.unregister(lw5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (ia7Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof lw5)) {
                lw5Var = (lw5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                lw5Var = obj2;
            }
        }
        a(lw5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
