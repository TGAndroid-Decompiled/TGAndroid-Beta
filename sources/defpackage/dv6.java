package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import java.lang.ref.WeakReference;
public final class dv6 extends Binder implements wq5 {
    public final WeakReference a;

    public dv6() {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(null);
    }

    @Override
    public final void g(int i) {
        if (this.a.get() == null) {
            return;
        }
        wte.g();
    }

    @Override
    public final void i(int i) {
        if (this.a.get() == null) {
            return;
        }
        wte.g();
    }

    @Override
    public final void j(do8 do8Var) {
        if (this.a.get() == null) {
            return;
        }
        wte.g();
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        do8 do8Var;
        if (i != 3) {
            if (i != 9) {
                if (i != 1598968902) {
                    WeakReference weakReference = this.a;
                    switch (i) {
                        case 11:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            parcel.readInt();
                            if (weakReference.get() != null) {
                                wte.g();
                                return false;
                            }
                            break;
                        case 12:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            i(parcel.readInt());
                            return true;
                        case 13:
                            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                            if (weakReference.get() != null) {
                                wte.g();
                                return false;
                            }
                            break;
                        default:
                            return super.onTransact(i, parcel, parcel2, i2);
                    }
                    return true;
                }
                parcel2.getClass();
                parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
            g(parcel.readInt());
            return true;
        }
        parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
        if (parcel.readInt() != 0) {
            do8Var = do8.CREATOR.createFromParcel(parcel);
        } else {
            do8Var = null;
        }
        j(do8Var);
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
