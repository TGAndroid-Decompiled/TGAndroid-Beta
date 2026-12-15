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
public final class lua extends b65 {
    public final boolean F;
    public final hh4 G;
    public final Bundle H;
    public final Integer I;

    public lua(Context context, Looper looper, hh4 hh4Var, Bundle bundle, i65 i65Var, j65 j65Var) {
        super(44, hh4Var, i65Var, j65Var, context, looper);
        this.F = true;
        this.G = hh4Var;
        this.H = bundle;
        this.I = (Integer) hh4Var.h;
    }

    public final void B(tgd tgdVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = bfb.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            n7f.h(num);
            fjd fjdVar = new fjd(2, account, num.intValue(), googleSignInAccount);
            lid lidVar = (lid) k();
            qid qidVar = new qid(1, fjdVar);
            Parcel c = lidVar.c();
            yhd.b(c, qidVar);
            yhd.c(c, tgdVar);
            lidVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                tgdVar.U(new wid(1, new mv2(8, null, null), null));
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
        if (queryLocalInterface instanceof lid) {
            return (lid) queryLocalInterface;
        }
        return new yed(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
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
