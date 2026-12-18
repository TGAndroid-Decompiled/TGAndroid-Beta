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
public final class f2b extends oa5 {
    public final boolean F;
    public final wk4 G;
    public final Bundle H;
    public final Integer I;

    public f2b(Context context, Looper looper, wk4 wk4Var, Bundle bundle, wa5 wa5Var, xa5 xa5Var) {
        super(44, wk4Var, wa5Var, xa5Var, context, looper);
        this.F = true;
        this.G = wk4Var;
        this.H = bundle;
        this.I = (Integer) wk4Var.h;
    }

    public final void B(frd frdVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = tmb.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            mif.h(num);
            std stdVar = new std(2, account, num.intValue(), googleSignInAccount);
            ysd ysdVar = (ysd) k();
            dtd dtdVar = new dtd(1, stdVar);
            Parcel c = ysdVar.c();
            lsd.b(c, dtdVar);
            lsd.c(c, frdVar);
            ysdVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                frdVar.U(new jtd(1, new sw2(8, null, null), null));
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
        if (queryLocalInterface instanceof ysd) {
            return (ysd) queryLocalInterface;
        }
        return new kpd(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        wk4 wk4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) wk4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) wk4Var.a);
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
