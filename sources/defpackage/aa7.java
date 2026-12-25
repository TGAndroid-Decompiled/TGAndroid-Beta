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
public final class aa7 extends Binder implements uw5 {
    public static final int b = 0;
    public final WeakReference a;

    public aa7(ba7 ba7Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(ba7Var);
    }

    public final void a(qw5 qw5Var) {
        ba7 ba7Var = (ba7) this.a.get();
        if (ba7Var != null && qw5Var != null) {
            ba7Var.f.register(qw5Var, new mb7("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (ba7Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        qw5 qw5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        sv8 sv8Var = null;
        qw5 qw5Var2 = null;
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
                                ba7 ba7Var = (ba7) this.a.get();
                                if (ba7Var != null && (bundle = ba7Var.e) != null) {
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
                            ba7 ba7Var2 = (ba7) this.a.get();
                            if (ba7Var2 != null) {
                                i3 = ba7Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        ba7 ba7Var3 = (ba7) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    ba7 ba7Var4 = (ba7) this.a.get();
                    if (ba7Var4 != null) {
                        i3 = ba7Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                ba7 ba7Var5 = (ba7) this.a.get();
                if (ba7Var5 != null) {
                    sv8Var = ba7Var5.g;
                    m67 m67Var = ba7Var5.i;
                    if (sv8Var != null) {
                        float f = sv8Var.d;
                        long j2 = sv8Var.n;
                        int i4 = sv8Var.a;
                        long j3 = sv8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (m67Var != null) {
                                Bundle bundle3 = m67Var.a;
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
                            long j6 = sv8Var.c;
                            long j7 = sv8Var.e;
                            int i5 = sv8Var.f;
                            CharSequence charSequence = sv8Var.h;
                            List list = sv8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            sv8Var = new sv8(sv8Var.a, j, j6, sv8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, sv8Var.s, sv8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (sv8Var != null) {
                    parcel2.writeInt(1);
                    sv8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof qw5)) {
                    qw5Var2 = (qw5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    qw5Var2 = obj;
                }
            }
            ba7 ba7Var6 = (ba7) this.a.get();
            if (ba7Var6 != null && qw5Var2 != null) {
                ba7Var6.f.unregister(qw5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (ba7Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof qw5)) {
                qw5Var = (qw5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                qw5Var = obj2;
            }
        }
        a(qw5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
