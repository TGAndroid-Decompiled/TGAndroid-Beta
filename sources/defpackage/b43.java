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
public final class b43 implements aw4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public b43(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        emc emcVar = emc.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                g43 g43Var = (g43) obj5;
                Context context = g43Var.e;
                Executor executor = (Executor) obj4;
                w43 w43Var = (w43) obj3;
                m33 m33Var = (m33) obj;
                PendingIntent pendingIntent = m33Var.a;
                r33 r33Var = m33Var.b;
                if (pendingIntent == null) {
                    if (r33Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!t53.a(cancellationSignal)) {
                            executor.execute(new z33(w43Var, (byte) 1));
                        }
                        return emcVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    g53.a(g43Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!t53.a(cancellationSignal)) {
                            Executor executor2 = g43Var.g;
                            if (executor2 != null) {
                                executor2.execute(new a43(g43Var, (byte) 0));
                            } else {
                                ry5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (r33Var != null) {
                    s33 a = hte.a(r33Var.a, r33Var.b);
                    if (a instanceof j43) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!t53.a(cancellationSignal)) {
                            executor.execute(new qy2(w43Var, (j43) a, (byte) 9));
                        }
                        return emcVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!t53.a(cancellationSignal)) {
                        executor.execute(new z33(w43Var, (byte) 0));
                    }
                }
                return emcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                tz4 tz4Var = (tz4) obj5;
                Context context2 = tz4Var.e;
                Executor executor3 = (Executor) obj4;
                w43 w43Var2 = (w43) obj3;
                wg8 wg8Var = (wg8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!t53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    g53.a(tz4Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", wg8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!t53.a(cancellationSignal2)) {
                            executor3.execute(new z33(w43Var2, (byte) 9));
                        }
                    }
                }
                return emcVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                mu8 mu8Var = (mu8) obj3;
                ir7 ir7Var = (ir7) obj;
                ((rm5) obj6).getClass();
                mu8 mu8Var2 = rm5.c;
                mu8 mu8Var3 = rm5.d;
                String str3 = "";
                if (((String) u4f.a(ir7Var, mu8Var3, "")).equals(str)) {
                    mu8 d = rm5.d(ir7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        rm5.f(ir7Var, str);
                        HashSet hashSet = new HashSet((Collection) u4f.a(ir7Var, mu8Var, new HashSet()));
                        hashSet.add(str);
                        ir7Var.d(mu8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) u4f.a(ir7Var, mu8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) u4f.a(ir7Var, mu8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : ir7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((mu8) entry.getKey()).a;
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
                    ir7Var.d(new mu8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    ir7Var.d(mu8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) u4f.a(ir7Var, mu8Var, new HashSet()));
                hashSet4.add(str);
                ir7Var.d(mu8Var, hashSet4);
                ir7Var.d(mu8Var2, Long.valueOf(longValue + 1));
                ir7Var.d(mu8Var3, str);
                return obj2;
        }
    }
}
