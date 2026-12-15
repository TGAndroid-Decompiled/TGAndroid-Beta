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
public final class iua extends y55 {
    public final boolean F;
    public final gh4 G;
    public final Bundle H;
    public final Integer I;

    public iua(Context context, Looper looper, gh4 gh4Var, Bundle bundle, f65 f65Var, g65 g65Var) {
        super(44, gh4Var, f65Var, g65Var, context, looper);
        this.F = true;
        this.G = gh4Var;
        this.H = bundle;
        this.I = (Integer) gh4Var.h;
    }

    public final void B(pgd pgdVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = yeb.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            j7f.h(num);
            bjd bjdVar = new bjd(2, account, num.intValue(), googleSignInAccount);
            hid hidVar = (hid) k();
            mid midVar = new mid(1, bjdVar);
            Parcel c = hidVar.c();
            uhd.b(c, midVar);
            uhd.c(c, pgdVar);
            hidVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                pgdVar.U(new sid(1, new mv2(8, null, null), null));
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
        if (queryLocalInterface instanceof hid) {
            return (hid) queryLocalInterface;
        }
        return new ued(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        gh4 gh4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) gh4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) gh4Var.a);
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
