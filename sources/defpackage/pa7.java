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
public final class pa7 extends Binder implements yw5 {
    public static final int b = 0;
    public final WeakReference a;

    public pa7(qa7 qa7Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(qa7Var);
    }

    public final void a(uw5 uw5Var) {
        qa7 qa7Var = (qa7) this.a.get();
        if (qa7Var != null && uw5Var != null) {
            qa7Var.f.register(uw5Var, new bc7("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (qa7Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        uw5 uw5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        sw8 sw8Var = null;
        uw5 uw5Var2 = null;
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
                                qa7 qa7Var = (qa7) this.a.get();
                                if (qa7Var != null && (bundle = qa7Var.e) != null) {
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
                            qa7 qa7Var2 = (qa7) this.a.get();
                            if (qa7Var2 != null) {
                                i3 = qa7Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        qa7 qa7Var3 = (qa7) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    qa7 qa7Var4 = (qa7) this.a.get();
                    if (qa7Var4 != null) {
                        i3 = qa7Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                qa7 qa7Var5 = (qa7) this.a.get();
                if (qa7Var5 != null) {
                    sw8Var = qa7Var5.g;
                    b77 b77Var = qa7Var5.i;
                    if (sw8Var != null) {
                        float f = sw8Var.d;
                        long j2 = sw8Var.n;
                        int i4 = sw8Var.a;
                        long j3 = sw8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (b77Var != null) {
                                Bundle bundle3 = b77Var.a;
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
                            long j6 = sw8Var.c;
                            long j7 = sw8Var.e;
                            int i5 = sw8Var.f;
                            CharSequence charSequence = sw8Var.h;
                            List list = sw8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            sw8Var = new sw8(sw8Var.a, j, j6, sw8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, sw8Var.s, sw8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (sw8Var != null) {
                    parcel2.writeInt(1);
                    sw8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof uw5)) {
                    uw5Var2 = (uw5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    uw5Var2 = obj;
                }
            }
            qa7 qa7Var6 = (qa7) this.a.get();
            if (qa7Var6 != null && uw5Var2 != null) {
                qa7Var6.f.unregister(uw5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (qa7Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof uw5)) {
                uw5Var = (uw5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                uw5Var = obj2;
            }
        }
        a(uw5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
