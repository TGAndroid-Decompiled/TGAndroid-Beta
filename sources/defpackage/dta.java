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
public final class dta extends h55 {
    public final boolean F;
    public final rg4 G;
    public final Bundle H;
    public final Integer I;

    public dta(Context context, Looper looper, rg4 rg4Var, Bundle bundle, n55 n55Var, o55 o55Var) {
        super(44, rg4Var, n55Var, o55Var, context, looper);
        this.F = true;
        this.G = rg4Var;
        this.H = bundle;
        this.I = (Integer) rg4Var.h;
    }

    public final void B(ved vedVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = ndb.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            o5f.h(num);
            ghd ghdVar = new ghd(2, account, num.intValue(), googleSignInAccount);
            ngd ngdVar = (ngd) k();
            sgd sgdVar = new sgd(1, ghdVar);
            Parcel c = ngdVar.c();
            agd.b(c, sgdVar);
            agd.c(c, vedVar);
            ngdVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                vedVar.U(new ygd(1, new bv2(8, null, null), null));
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
        if (queryLocalInterface instanceof ngd) {
            return (ngd) queryLocalInterface;
        }
        return new add(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        rg4 rg4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) rg4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) rg4Var.a);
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
