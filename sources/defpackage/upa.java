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
public final class upa extends s25 {
    public final boolean F;
    public final df4 G;
    public final Bundle H;
    public final Integer I;

    public upa(Context context, Looper looper, df4 df4Var, Bundle bundle, z25 z25Var, a35 a35Var) {
        super(44, df4Var, z25Var, a35Var, context, looper);
        this.F = true;
        this.G = df4Var;
        this.H = bundle;
        this.I = (Integer) df4Var.h;
    }

    public final void B(fbd fbdVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = y9b.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            t1f.h(num);
            pdd pddVar = new pdd(2, account, num.intValue(), googleSignInAccount);
            xcd xcdVar = (xcd) k();
            cdd cddVar = new cdd(1, pddVar);
            Parcel c = xcdVar.c();
            kcd.b(c, cddVar);
            kcd.c(c, fbdVar);
            xcdVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                fbdVar.U(new idd(1, new zt2(8, null, null), null));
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
        if (queryLocalInterface instanceof xcd) {
            return (xcd) queryLocalInterface;
        }
        return new k9d(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        df4 df4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) df4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) df4Var.a);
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
