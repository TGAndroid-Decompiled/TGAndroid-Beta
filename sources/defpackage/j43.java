package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class j43 implements xw4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public j43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                l43 l43Var = (l43) obj2;
                Context context = l43Var.e;
                ij0 ij0Var = (ij0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b53.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    n43.a(l43Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", ij0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b53.a(cancellationSignal)) {
                            l43Var.f().execute(new wa2(l43Var, (byte) 24));
                        }
                    }
                }
                return a8fVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                s43 s43Var = (s43) obj2;
                Context context2 = s43Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    n43.a(s43Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b53.a(cancellationSignal2)) {
                            Executor executor = s43Var.g;
                            if (executor != null) {
                                executor.execute(new q43(s43Var, (byte) 0));
                            } else {
                                vy5.f("executor");
                                throw null;
                            }
                        }
                    }
                }
                return a8fVar;
            case 2:
                y43 y43Var = (y43) obj2;
                Context context3 = y43Var.e;
                ug8 ug8Var = (ug8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b53.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", n43.c(y43Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", ug8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return a8fVar;
            default:
                Throwable th = (Throwable) obj;
                ((bl5) obj3).c.removeCallbacks((trg) obj2);
                return a8fVar;
        }
    }
}
