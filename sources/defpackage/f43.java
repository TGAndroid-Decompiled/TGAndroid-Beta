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
public final class f43 implements tv4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public f43(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        ojc ojcVar = ojc.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                k43 k43Var = (k43) obj5;
                Context context = k43Var.e;
                Executor executor = (Executor) obj4;
                a53 a53Var = (a53) obj3;
                p33 p33Var = (p33) obj;
                PendingIntent pendingIntent = p33Var.a;
                v33 v33Var = p33Var.b;
                if (pendingIntent == null) {
                    if (v33Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal)) {
                            executor.execute(new d43(a53Var, (byte) 1));
                        }
                        return ojcVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    k53.a(k43Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal)) {
                            Executor executor2 = k43Var.g;
                            if (executor2 != null) {
                                executor2.execute(new e43(k43Var, (byte) 0));
                            } else {
                                ey5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (v33Var != null) {
                    w33 a = jqe.a(v33Var.a, v33Var.b);
                    if (a instanceof n43) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal)) {
                            executor.execute(new ty2(a53Var, (n43) a, (byte) 9));
                        }
                        return ojcVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!y53.a(cancellationSignal)) {
                        executor.execute(new d43(a53Var, (byte) 0));
                    }
                }
                return ojcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                nz4 nz4Var = (nz4) obj5;
                Context context2 = nz4Var.e;
                Executor executor3 = (Executor) obj4;
                a53 a53Var2 = (a53) obj3;
                gf8 gf8Var = (gf8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    k53.a(nz4Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", gf8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal2)) {
                            executor3.execute(new d43(a53Var2, (byte) 9));
                        }
                    }
                }
                return ojcVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                us8 us8Var = (us8) obj3;
                eq7 eq7Var = (eq7) obj;
                ((em5) obj6).getClass();
                us8 us8Var2 = em5.c;
                us8 us8Var3 = em5.d;
                String str3 = "";
                if (((String) s1f.a(eq7Var, us8Var3, "")).equals(str)) {
                    us8 d = em5.d(eq7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        em5.f(eq7Var, str);
                        HashSet hashSet = new HashSet((Collection) s1f.a(eq7Var, us8Var, new HashSet()));
                        hashSet.add(str);
                        eq7Var.d(us8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) s1f.a(eq7Var, us8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) s1f.a(eq7Var, us8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : eq7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((us8) entry.getKey()).a;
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
                    eq7Var.d(new us8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    eq7Var.d(us8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) s1f.a(eq7Var, us8Var, new HashSet()));
                hashSet4.add(str);
                eq7Var.d(us8Var, hashSet4);
                eq7Var.d(us8Var2, Long.valueOf(longValue + 1));
                eq7Var.d(us8Var3, str);
                return obj2;
        }
    }
}
