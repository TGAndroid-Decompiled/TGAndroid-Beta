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
public final class g37 extends Binder implements uq5 {
    public static final int b = 0;
    public final WeakReference a;

    public g37(h37 h37Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(h37Var);
    }

    public final void a(qq5 qq5Var) {
        h37 h37Var = (h37) this.a.get();
        if (h37Var != null && qq5Var != null) {
            h37Var.f.register(qq5Var, new s47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (h37Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        qq5 qq5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        jo8 jo8Var = null;
        qq5 qq5Var2 = null;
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
                                h37 h37Var = (h37) this.a.get();
                                if (h37Var != null && (bundle = h37Var.e) != null) {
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
                            h37 h37Var2 = (h37) this.a.get();
                            if (h37Var2 != null) {
                                i3 = h37Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        h37 h37Var3 = (h37) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    h37 h37Var4 = (h37) this.a.get();
                    if (h37Var4 != null) {
                        i3 = h37Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                h37 h37Var5 = (h37) this.a.get();
                if (h37Var5 != null) {
                    jo8Var = h37Var5.g;
                    rz6 rz6Var = h37Var5.i;
                    if (jo8Var != null) {
                        float f = jo8Var.d;
                        long j2 = jo8Var.n;
                        int i4 = jo8Var.a;
                        long j3 = jo8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (rz6Var != null) {
                                Bundle bundle3 = rz6Var.a;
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
                            long j6 = jo8Var.c;
                            long j7 = jo8Var.e;
                            int i5 = jo8Var.f;
                            CharSequence charSequence = jo8Var.h;
                            List list = jo8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            jo8Var = new jo8(jo8Var.a, j, j6, jo8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, jo8Var.s, jo8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (jo8Var != null) {
                    parcel2.writeInt(1);
                    jo8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof qq5)) {
                    qq5Var2 = (qq5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    qq5Var2 = obj;
                }
            }
            h37 h37Var6 = (h37) this.a.get();
            if (h37Var6 != null && qq5Var2 != null) {
                h37Var6.f.unregister(qq5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (h37Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof qq5)) {
                qq5Var = (qq5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                qq5Var = obj2;
            }
        }
        a(qq5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
