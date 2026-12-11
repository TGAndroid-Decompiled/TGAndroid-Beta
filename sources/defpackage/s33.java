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
public final class s33 implements dv4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public s33(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        mhc mhcVar = mhc.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                x33 x33Var = (x33) obj5;
                Context context = x33Var.e;
                Executor executor = (Executor) obj4;
                n43 n43Var = (n43) obj3;
                c33 c33Var = (c33) obj;
                PendingIntent pendingIntent = c33Var.a;
                i33 i33Var = c33Var.b;
                if (pendingIntent == null) {
                    if (i33Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k53.a(cancellationSignal)) {
                            executor.execute(new q33(n43Var, (byte) 1));
                        }
                        return mhcVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    w43.a(x33Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k53.a(cancellationSignal)) {
                            Executor executor2 = x33Var.g;
                            if (executor2 != null) {
                                executor2.execute(new r33(x33Var, (byte) 0));
                            } else {
                                fx5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (i33Var != null) {
                    j33 a = yne.a(i33Var.a, i33Var.b);
                    if (a instanceof a43) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k53.a(cancellationSignal)) {
                            executor.execute(new gx2(n43Var, (a43) a, (byte) 11));
                        }
                        return mhcVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!k53.a(cancellationSignal)) {
                        executor.execute(new q33(n43Var, (byte) 0));
                    }
                }
                return mhcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                wy4 wy4Var = (wy4) obj5;
                Context context2 = wy4Var.e;
                Executor executor3 = (Executor) obj4;
                n43 n43Var2 = (n43) obj3;
                ae8 ae8Var = (ae8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    w43.a(wy4Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", ae8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k53.a(cancellationSignal2)) {
                            executor3.execute(new q33(n43Var2, (byte) 9));
                        }
                    }
                }
                return mhcVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                qr8 qr8Var = (qr8) obj3;
                ep7 ep7Var = (ep7) obj;
                ((gl5) obj6).getClass();
                qr8 qr8Var2 = gl5.c;
                qr8 qr8Var3 = gl5.d;
                String str3 = "";
                if (((String) ize.a(ep7Var, qr8Var3, "")).equals(str)) {
                    qr8 d = gl5.d(ep7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        gl5.f(ep7Var, str);
                        HashSet hashSet = new HashSet((Collection) ize.a(ep7Var, qr8Var, new HashSet()));
                        hashSet.add(str);
                        ep7Var.d(qr8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) ize.a(ep7Var, qr8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) ize.a(ep7Var, qr8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : ep7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((qr8) entry.getKey()).a;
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
                    ep7Var.d(new qr8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    ep7Var.d(qr8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) ize.a(ep7Var, qr8Var, new HashSet()));
                hashSet4.add(str);
                ep7Var.d(qr8Var, hashSet4);
                ep7Var.d(qr8Var2, Long.valueOf(longValue + 1));
                ep7Var.d(qr8Var3, str);
                return obj2;
        }
    }
}
