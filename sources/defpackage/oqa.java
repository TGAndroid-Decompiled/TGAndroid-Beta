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
public final class oqa extends o35 {
    public final boolean F;
    public final ag4 G;
    public final Bundle H;
    public final Integer I;

    public oqa(Context context, Looper looper, ag4 ag4Var, Bundle bundle, v35 v35Var, w35 w35Var) {
        super(44, ag4Var, v35Var, w35Var, context, looper);
        this.F = true;
        this.G = ag4Var;
        this.H = bundle;
        this.I = (Integer) ag4Var.h;
    }

    public final void B(hcd hcdVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = vab.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            u2f.h(num);
            red redVar = new red(2, account, num.intValue(), googleSignInAccount);
            zdd zddVar = (zdd) k();
            eed eedVar = new eed(1, redVar);
            Parcel c = zddVar.c();
            mdd.b(c, eedVar);
            mdd.c(c, hcdVar);
            zddVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                hcdVar.U(new ked(1, new su2(8, null, null), null));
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
        if (queryLocalInterface instanceof zdd) {
            return (zdd) queryLocalInterface;
        }
        return new mad(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        ag4 ag4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) ag4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) ag4Var.a);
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
