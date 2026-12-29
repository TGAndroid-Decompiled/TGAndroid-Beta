package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
public final class i33 implements xw4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public i33(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.a;
        a8f a8fVar = a8f.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                n33 n33Var = (n33) obj5;
                Context context = n33Var.e;
                Executor executor = (Executor) obj4;
                d43 d43Var = (d43) obj3;
                u23 u23Var = (u23) obj;
                PendingIntent pendingIntent = u23Var.a;
                z23 z23Var = u23Var.b;
                if (pendingIntent == null) {
                    if (z23Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b53.a(cancellationSignal)) {
                            executor.execute(new g33(d43Var, (byte) 1));
                        }
                        return a8fVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    n43.a(n33Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b53.a(cancellationSignal)) {
                            Executor executor2 = n33Var.g;
                            if (executor2 != null) {
                                executor2.execute(new h33(n33Var, (byte) 0));
                            } else {
                                vy5.f("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (z23Var != null) {
                    a33 a = djh.a(z23Var.a, z23Var.b);
                    if (a instanceof q33) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b53.a(cancellationSignal)) {
                            executor.execute(new zw2(d43Var, (q33) a, (byte) 11));
                        }
                        return a8fVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!b53.a(cancellationSignal)) {
                        executor.execute(new g33(d43Var, (byte) 0));
                    }
                }
                return a8fVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                p05 p05Var = (p05) obj5;
                Context context2 = p05Var.e;
                Executor executor3 = (Executor) obj4;
                d43 d43Var2 = (d43) obj3;
                ug8 ug8Var = (ug8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    n43.a(p05Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", ug8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b53.a(cancellationSignal2)) {
                            executor3.execute(new g33(d43Var2, (byte) 9));
                        }
                    }
                }
                return a8fVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                eu8 eu8Var = (eu8) obj3;
                nr7 nr7Var = (nr7) obj;
                ((jm5) obj6).getClass();
                eu8 eu8Var2 = jm5.c;
                eu8 eu8Var3 = jm5.d;
                String str3 = "";
                if (((String) jth.a(nr7Var, eu8Var3, "")).equals(str)) {
                    eu8 d = jm5.d(nr7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        jm5.f(nr7Var, str);
                        HashSet hashSet = new HashSet((Collection) jth.a(nr7Var, eu8Var, new HashSet()));
                        hashSet.add(str);
                        nr7Var.d(eu8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) jth.a(nr7Var, eu8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) jth.a(nr7Var, eu8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : nr7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((eu8) entry.getKey()).a;
                                    str4 = str5;
                                    hashSet2 = set;
                                }
                            }
                        }
                    }
                    obj2 = null;
                    HashSet hashSet3 = new HashSet(hashSet2);
                    hashSet3.remove(str4);
                    str3.getClass();
                    nr7Var.d(new eu8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    nr7Var.d(eu8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) jth.a(nr7Var, eu8Var, new HashSet()));
                hashSet4.add(str);
                nr7Var.d(eu8Var, hashSet4);
                nr7Var.d(eu8Var2, Long.valueOf(longValue + 1));
                nr7Var.d(eu8Var3, str);
                return obj2;
        }
    }
}
