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
public final class sna extends w15 {
    public final boolean F;
    public final q0c G;
    public final Bundle H;
    public final Integer I;

    public sna(Context context, Looper looper, q0c q0cVar, Bundle bundle, c25 c25Var, d25 d25Var) {
        super(44, c25Var, d25Var, q0cVar, context, looper);
        this.F = true;
        this.G = q0cVar;
        this.H = bundle;
        this.I = (Integer) q0cVar.h;
    }

    public final void B(z8d z8dVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = x7b.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            hze.h(num);
            jbd jbdVar = new jbd(2, account, num.intValue(), googleSignInAccount);
            rad radVar = (rad) k();
            wad wadVar = new wad(1, jbdVar);
            Parcel c = radVar.c();
            ead.b(c, wadVar);
            ead.c(c, z8dVar);
            radVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                z8dVar.U(new cbd(1, new cu2(8, null, null), null));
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
        if (queryLocalInterface instanceof rad) {
            return (rad) queryLocalInterface;
        }
        return new e7d(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        q0c q0cVar = this.G;
        boolean equals = this.h.getPackageName().equals((String) q0cVar.d);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) q0cVar.d);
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
