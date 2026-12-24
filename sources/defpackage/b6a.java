package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
public final class b6a implements ServiceConnection {
    public cs5 a;
    public final c6a b;

    public b6a(c6a c6aVar) {
        this.b = c6aVar;
    }

    public final boolean a() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final boolean b(Intent intent, Bundle bundle) {
        boolean z;
        cs5 cs5Var = this.a;
        if (cs5Var != null) {
            as5 as5Var = (as5) cs5Var;
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.search.verification.api.ISearchActionVerificationService");
            int i = cn2.a;
            if (intent == null) {
                obtain.writeInt(0);
            } else {
                obtain.writeInt(1);
                intent.writeToParcel(obtain, 0);
            }
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            Parcel a = as5Var.a(obtain, 1);
            if (a.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            a.recycle();
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        cs5 as5Var;
        if (this.b.a) {
            Log.d("SAVerificationClientS", "onServiceConnected");
        }
        int i = bs5.a;
        if (iBinder == null) {
            as5Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.search.verification.api.ISearchActionVerificationService");
            if (queryLocalInterface instanceof cs5) {
                as5Var = (cs5) queryLocalInterface;
            } else {
                as5Var = new as5(iBinder);
            }
        }
        this.a = as5Var;
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a = null;
        if (this.b.a) {
            Log.d("SAVerificationClientS", "onServiceDisconnected");
        }
    }
}
