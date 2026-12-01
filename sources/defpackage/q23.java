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
public final class q23 implements st4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public q23(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        gec gecVar = gec.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                v23 v23Var = (v23) obj5;
                Context context = v23Var.e;
                Executor executor = (Executor) obj4;
                l33 l33Var = (l33) obj3;
                a23 a23Var = (a23) obj;
                PendingIntent pendingIntent = a23Var.a;
                g23 g23Var = a23Var.b;
                if (pendingIntent == null) {
                    if (g23Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j43.a(cancellationSignal)) {
                            executor.execute(new o23(l33Var, (byte) 1));
                        }
                        return gecVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    v33.a(v23Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j43.a(cancellationSignal)) {
                            Executor executor2 = v23Var.g;
                            if (executor2 != null) {
                                executor2.execute(new p23(v23Var, (byte) 0));
                            } else {
                                uu5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (g23Var != null) {
                    h23 a = qke.a(g23Var.a, g23Var.b);
                    if (a instanceof y23) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j43.a(cancellationSignal)) {
                            executor.execute(new fw2(l33Var, (y23) a, (byte) 10));
                        }
                        return gecVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!j43.a(cancellationSignal)) {
                        executor.execute(new o23(l33Var, (byte) 0));
                    }
                }
                return gecVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                kx4 kx4Var = (kx4) obj5;
                Context context2 = kx4Var.e;
                Executor executor3 = (Executor) obj4;
                l33 l33Var2 = (l33) obj3;
                va8 va8Var = (va8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j43.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    v33.a(kx4Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", va8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j43.a(cancellationSignal2)) {
                            executor3.execute(new o23(l33Var2, (byte) 9));
                        }
                    }
                }
                return gecVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                mo8 mo8Var = (mo8) obj3;
                cn7 cn7Var = (cn7) obj;
                ((ti5) obj6).getClass();
                mo8 mo8Var2 = ti5.c;
                mo8 mo8Var3 = ti5.d;
                String str3 = "";
                if (((String) xve.a(cn7Var, mo8Var3, "")).equals(str)) {
                    mo8 d = ti5.d(cn7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        ti5.f(cn7Var, str);
                        HashSet hashSet = new HashSet((Collection) xve.a(cn7Var, mo8Var, new HashSet()));
                        hashSet.add(str);
                        cn7Var.d(mo8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) xve.a(cn7Var, mo8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) xve.a(cn7Var, mo8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : cn7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((mo8) entry.getKey()).a;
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
                    cn7Var.d(new mo8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    cn7Var.d(mo8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) xve.a(cn7Var, mo8Var, new HashSet()));
                hashSet4.add(str);
                cn7Var.d(mo8Var, hashSet4);
                cn7Var.d(mo8Var2, Long.valueOf(longValue + 1));
                cn7Var.d(mo8Var3, str);
                return obj2;
        }
    }
}
