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
public final class jua extends z55 {
    public final boolean F;
    public final hh4 G;
    public final Bundle H;
    public final Integer I;

    public jua(Context context, Looper looper, hh4 hh4Var, Bundle bundle, g65 g65Var, h65 h65Var) {
        super(44, hh4Var, g65Var, h65Var, context, looper);
        this.F = true;
        this.G = hh4Var;
        this.H = bundle;
        this.I = (Integer) hh4Var.h;
    }

    public final void B(rgd rgdVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = zeb.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            l7f.h(num);
            djd djdVar = new djd(2, account, num.intValue(), googleSignInAccount);
            jid jidVar = (jid) k();
            oid oidVar = new oid(1, djdVar);
            Parcel c = jidVar.c();
            whd.b(c, oidVar);
            whd.c(c, rgdVar);
            jidVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                rgdVar.U(new uid(1, new mv2(8, null, null), null));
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
        if (queryLocalInterface instanceof jid) {
            return (jid) queryLocalInterface;
        }
        return new wed(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        hh4 hh4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) hh4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) hh4Var.a);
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
