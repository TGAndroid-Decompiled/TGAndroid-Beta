package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class u23 implements hu4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public u23(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                w23 w23Var = (w23) obj2;
                Context context = w23Var.e;
                cj0 cj0Var = (cj0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    y23.a(w23Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", cj0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal)) {
                            w23Var.f().execute(new p92(w23Var, (byte) 24));
                        }
                    }
                }
                return fgfVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                d33 d33Var = (d33) obj2;
                Context context2 = d33Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    y23.a(d33Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal2)) {
                            Executor executor = d33Var.g;
                            if (executor != null) {
                                executor.execute(new b33(d33Var, (byte) 0));
                            } else {
                                lv5.f("executor");
                                throw null;
                            }
                        }
                    }
                }
                return fgfVar;
            case 2:
                j33 j33Var = (j33) obj2;
                Context context3 = j33Var.e;
                yb8 yb8Var = (yb8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", y23.c(j33Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", yb8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return fgfVar;
            default:
                Throwable th = (Throwable) obj;
                ((zh5) obj3).c.removeCallbacks((hzg) obj2);
                return fgfVar;
        }
    }
}
