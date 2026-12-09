package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class u43 implements fv4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public u43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        whc whcVar = whc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                w43 w43Var = (w43) obj2;
                Context context = w43Var.e;
                ri0 ri0Var = (ri0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m53.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    y43.a(w43Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", ri0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m53.a(cancellationSignal)) {
                            w43Var.f().execute(new ab2(w43Var, (byte) 24));
                        }
                    }
                }
                return whcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                d53 d53Var = (d53) obj2;
                Context context2 = d53Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    y43.a(d53Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m53.a(cancellationSignal2)) {
                            Executor executor = d53Var.g;
                            if (executor != null) {
                                executor.execute(new b53(d53Var, (byte) 0));
                            } else {
                                hx5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                return whcVar;
            case 2:
                j53 j53Var = (j53) obj2;
                Context context3 = j53Var.e;
                je8 je8Var = (je8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m53.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", y43.c(j53Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", je8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return whcVar;
            default:
                Throwable th = (Throwable) obj;
                ((yj5) obj3).c.removeCallbacks((qzd) obj2);
                return whcVar;
        }
    }
}
