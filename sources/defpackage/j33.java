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
public final class j33 implements mu4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public j33(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        gfc gfcVar = gfc.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                o33 o33Var = (o33) obj5;
                Context context = o33Var.e;
                Executor executor = (Executor) obj4;
                e43 e43Var = (e43) obj3;
                t23 t23Var = (t23) obj;
                PendingIntent pendingIntent = t23Var.a;
                z23 z23Var = t23Var.b;
                if (pendingIntent == null) {
                    if (z23Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal)) {
                            executor.execute(new h33(e43Var, (byte) 1));
                        }
                        return gfcVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    o43.a(o33Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal)) {
                            Executor executor2 = o33Var.g;
                            if (executor2 != null) {
                                executor2.execute(new i33(o33Var, (byte) 0));
                            } else {
                                pv5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (z23Var != null) {
                    a33 a = tle.a(z23Var.a, z23Var.b);
                    if (a instanceof r33) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal)) {
                            executor.execute(new yw2(e43Var, (r33) a, (byte) 10));
                        }
                        return gfcVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!c53.a(cancellationSignal)) {
                        executor.execute(new h33(e43Var, (byte) 0));
                    }
                }
                return gfcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                fy4 fy4Var = (fy4) obj5;
                Context context2 = fy4Var.e;
                Executor executor3 = (Executor) obj4;
                e43 e43Var2 = (e43) obj3;
                pb8 pb8Var = (pb8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    o43.a(fy4Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pb8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal2)) {
                            executor3.execute(new h33(e43Var2, (byte) 9));
                        }
                    }
                }
                return gfcVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                fp8 fp8Var = (fp8) obj3;
                tn7 tn7Var = (tn7) obj;
                ((oj5) obj6).getClass();
                fp8 fp8Var2 = oj5.c;
                fp8 fp8Var3 = oj5.d;
                String str3 = "";
                if (((String) zwe.a(tn7Var, fp8Var3, "")).equals(str)) {
                    fp8 d = oj5.d(tn7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        oj5.f(tn7Var, str);
                        HashSet hashSet = new HashSet((Collection) zwe.a(tn7Var, fp8Var, new HashSet()));
                        hashSet.add(str);
                        tn7Var.d(fp8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) zwe.a(tn7Var, fp8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) zwe.a(tn7Var, fp8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : tn7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((fp8) entry.getKey()).a;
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
                    tn7Var.d(new fp8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    tn7Var.d(fp8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) zwe.a(tn7Var, fp8Var, new HashSet()));
                hashSet4.add(str);
                tn7Var.d(fp8Var, hashSet4);
                tn7Var.d(fp8Var2, Long.valueOf(longValue + 1));
                tn7Var.d(fp8Var3, str);
                return obj2;
        }
    }
}
