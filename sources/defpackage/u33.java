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
public final class u33 implements fv4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u33(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        whc whcVar = whc.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                z33 z33Var = (z33) obj5;
                Context context = z33Var.e;
                Executor executor = (Executor) obj4;
                p43 p43Var = (p43) obj3;
                e33 e33Var = (e33) obj;
                PendingIntent pendingIntent = e33Var.a;
                k33 k33Var = e33Var.b;
                if (pendingIntent == null) {
                    if (k33Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m53.a(cancellationSignal)) {
                            executor.execute(new s33(p43Var, (byte) 1));
                        }
                        return whcVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    y43.a(z33Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m53.a(cancellationSignal)) {
                            Executor executor2 = z33Var.g;
                            if (executor2 != null) {
                                executor2.execute(new t33(z33Var, (byte) 0));
                            } else {
                                hx5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (k33Var != null) {
                    l33 a = goe.a(k33Var.a, k33Var.b);
                    if (a instanceof c43) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m53.a(cancellationSignal)) {
                            executor.execute(new ix2(p43Var, (c43) a, (byte) 11));
                        }
                        return whcVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!m53.a(cancellationSignal)) {
                        executor.execute(new s33(p43Var, (byte) 0));
                    }
                }
                return whcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                yy4 yy4Var = (yy4) obj5;
                Context context2 = yy4Var.e;
                Executor executor3 = (Executor) obj4;
                p43 p43Var2 = (p43) obj3;
                je8 je8Var = (je8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    y43.a(yy4Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", je8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m53.a(cancellationSignal2)) {
                            executor3.execute(new s33(p43Var2, (byte) 9));
                        }
                    }
                }
                return whcVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                as8 as8Var = (as8) obj3;
                rp7 rp7Var = (rp7) obj;
                ((hl5) obj6).getClass();
                as8 as8Var2 = hl5.c;
                as8 as8Var3 = hl5.d;
                String str3 = "";
                if (((String) rze.a(rp7Var, as8Var3, "")).equals(str)) {
                    as8 d = hl5.d(rp7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        hl5.f(rp7Var, str);
                        HashSet hashSet = new HashSet((Collection) rze.a(rp7Var, as8Var, new HashSet()));
                        hashSet.add(str);
                        rp7Var.d(as8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) rze.a(rp7Var, as8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) rze.a(rp7Var, as8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : rp7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((as8) entry.getKey()).a;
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
                    rp7Var.d(new as8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    rp7Var.d(as8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) rze.a(rp7Var, as8Var, new HashSet()));
                hashSet4.add(str);
                rp7Var.d(as8Var, hashSet4);
                rp7Var.d(as8Var2, Long.valueOf(longValue + 1));
                rp7Var.d(as8Var3, str);
                return obj2;
        }
    }
}
