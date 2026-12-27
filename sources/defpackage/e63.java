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
public final class e63 implements w05 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public e63(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        rde rdeVar = rde.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                j63 j63Var = (j63) obj5;
                Context context = j63Var.e;
                Executor executor = (Executor) obj4;
                a73 a73Var = (a73) obj3;
                o53 o53Var = (o53) obj;
                PendingIntent pendingIntent = o53Var.a;
                u53 u53Var = o53Var.b;
                if (pendingIntent == null) {
                    if (u53Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!w73.a(cancellationSignal)) {
                            executor.execute(new c63(a73Var, (byte) 1));
                        }
                        return rdeVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    j73.a(j63Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!w73.a(cancellationSignal)) {
                            Executor executor2 = j63Var.g;
                            if (executor2 != null) {
                                executor2.execute(new d63(j63Var, (byte) 0));
                            } else {
                                i46.f("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (u53Var != null) {
                    v53 a = qng.a(u53Var.a, u53Var.b);
                    if (a instanceof m63) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!w73.a(cancellationSignal)) {
                            executor.execute(new sz2(a73Var, (m63) a, (byte) 11));
                        }
                        return rdeVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!w73.a(cancellationSignal)) {
                        executor.execute(new c63(a73Var, (byte) 0));
                    }
                }
                return rdeVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                p45 p45Var = (p45) obj5;
                Context context2 = p45Var.e;
                Executor executor3 = (Executor) obj4;
                a73 a73Var2 = (a73) obj3;
                gn8 gn8Var = (gn8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!w73.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    j73.a(p45Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", gn8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!w73.a(cancellationSignal2)) {
                            executor3.execute(new c63(a73Var2, (byte) 9));
                        }
                    }
                }
                return rdeVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                x09 x09Var = (x09) obj3;
                mx7 mx7Var = (mx7) obj;
                ((wr5) obj6).getClass();
                x09 x09Var2 = wr5.c;
                x09 x09Var3 = wr5.d;
                String str3 = "";
                if (((String) wyg.a(mx7Var, x09Var3, "")).equals(str)) {
                    x09 d = wr5.d(mx7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        wr5.f(mx7Var, str);
                        HashSet hashSet = new HashSet((Collection) wyg.a(mx7Var, x09Var, new HashSet()));
                        hashSet.add(str);
                        mx7Var.d(x09Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) wyg.a(mx7Var, x09Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) wyg.a(mx7Var, x09Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : mx7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((x09) entry.getKey()).a;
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
                    mx7Var.d(new x09(str3), hashSet3);
                    longValue = longValue2 - 1;
                    mx7Var.d(x09Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) wyg.a(mx7Var, x09Var, new HashSet()));
                hashSet4.add(str);
                mx7Var.d(x09Var, hashSet4);
                mx7Var.d(x09Var2, Long.valueOf(longValue + 1));
                mx7Var.d(x09Var3, str);
                return obj2;
        }
    }
}
