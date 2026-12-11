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
public final class l27 extends Binder implements zp5 {
    public static final int b = 0;
    public final WeakReference a;

    public l27(m27 m27Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(m27Var);
    }

    public final void a(vp5 vp5Var) {
        m27 m27Var = (m27) this.a.get();
        if (m27Var != null && vp5Var != null) {
            m27Var.f.register(vp5Var, new x37("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (m27Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        vp5 vp5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        jn8 jn8Var = null;
        vp5 vp5Var2 = null;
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
                                m27 m27Var = (m27) this.a.get();
                                if (m27Var != null && (bundle = m27Var.e) != null) {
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
                            m27 m27Var2 = (m27) this.a.get();
                            if (m27Var2 != null) {
                                i3 = m27Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        m27 m27Var3 = (m27) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m27 m27Var4 = (m27) this.a.get();
                    if (m27Var4 != null) {
                        i3 = m27Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                m27 m27Var5 = (m27) this.a.get();
                if (m27Var5 != null) {
                    jn8Var = m27Var5.g;
                    wy6 wy6Var = m27Var5.i;
                    if (jn8Var != null) {
                        float f = jn8Var.d;
                        long j2 = jn8Var.n;
                        int i4 = jn8Var.a;
                        long j3 = jn8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (wy6Var != null) {
                                Bundle bundle3 = wy6Var.a;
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
                            long j6 = jn8Var.c;
                            long j7 = jn8Var.e;
                            int i5 = jn8Var.f;
                            CharSequence charSequence = jn8Var.h;
                            List list = jn8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            jn8Var = new jn8(jn8Var.a, j, j6, jn8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, jn8Var.s, jn8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (jn8Var != null) {
                    parcel2.writeInt(1);
                    jn8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof vp5)) {
                    vp5Var2 = (vp5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    vp5Var2 = obj;
                }
            }
            m27 m27Var6 = (m27) this.a.get();
            if (m27Var6 != null && vp5Var2 != null) {
                m27Var6.f.unregister(vp5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (m27Var6.d) {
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
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof vp5)) {
                vp5Var = (vp5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                vp5Var = obj2;
            }
        }
        a(vp5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
