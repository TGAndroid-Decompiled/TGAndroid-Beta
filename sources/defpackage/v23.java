package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class v23 implements rs4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public v23(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                x23 x23Var = (x23) obj2;
                Context context = x23Var.e;
                jh0 jh0Var = (jh0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    z23.a(x23Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", jh0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal)) {
                            x23Var.f().execute(new ee2(x23Var, (byte) 20));
                        }
                    }
                }
                return xbcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                e33 e33Var = (e33) obj2;
                Context context2 = e33Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    z23.a(e33Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal2)) {
                            Executor executor = e33Var.g;
                            if (executor != null) {
                                executor.execute(new c33(e33Var, (byte) 0));
                            } else {
                                us5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                return xbcVar;
            case 2:
                j33 j33Var = (j33) obj2;
                Context context3 = j33Var.e;
                n88 n88Var = (n88) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", z23.c(j33Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", n88Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return xbcVar;
            default:
                Throwable th = (Throwable) obj;
                ((jf5) obj3).c.removeCallbacks((ftd) obj2);
                return xbcVar;
        }
    }
}
