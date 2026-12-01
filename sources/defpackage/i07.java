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
public final class i07 extends Binder implements nn5 {
    public static final int b = 0;
    public final WeakReference a;

    public i07(j07 j07Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(j07Var);
    }

    public final void a(jn5 jn5Var) {
        j07 j07Var = (j07) this.a.get();
        if (j07Var != null && jn5Var != null) {
            j07Var.f.register(jn5Var, new u17("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (j07Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        jn5 jn5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        ik8 ik8Var = null;
        jn5 jn5Var2 = null;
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
                                j07 j07Var = (j07) this.a.get();
                                if (j07Var != null && (bundle = j07Var.e) != null) {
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
                            j07 j07Var2 = (j07) this.a.get();
                            if (j07Var2 != null) {
                                i3 = j07Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        j07 j07Var3 = (j07) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    j07 j07Var4 = (j07) this.a.get();
                    if (j07Var4 != null) {
                        i3 = j07Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                j07 j07Var5 = (j07) this.a.get();
                if (j07Var5 != null) {
                    ik8Var = j07Var5.g;
                    tw6 tw6Var = j07Var5.i;
                    if (ik8Var != null) {
                        float f = ik8Var.d;
                        long j2 = ik8Var.n;
                        int i4 = ik8Var.a;
                        long j3 = ik8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (tw6Var != null) {
                                Bundle bundle3 = tw6Var.a;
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
                            long j6 = ik8Var.c;
                            long j7 = ik8Var.e;
                            int i5 = ik8Var.f;
                            CharSequence charSequence = ik8Var.h;
                            List list = ik8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            ik8Var = new ik8(ik8Var.a, j, j6, ik8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, ik8Var.s, ik8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (ik8Var != null) {
                    parcel2.writeInt(1);
                    ik8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof jn5)) {
                    jn5Var2 = (jn5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    jn5Var2 = obj;
                }
            }
            j07 j07Var6 = (j07) this.a.get();
            if (j07Var6 != null && jn5Var2 != null) {
                j07Var6.f.unregister(jn5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (j07Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof jn5)) {
                jn5Var = (jn5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                jn5Var = obj2;
            }
        }
        a(jn5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
