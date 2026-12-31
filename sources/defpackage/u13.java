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
public final class u13 implements hu4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u13(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        fgf fgfVar = fgf.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                z13 z13Var = (z13) obj5;
                Context context = z13Var.e;
                Executor executor = (Executor) obj4;
                p23 p23Var = (p23) obj3;
                f13 f13Var = (f13) obj;
                PendingIntent pendingIntent = f13Var.a;
                l13 l13Var = f13Var.b;
                if (pendingIntent == null) {
                    if (l13Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal)) {
                            executor.execute(new s13(p23Var, (byte) 1));
                        }
                        return fgfVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    y23.a(z13Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal)) {
                            Executor executor2 = z13Var.g;
                            if (executor2 != null) {
                                executor2.execute(new t13(z13Var, (byte) 0));
                            } else {
                                lv5.f("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (l13Var != null) {
                    m13 a = hrh.a(l13Var.a, l13Var.b);
                    if (a instanceof c23) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal)) {
                            executor.execute(new kv2(p23Var, (c23) a, (byte) 11));
                        }
                        return fgfVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!m33.a(cancellationSignal)) {
                        executor.execute(new s13(p23Var, (byte) 0));
                    }
                }
                return fgfVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                zx4 zx4Var = (zx4) obj5;
                Context context2 = zx4Var.e;
                Executor executor3 = (Executor) obj4;
                p23 p23Var2 = (p23) obj3;
                yb8 yb8Var = (yb8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    y23.a(zx4Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", yb8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal2)) {
                            executor3.execute(new s13(p23Var2, (byte) 9));
                        }
                    }
                }
                return fgfVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                hp8 hp8Var = (hp8) obj3;
                in7 in7Var = (in7) obj;
                ((fj5) obj6).getClass();
                hp8 hp8Var2 = fj5.c;
                hp8 hp8Var3 = fj5.d;
                String str3 = "";
                if (((String) r1i.a(in7Var, hp8Var3, "")).equals(str)) {
                    hp8 d = fj5.d(in7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        fj5.f(in7Var, str);
                        HashSet hashSet = new HashSet((Collection) r1i.a(in7Var, hp8Var, new HashSet()));
                        hashSet.add(str);
                        in7Var.d(hp8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) r1i.a(in7Var, hp8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) r1i.a(in7Var, hp8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : in7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((hp8) entry.getKey()).a;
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
                    in7Var.d(new hp8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    in7Var.d(hp8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) r1i.a(in7Var, hp8Var, new HashSet()));
                hashSet4.add(str);
                in7Var.d(hp8Var, hashSet4);
                in7Var.d(hp8Var2, Long.valueOf(longValue + 1));
                in7Var.d(hp8Var3, str);
                return obj2;
        }
    }
}
