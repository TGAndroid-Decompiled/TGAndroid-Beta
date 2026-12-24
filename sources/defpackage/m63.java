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
public final class m63 implements c15 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public m63(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        nuc nucVar = nuc.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                r63 r63Var = (r63) obj5;
                Context context = r63Var.e;
                Executor executor = (Executor) obj4;
                i73 i73Var = (i73) obj3;
                w53 w53Var = (w53) obj;
                PendingIntent pendingIntent = w53Var.a;
                c63 c63Var = w53Var.b;
                if (pendingIntent == null) {
                    if (c63Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!f83.a(cancellationSignal)) {
                            executor.execute(new k63(i73Var, (byte) 1));
                        }
                        return nucVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    s73.a(r63Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!f83.a(cancellationSignal)) {
                            Executor executor2 = r63Var.g;
                            if (executor2 != null) {
                                executor2.execute(new l63(r63Var, (byte) 0));
                            } else {
                                q46.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (c63Var != null) {
                    d63 a = j4f.a(c63Var.a, c63Var.b);
                    if (a instanceof u63) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!f83.a(cancellationSignal)) {
                            executor.execute(new a03(i73Var, (u63) a, (byte) 11));
                        }
                        return nucVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!f83.a(cancellationSignal)) {
                        executor.execute(new k63(i73Var, (byte) 0));
                    }
                }
                return nucVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                u45 u45Var = (u45) obj5;
                Context context2 = u45Var.e;
                Executor executor3 = (Executor) obj4;
                i73 i73Var2 = (i73) obj3;
                kn8 kn8Var = (kn8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!f83.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    s73.a(u45Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", kn8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!f83.a(cancellationSignal2)) {
                            executor3.execute(new k63(i73Var2, (byte) 9));
                        }
                    }
                }
                return nucVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                a19 a19Var = (a19) obj3;
                qx7 qx7Var = (qx7) obj;
                ((fs5) obj6).getClass();
                a19 a19Var2 = fs5.c;
                a19 a19Var3 = fs5.d;
                String str3 = "";
                if (((String) bff.a(qx7Var, a19Var3, "")).equals(str)) {
                    a19 d = fs5.d(qx7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        fs5.f(qx7Var, str);
                        HashSet hashSet = new HashSet((Collection) bff.a(qx7Var, a19Var, new HashSet()));
                        hashSet.add(str);
                        qx7Var.d(a19Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) bff.a(qx7Var, a19Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) bff.a(qx7Var, a19Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : qx7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((a19) entry.getKey()).a;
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
                    qx7Var.d(new a19(str3), hashSet3);
                    longValue = longValue2 - 1;
                    qx7Var.d(a19Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) bff.a(qx7Var, a19Var, new HashSet()));
                hashSet4.add(str);
                qx7Var.d(a19Var, hashSet4);
                qx7Var.d(a19Var2, Long.valueOf(longValue + 1));
                qx7Var.d(a19Var3, str);
                return obj2;
        }
    }
}
