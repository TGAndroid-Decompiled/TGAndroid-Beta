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
public final class k63 implements a15 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public k63(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        etc etcVar = etc.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                p63 p63Var = (p63) obj5;
                Context context = p63Var.e;
                Executor executor = (Executor) obj4;
                g73 g73Var = (g73) obj3;
                u53 u53Var = (u53) obj;
                PendingIntent pendingIntent = u53Var.a;
                a63 a63Var = u53Var.b;
                if (pendingIntent == null) {
                    if (a63Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d83.a(cancellationSignal)) {
                            executor.execute(new i63(g73Var, (byte) 1));
                        }
                        return etcVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    q73.a(p63Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d83.a(cancellationSignal)) {
                            Executor executor2 = p63Var.g;
                            if (executor2 != null) {
                                executor2.execute(new j63(p63Var, (byte) 0));
                            } else {
                                n46.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (a63Var != null) {
                    b63 a = b3f.a(a63Var.a, a63Var.b);
                    if (a instanceof s63) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d83.a(cancellationSignal)) {
                            executor.execute(new yz2(g73Var, (s63) a, (byte) 11));
                        }
                        return etcVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!d83.a(cancellationSignal)) {
                        executor.execute(new i63(g73Var, (byte) 0));
                    }
                }
                return etcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                s45 s45Var = (s45) obj5;
                Context context2 = s45Var.e;
                Executor executor3 = (Executor) obj4;
                g73 g73Var2 = (g73) obj3;
                km8 km8Var = (km8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!d83.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    q73.a(s45Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", km8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d83.a(cancellationSignal2)) {
                            executor3.execute(new i63(g73Var2, (byte) 9));
                        }
                    }
                }
                return etcVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                b09 b09Var = (b09) obj3;
                cx7 cx7Var = (cx7) obj;
                ((bs5) obj6).getClass();
                b09 b09Var2 = bs5.c;
                b09 b09Var3 = bs5.d;
                String str3 = "";
                if (((String) hef.a(cx7Var, b09Var3, "")).equals(str)) {
                    b09 d = bs5.d(cx7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        bs5.f(cx7Var, str);
                        HashSet hashSet = new HashSet((Collection) hef.a(cx7Var, b09Var, new HashSet()));
                        hashSet.add(str);
                        cx7Var.d(b09Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) hef.a(cx7Var, b09Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) hef.a(cx7Var, b09Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : cx7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((b09) entry.getKey()).a;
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
                    cx7Var.d(new b09(str3), hashSet3);
                    longValue = longValue2 - 1;
                    cx7Var.d(b09Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) hef.a(cx7Var, b09Var, new HashSet()));
                hashSet4.add(str);
                cx7Var.d(b09Var, hashSet4);
                cx7Var.d(b09Var2, Long.valueOf(longValue + 1));
                cx7Var.d(b09Var3, str);
                return obj2;
        }
    }
}
