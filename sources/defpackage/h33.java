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
public final class h33 implements ww4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public h33(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        j4f j4fVar = j4f.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                m33 m33Var = (m33) obj5;
                Context context = m33Var.e;
                Executor executor = (Executor) obj4;
                c43 c43Var = (c43) obj3;
                t23 t23Var = (t23) obj;
                PendingIntent pendingIntent = t23Var.a;
                y23 y23Var = t23Var.b;
                if (pendingIntent == null) {
                    if (y23Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!a53.a(cancellationSignal)) {
                            executor.execute(new f33(c43Var, (byte) 1));
                        }
                        return j4fVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    m43.a(m33Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!a53.a(cancellationSignal)) {
                            Executor executor2 = m33Var.g;
                            if (executor2 != null) {
                                executor2.execute(new g33(m33Var, (byte) 0));
                            } else {
                                uy5.f("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (y23Var != null) {
                    z23 a = kfh.a(y23Var.a, y23Var.b);
                    if (a instanceof p33) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!a53.a(cancellationSignal)) {
                            executor.execute(new yw2(c43Var, (p33) a, (byte) 11));
                        }
                        return j4fVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!a53.a(cancellationSignal)) {
                        executor.execute(new f33(c43Var, (byte) 0));
                    }
                }
                return j4fVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                o05 o05Var = (o05) obj5;
                Context context2 = o05Var.e;
                Executor executor3 = (Executor) obj4;
                c43 c43Var2 = (c43) obj3;
                cf8 cf8Var = (cf8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!a53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    m43.a(o05Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", cf8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!a53.a(cancellationSignal2)) {
                            executor3.execute(new f33(c43Var2, (byte) 9));
                        }
                    }
                }
                return j4fVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                ms8 ms8Var = (ms8) obj3;
                iq7 iq7Var = (iq7) obj;
                ((hm5) obj6).getClass();
                ms8 ms8Var2 = hm5.c;
                ms8 ms8Var3 = hm5.d;
                String str3 = "";
                if (((String) sph.a(iq7Var, ms8Var3, "")).equals(str)) {
                    ms8 d = hm5.d(iq7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        hm5.f(iq7Var, str);
                        HashSet hashSet = new HashSet((Collection) sph.a(iq7Var, ms8Var, new HashSet()));
                        hashSet.add(str);
                        iq7Var.d(ms8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) sph.a(iq7Var, ms8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) sph.a(iq7Var, ms8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : iq7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((ms8) entry.getKey()).a;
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
                    iq7Var.d(new ms8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    iq7Var.d(ms8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) sph.a(iq7Var, ms8Var, new HashSet()));
                hashSet4.add(str);
                iq7Var.d(ms8Var, hashSet4);
                iq7Var.d(ms8Var2, Long.valueOf(longValue + 1));
                iq7Var.d(ms8Var3, str);
                return obj2;
        }
    }
}
