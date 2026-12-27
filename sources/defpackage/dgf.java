package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
public final class dgf extends sb5 {
    public final GoogleSignInOptions F;

    public dgf(Context context, Looper looper, tl4 tl4Var, GoogleSignInOptions googleSignInOptions, yb5 yb5Var, zb5 zb5Var) {
        super(91, tl4Var, yb5Var, zb5Var, context, looper);
        sc5 sc5Var;
        Set<Scope> set = (Set) tl4Var.c;
        if (googleSignInOptions != null) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.h = new HashMap();
            obj.a = new HashSet(googleSignInOptions.b);
            obj.b = googleSignInOptions.e;
            obj.c = googleSignInOptions.f;
            obj.d = googleSignInOptions.d;
            obj.e = googleSignInOptions.h;
            obj.f = googleSignInOptions.c;
            obj.g = googleSignInOptions.n;
            obj.h = GoogleSignInOptions.d(googleSignInOptions.r);
            obj.i = googleSignInOptions.s;
            sc5Var = obj;
        } else {
            ?? obj2 = new Object();
            obj2.a = new HashSet();
            obj2.h = new HashMap();
            sc5Var = obj2;
        }
        sc5Var.i = wff.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = sc5Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = sc5Var.a;
        if (hashSet2.contains(GoogleSignInOptions.I)) {
            Scope scope2 = GoogleSignInOptions.H;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (sc5Var.d && (sc5Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), sc5Var.f, sc5Var.d, sc5Var.b, sc5Var.c, sc5Var.e, sc5Var.g, sc5Var.h, sc5Var.i);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        if (queryLocalInterface instanceof ngf) {
            return (ngf) queryLocalInterface;
        }
        return new ebf(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override
    public final int i() {
        return 12451000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override
    public final Intent m() {
        return lgf.a(this.h, this.F);
    }

    @Override
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
