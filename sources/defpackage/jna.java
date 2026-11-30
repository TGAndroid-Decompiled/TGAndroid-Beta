package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class jna extends a15 {
    public final boolean F;
    public final f0c G;
    public final Bundle H;
    public final Integer I;

    public jna(Context context, Looper looper, f0c f0cVar, Bundle bundle, h15 h15Var, i15 i15Var) {
        super(44, h15Var, i15Var, f0cVar, context, looper);
        this.F = true;
        this.G = f0cVar;
        this.H = bundle;
        this.I = (Integer) f0cVar.h;
    }

    public final void B(n8d n8dVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = q7b.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            vye.h(num);
            xad xadVar = new xad(2, account, num.intValue(), googleSignInAccount);
            fad fadVar = (fad) k();
            kad kadVar = new kad(1, xadVar);
            Parcel c = fadVar.c();
            s9d.b(c, kadVar);
            s9d.c(c, n8dVar);
            fadVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                n8dVar.U(new qad(1, new ft2(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if (queryLocalInterface instanceof fad) {
            return (fad) queryLocalInterface;
        }
        return new s6d(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        f0c f0cVar = this.G;
        boolean equals = this.h.getPackageName().equals((String) f0cVar.d);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) f0cVar.d);
        }
        return bundle;
    }

    @Override
    public final int i() {
        return 12451000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override
    public final boolean w() {
        return this.F;
    }
}
