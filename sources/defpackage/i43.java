package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class i43 implements ww4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public i43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                k43 k43Var = (k43) obj2;
                Context context = k43Var.e;
                ij0 ij0Var = (ij0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!a53.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    m43.a(k43Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", ij0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!a53.a(cancellationSignal)) {
                            k43Var.f().execute(new va2(k43Var, (byte) 24));
                        }
                    }
                }
                return j4fVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                r43 r43Var = (r43) obj2;
                Context context2 = r43Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!a53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    m43.a(r43Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!a53.a(cancellationSignal2)) {
                            Executor executor = r43Var.g;
                            if (executor != null) {
                                executor.execute(new p43(r43Var, (byte) 0));
                            } else {
                                uy5.f("executor");
                                throw null;
                            }
                        }
                    }
                }
                return j4fVar;
            case 2:
                x43 x43Var = (x43) obj2;
                Context context3 = x43Var.e;
                cf8 cf8Var = (cf8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!a53.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", m43.c(x43Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", cf8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return j4fVar;
            default:
                Throwable th = (Throwable) obj;
                ((zk5) obj3).c.removeCallbacks((zng) obj2);
                return j4fVar;
        }
    }
}
