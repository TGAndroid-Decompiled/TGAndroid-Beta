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
public final class ifd extends o35 {
    public final GoogleSignInOptions F;

    public ifd(Context context, Looper looper, ag4 ag4Var, GoogleSignInOptions googleSignInOptions, v35 v35Var, w35 w35Var) {
        super(91, ag4Var, v35Var, w35Var, context, looper);
        o45 o45Var;
        Set<Scope> set = (Set) ag4Var.c;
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
            o45Var = obj;
        } else {
            ?? obj2 = new Object();
            obj2.a = new HashSet();
            obj2.h = new HashMap();
            o45Var = obj2;
        }
        o45Var.i = bfd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = o45Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = o45Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (o45Var.d && (o45Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), o45Var.f, o45Var.d, o45Var.b, o45Var.c, o45Var.e, o45Var.g, o45Var.h, o45Var.i);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        if (queryLocalInterface instanceof sfd) {
            return (sfd) queryLocalInterface;
        }
        return new mad(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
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
        return qfd.a(this.h, this.F);
    }

    @Override
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
