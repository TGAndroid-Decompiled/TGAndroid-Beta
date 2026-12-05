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
public final class ura extends w35 {
    public final boolean F;
    public final jg4 G;
    public final Bundle H;
    public final Integer I;

    public ura(Context context, Looper looper, jg4 jg4Var, Bundle bundle, d45 d45Var, e45 e45Var) {
        super(44, jg4Var, d45Var, e45Var, context, looper);
        this.F = true;
        this.G = jg4Var;
        this.H = bundle;
        this.I = (Integer) jg4Var.h;
    }

    public final void B(wdd wddVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = hcb.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            n4f.h(num);
            hgd hgdVar = new hgd(2, account, num.intValue(), googleSignInAccount);
            ofd ofdVar = (ofd) k();
            tfd tfdVar = new tfd(1, hgdVar);
            Parcel c = ofdVar.c();
            bfd.b(c, tfdVar);
            bfd.c(c, wddVar);
            ofdVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                wddVar.U(new zfd(1, new su2(8, null, null), null));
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
        if (queryLocalInterface instanceof ofd) {
            return (ofd) queryLocalInterface;
        }
        return new bcd(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        jg4 jg4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) jg4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) jg4Var.a);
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
