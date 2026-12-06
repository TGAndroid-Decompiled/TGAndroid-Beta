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
public final class dhd extends c45 {
    public final GoogleSignInOptions F;

    public dhd(Context context, Looper looper, ng4 ng4Var, GoogleSignInOptions googleSignInOptions, j45 j45Var, k45 k45Var) {
        super(91, ng4Var, j45Var, k45Var, context, looper);
        c55 c55Var;
        Set<Scope> set = (Set) ng4Var.c;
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
            obj.h = GoogleSignInOptions.c(googleSignInOptions.r);
            obj.i = googleSignInOptions.s;
            c55Var = obj;
        } else {
            ?? obj2 = new Object();
            obj2.a = new HashSet();
            obj2.h = new HashMap();
            c55Var = obj2;
        }
        c55Var.i = wgd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = c55Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = c55Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (c55Var.d && (c55Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), c55Var.f, c55Var.d, c55Var.b, c55Var.c, c55Var.e, c55Var.g, c55Var.h, c55Var.i);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        if (queryLocalInterface instanceof nhd) {
            return (nhd) queryLocalInterface;
        }
        return new hcd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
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
        return lhd.a(this.h, this.F);
    }

    @Override
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
