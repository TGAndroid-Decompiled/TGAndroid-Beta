package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
public final class e3a implements ServiceConnection {
    public sq5 a;
    public final f3a b;

    public e3a(f3a f3aVar) {
        this.b = f3aVar;
    }

    public final boolean a() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final boolean b(Intent intent, Bundle bundle) {
        boolean z;
        sq5 sq5Var = this.a;
        if (sq5Var != null) {
            qq5 qq5Var = (qq5) sq5Var;
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.search.verification.api.ISearchActionVerificationService");
            int i = sm2.a;
            if (intent == null) {
                obtain.writeInt(0);
            } else {
                obtain.writeInt(1);
                intent.writeToParcel(obtain, 0);
            }
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            Parcel a = qq5Var.a(obtain, 1);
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
        sq5 qq5Var;
        if (this.b.a) {
            Log.d("SAVerificationClientS", "onServiceConnected");
        }
        int i = rq5.a;
        if (iBinder == null) {
            qq5Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.search.verification.api.ISearchActionVerificationService");
            if (queryLocalInterface instanceof sq5) {
                qq5Var = (sq5) queryLocalInterface;
            } else {
                qq5Var = new qq5(iBinder);
            }
        }
        this.a = qq5Var;
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a = null;
        if (this.b.a) {
            Log.d("SAVerificationClientS", "onServiceDisconnected");
        }
    }
}
