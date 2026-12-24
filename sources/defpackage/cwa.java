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
public final class cwa extends k65 {
    public final boolean F;
    public final eh4 G;
    public final Bundle H;
    public final Integer I;

    public cwa(Context context, Looper looper, eh4 eh4Var, Bundle bundle, q65 q65Var, r65 r65Var) {
        super(44, eh4Var, q65Var, r65Var, context, looper);
        this.F = true;
        this.G = eh4Var;
        this.H = bundle;
        this.I = (Integer) eh4Var.h;
    }

    public final void B(dkd dkdVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = vgb.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            raf.h(num);
            nmd nmdVar = new nmd(2, account, num.intValue(), googleSignInAccount);
            vld vldVar = (vld) k();
            amd amdVar = new amd(1, nmdVar);
            Parcel c = vldVar.c();
            ild.b(c, amdVar);
            ild.c(c, dkdVar);
            vldVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                dkdVar.U(new gmd(1, new kv2(8, null, null), null));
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
        if (queryLocalInterface instanceof vld) {
            return (vld) queryLocalInterface;
        }
        return new iid(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        eh4 eh4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) eh4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) eh4Var.a);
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
