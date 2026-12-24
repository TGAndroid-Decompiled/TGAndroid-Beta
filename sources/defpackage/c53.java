package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class c53 implements aw4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public c53(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        emc emcVar = emc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                e53 e53Var = (e53) obj2;
                Context context = e53Var.e;
                si0 si0Var = (si0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!t53.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    g53.a(e53Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", si0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!t53.a(cancellationSignal)) {
                            e53Var.f().execute(new pe2(e53Var, (byte) 22));
                        }
                    }
                }
                return emcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                l53 l53Var = (l53) obj2;
                Context context2 = l53Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!t53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    g53.a(l53Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!t53.a(cancellationSignal2)) {
                            Executor executor = l53Var.g;
                            if (executor != null) {
                                executor.execute(new j53(l53Var, (byte) 0));
                            } else {
                                ry5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                return emcVar;
            case 2:
                q53 q53Var = (q53) obj2;
                Context context3 = q53Var.e;
                wg8 wg8Var = (wg8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!t53.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", g53.c(q53Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", wg8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return emcVar;
            default:
                Throwable th = (Throwable) obj;
                ((il5) obj3).c.removeCallbacks((y4e) obj2);
                return emcVar;
        }
    }
}
