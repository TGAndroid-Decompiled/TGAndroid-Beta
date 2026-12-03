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
public final class j33 implements lu4 {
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
        ffc ffcVar = ffc.a;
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
                        return ffcVar;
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
                                ov5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (z23Var != null) {
                    a33 a = sle.a(z23Var.a, z23Var.b);
                    if (a instanceof r33) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal)) {
                            executor.execute(new yw2(e43Var, (r33) a, (byte) 10));
                        }
                        return ffcVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!c53.a(cancellationSignal)) {
                        executor.execute(new h33(e43Var, (byte) 0));
                    }
                }
                return ffcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                ey4 ey4Var = (ey4) obj5;
                Context context2 = ey4Var.e;
                Executor executor3 = (Executor) obj4;
                e43 e43Var2 = (e43) obj3;
                ob8 ob8Var = (ob8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    o43.a(ey4Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", ob8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal2)) {
                            executor3.execute(new h33(e43Var2, (byte) 9));
                        }
                    }
                }
                return ffcVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                ep8 ep8Var = (ep8) obj3;
                sn7 sn7Var = (sn7) obj;
                ((nj5) obj6).getClass();
                ep8 ep8Var2 = nj5.c;
                ep8 ep8Var3 = nj5.d;
                String str3 = "";
                if (((String) ywe.a(sn7Var, ep8Var3, "")).equals(str)) {
                    ep8 d = nj5.d(sn7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        nj5.f(sn7Var, str);
                        HashSet hashSet = new HashSet((Collection) ywe.a(sn7Var, ep8Var, new HashSet()));
                        hashSet.add(str);
                        sn7Var.d(ep8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) ywe.a(sn7Var, ep8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) ywe.a(sn7Var, ep8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : sn7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((ep8) entry.getKey()).a;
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
                    sn7Var.d(new ep8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    sn7Var.d(ep8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) ywe.a(sn7Var, ep8Var, new HashSet()));
                hashSet4.add(str);
                sn7Var.d(ep8Var, hashSet4);
                sn7Var.d(ep8Var2, Long.valueOf(longValue + 1));
                sn7Var.d(ep8Var3, str);
                return obj2;
        }
    }
}
