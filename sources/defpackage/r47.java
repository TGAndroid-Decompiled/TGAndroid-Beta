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
public final class r47 extends Binder implements cr5 {
    public static final int b = 0;
    public final WeakReference a;

    public r47(s47 s47Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(s47Var);
    }

    public final void a(yq5 yq5Var) {
        s47 s47Var = (s47) this.a.get();
        if (s47Var != null && yq5Var != null) {
            s47Var.f.register(yq5Var, new e67("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (s47Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        yq5 yq5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        vp8 vp8Var = null;
        yq5 yq5Var2 = null;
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
                                s47 s47Var = (s47) this.a.get();
                                if (s47Var != null && (bundle = s47Var.e) != null) {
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
                            s47 s47Var2 = (s47) this.a.get();
                            if (s47Var2 != null) {
                                i3 = s47Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        s47 s47Var3 = (s47) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    s47 s47Var4 = (s47) this.a.get();
                    if (s47Var4 != null) {
                        i3 = s47Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                s47 s47Var5 = (s47) this.a.get();
                if (s47Var5 != null) {
                    vp8Var = s47Var5.g;
                    e17 e17Var = s47Var5.i;
                    if (vp8Var != null) {
                        float f = vp8Var.d;
                        long j2 = vp8Var.n;
                        int i4 = vp8Var.a;
                        long j3 = vp8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (e17Var != null) {
                                Bundle bundle3 = e17Var.a;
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
                            long j6 = vp8Var.c;
                            long j7 = vp8Var.e;
                            int i5 = vp8Var.f;
                            CharSequence charSequence = vp8Var.h;
                            List list = vp8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            vp8Var = new vp8(vp8Var.a, j, j6, vp8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, vp8Var.s, vp8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (vp8Var != null) {
                    parcel2.writeInt(1);
                    vp8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof yq5)) {
                    yq5Var2 = (yq5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    yq5Var2 = obj;
                }
            }
            s47 s47Var6 = (s47) this.a.get();
            if (s47Var6 != null && yq5Var2 != null) {
                s47Var6.f.unregister(yq5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (s47Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof yq5)) {
                yq5Var = (yq5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                yq5Var = obj2;
            }
        }
        a(yq5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
