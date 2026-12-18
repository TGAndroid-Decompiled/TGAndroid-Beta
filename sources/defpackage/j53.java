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
public final class j53 implements xz4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public j53(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        fsc fscVar = fsc.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                o53 o53Var = (o53) obj5;
                Context context = o53Var.e;
                Executor executor = (Executor) obj4;
                e63 e63Var = (e63) obj3;
                u43 u43Var = (u43) obj;
                PendingIntent pendingIntent = u43Var.a;
                z43 z43Var = u43Var.b;
                if (pendingIntent == null) {
                    if (z43Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b73.a(cancellationSignal)) {
                            executor.execute(new h53(e63Var, (byte) 1));
                        }
                        return fscVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    o63.a(o53Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b73.a(cancellationSignal)) {
                            Executor executor2 = o53Var.g;
                            if (executor2 != null) {
                                executor2.execute(new i53(o53Var, (byte) 0));
                            } else {
                                j36.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (z43Var != null) {
                    a53 a = v1f.a(z43Var.a, z43Var.b);
                    if (a instanceof r53) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b73.a(cancellationSignal)) {
                            executor.execute(new xy2(e63Var, (r53) a, (byte) 10));
                        }
                        return fscVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!b73.a(cancellationSignal)) {
                        executor.execute(new h53(e63Var, (byte) 0));
                    }
                }
                return fscVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                q35 q35Var = (q35) obj5;
                Context context2 = q35Var.e;
                Executor executor3 = (Executor) obj4;
                e63 e63Var2 = (e63) obj3;
                yl8 yl8Var = (yl8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b73.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    o63.a(q35Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", yl8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b73.a(cancellationSignal2)) {
                            executor3.execute(new h53(e63Var2, (byte) 9));
                        }
                    }
                }
                return fscVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                nz8 nz8Var = (nz8) obj3;
                fw7 fw7Var = (fw7) obj;
                ((yq5) obj6).getClass();
                nz8 nz8Var2 = yq5.c;
                nz8 nz8Var3 = yq5.d;
                String str3 = "";
                if (((String) ocf.a(fw7Var, nz8Var3, "")).equals(str)) {
                    nz8 d = yq5.d(fw7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        yq5.f(fw7Var, str);
                        HashSet hashSet = new HashSet((Collection) ocf.a(fw7Var, nz8Var, new HashSet()));
                        hashSet.add(str);
                        fw7Var.d(nz8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) ocf.a(fw7Var, nz8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) ocf.a(fw7Var, nz8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : fw7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((nz8) entry.getKey()).a;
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
                    fw7Var.d(new nz8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    fw7Var.d(nz8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) ocf.a(fw7Var, nz8Var, new HashSet()));
                hashSet4.add(str);
                fw7Var.d(nz8Var, hashSet4);
                fw7Var.d(nz8Var2, Long.valueOf(longValue + 1));
                fw7Var.d(nz8Var3, str);
                return obj2;
        }
    }
}
