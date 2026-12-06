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
public final class o33 implements av4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public o33(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        chc chcVar = chc.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                t33 t33Var = (t33) obj5;
                Context context = t33Var.e;
                Executor executor = (Executor) obj4;
                j43 j43Var = (j43) obj3;
                y23 y23Var = (y23) obj;
                PendingIntent pendingIntent = y23Var.a;
                e33 e33Var = y23Var.b;
                if (pendingIntent == null) {
                    if (e33Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!g53.a(cancellationSignal)) {
                            executor.execute(new m33(j43Var, (byte) 1));
                        }
                        return chcVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    s43.a(t33Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!g53.a(cancellationSignal)) {
                            Executor executor2 = t33Var.g;
                            if (executor2 != null) {
                                executor2.execute(new n33(t33Var, (byte) 0));
                            } else {
                                dw5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (e33Var != null) {
                    f33 a = nne.a(e33Var.a, e33Var.b);
                    if (a instanceof w33) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!g53.a(cancellationSignal)) {
                            executor.execute(new dx2(j43Var, (w33) a, (byte) 10));
                        }
                        return chcVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!g53.a(cancellationSignal)) {
                        executor.execute(new m33(j43Var, (byte) 0));
                    }
                }
                return chcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                uy4 uy4Var = (uy4) obj5;
                Context context2 = uy4Var.e;
                Executor executor3 = (Executor) obj4;
                j43 j43Var2 = (j43) obj3;
                ed8 ed8Var = (ed8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!g53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    s43.a(uy4Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", ed8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!g53.a(cancellationSignal2)) {
                            executor3.execute(new m33(j43Var2, (byte) 9));
                        }
                    }
                }
                return chcVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                vq8 vq8Var = (vq8) obj3;
                ko7 ko7Var = (ko7) obj;
                ((dk5) obj6).getClass();
                vq8 vq8Var2 = dk5.c;
                vq8 vq8Var3 = dk5.d;
                String str3 = "";
                if (((String) tye.a(ko7Var, vq8Var3, "")).equals(str)) {
                    vq8 d = dk5.d(ko7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        dk5.f(ko7Var, str);
                        HashSet hashSet = new HashSet((Collection) tye.a(ko7Var, vq8Var, new HashSet()));
                        hashSet.add(str);
                        ko7Var.d(vq8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) tye.a(ko7Var, vq8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) tye.a(ko7Var, vq8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : ko7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((vq8) entry.getKey()).a;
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
                    ko7Var.d(new vq8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    ko7Var.d(vq8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) tye.a(ko7Var, vq8Var, new HashSet()));
                hashSet4.add(str);
                ko7Var.d(vq8Var, hashSet4);
                ko7Var.d(vq8Var2, Long.valueOf(longValue + 1));
                ko7Var.d(vq8Var3, str);
                return obj2;
        }
    }
}
