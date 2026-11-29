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
public final class s23 implements ws4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public s23(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        icc iccVar = icc.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                x23 x23Var = (x23) obj5;
                Context context = x23Var.e;
                Executor executor = (Executor) obj4;
                o33 o33Var = (o33) obj3;
                c23 c23Var = (c23) obj;
                PendingIntent pendingIntent = c23Var.a;
                i23 i23Var = c23Var.b;
                if (pendingIntent == null) {
                    if (i23Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k43.a(cancellationSignal)) {
                            executor.execute(new q23(o33Var, (byte) 1));
                        }
                        return iccVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    x33.a(x23Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k43.a(cancellationSignal)) {
                            Executor executor2 = x23Var.g;
                            if (executor2 != null) {
                                executor2.execute(new r23(x23Var, (byte) 0));
                            } else {
                                pt5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (i23Var != null) {
                    j23 a = aie.a(i23Var.a, i23Var.b);
                    if (a instanceof a33) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k43.a(cancellationSignal)) {
                            executor.execute(new hw2(o33Var, (a33) a, (byte) 12));
                        }
                        return iccVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!k43.a(cancellationSignal)) {
                        executor.execute(new q23(o33Var, (byte) 0));
                    }
                }
                return iccVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                ow4 ow4Var = (ow4) obj5;
                Context context2 = ow4Var.e;
                Executor executor3 = (Executor) obj4;
                o33 o33Var2 = (o33) obj3;
                y88 y88Var = (y88) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k43.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    x33.a(ow4Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", y88Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k43.a(cancellationSignal2)) {
                            executor3.execute(new q23(o33Var2, (byte) 9));
                        }
                    }
                }
                return iccVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                lm8 lm8Var = (lm8) obj3;
                wl7 wl7Var = (wl7) obj;
                ((nh5) obj6).getClass();
                lm8 lm8Var2 = nh5.c;
                lm8 lm8Var3 = nh5.d;
                String str3 = "";
                if (((String) pte.a(wl7Var, lm8Var3, "")).equals(str)) {
                    lm8 d = nh5.d(wl7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        nh5.f(wl7Var, str);
                        HashSet hashSet = new HashSet((Collection) pte.a(wl7Var, lm8Var, new HashSet()));
                        hashSet.add(str);
                        wl7Var.d(lm8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) pte.a(wl7Var, lm8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) pte.a(wl7Var, lm8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : wl7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((lm8) entry.getKey()).a;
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
                    wl7Var.d(new lm8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    wl7Var.d(lm8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) pte.a(wl7Var, lm8Var, new HashSet()));
                hashSet4.add(str);
                wl7Var.d(lm8Var, hashSet4);
                wl7Var.d(lm8Var2, Long.valueOf(longValue + 1));
                wl7Var.d(lm8Var3, str);
                return obj2;
        }
    }
}
