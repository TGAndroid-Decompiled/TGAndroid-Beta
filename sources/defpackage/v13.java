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
public final class v13 implements rs4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public v13(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        xbc xbcVar = xbc.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                a23 a23Var = (a23) obj5;
                Context context = a23Var.e;
                Executor executor = (Executor) obj4;
                q23 q23Var = (q23) obj3;
                g13 g13Var = (g13) obj;
                PendingIntent pendingIntent = g13Var.a;
                l13 l13Var = g13Var.b;
                if (pendingIntent == null) {
                    if (l13Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal)) {
                            executor.execute(new t13(q23Var, (byte) 1));
                        }
                        return xbcVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    z23.a(a23Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal)) {
                            Executor executor2 = a23Var.g;
                            if (executor2 != null) {
                                executor2.execute(new u13(a23Var, (byte) 0));
                            } else {
                                us5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (l13Var != null) {
                    m13 a = fhe.a(l13Var.a, l13Var.b);
                    if (a instanceof d23) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal)) {
                            executor.execute(new kv2(q23Var, (d23) a, (byte) 11));
                        }
                        return xbcVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!m33.a(cancellationSignal)) {
                        executor.execute(new t13(q23Var, (byte) 0));
                    }
                }
                return xbcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                tv4 tv4Var = (tv4) obj5;
                Context context2 = tv4Var.e;
                Executor executor3 = (Executor) obj4;
                q23 q23Var2 = (q23) obj3;
                n88 n88Var = (n88) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    z23.a(tv4Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", n88Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal2)) {
                            executor3.execute(new t13(q23Var2, (byte) 9));
                        }
                    }
                }
                return xbcVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                bm8 bm8Var = (bm8) obj3;
                bl7 bl7Var = (bl7) obj;
                ((sg5) obj6).getClass();
                bm8 bm8Var2 = sg5.c;
                bm8 bm8Var3 = sg5.d;
                String str3 = "";
                if (((String) bte.a(bl7Var, bm8Var3, "")).equals(str)) {
                    bm8 d = sg5.d(bl7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        sg5.f(bl7Var, str);
                        HashSet hashSet = new HashSet((Collection) bte.a(bl7Var, bm8Var, new HashSet()));
                        hashSet.add(str);
                        bl7Var.d(bm8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) bte.a(bl7Var, bm8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) bte.a(bl7Var, bm8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : bl7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((bm8) entry.getKey()).a;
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
                    bl7Var.d(new bm8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    bl7Var.d(bm8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) bte.a(bl7Var, bm8Var, new HashSet()));
                hashSet4.add(str);
                bl7Var.d(bm8Var, hashSet4);
                bl7Var.d(bm8Var2, Long.valueOf(longValue + 1));
                bl7Var.d(bm8Var3, str);
                return obj2;
        }
    }
}
