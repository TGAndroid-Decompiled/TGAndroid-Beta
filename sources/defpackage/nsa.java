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
public final class nsa extends p75 {
    public final boolean F;
    public final ai4 G;
    public final Bundle H;
    public final Integer I;

    public nsa(Context context, Looper looper, ai4 ai4Var, Bundle bundle, w75 w75Var, x75 x75Var) {
        super(44, ai4Var, w75Var, x75Var, context, looper);
        this.F = true;
        this.G = ai4Var;
        this.H = bundle;
        this.I = (Integer) ai4Var.h;
    }

    public final void B(j3g j3gVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = adb.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            dvh.h(num);
            v5g v5gVar = new v5g(2, account, num.intValue(), googleSignInAccount);
            b5g b5gVar = (b5g) k();
            g5g g5gVar = new g5g(1, v5gVar);
            Parcel c = b5gVar.c();
            o4g.b(c, g5gVar);
            o4g.c(c, j3gVar);
            b5gVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                j3gVar.U(new m5g(1, new vu2(8, null, null), null));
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
        if (queryLocalInterface instanceof b5g) {
            return (b5g) queryLocalInterface;
        }
        return new o1g(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        ai4 ai4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) ai4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) ai4Var.a);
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
