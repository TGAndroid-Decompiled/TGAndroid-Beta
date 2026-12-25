package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class m73 implements a15 {
    public final byte a;
    public final Object b;
    public final Object c;

    public m73(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        etc etcVar = etc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                o73 o73Var = (o73) obj2;
                Context context = o73Var.e;
                ek0 ek0Var = (ek0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!d83.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    q73.a(o73Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", ek0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d83.a(cancellationSignal)) {
                            o73Var.f().execute(new dd2(o73Var, (byte) 24));
                        }
                    }
                }
                return etcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                v73 v73Var = (v73) obj2;
                Context context2 = v73Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!d83.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    q73.a(v73Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d83.a(cancellationSignal2)) {
                            Executor executor = v73Var.g;
                            if (executor != null) {
                                executor.execute(new t73(v73Var, (byte) 0));
                            } else {
                                n46.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                return etcVar;
            case 2:
                a83 a83Var = (a83) obj2;
                Context context3 = a83Var.e;
                km8 km8Var = (km8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!d83.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", q73.c(a83Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", km8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return etcVar;
            default:
                Throwable th = (Throwable) obj;
                ((sq5) obj3).c.removeCallbacks((dde) obj2);
                return etcVar;
        }
    }
}
