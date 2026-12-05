package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class l43 implements vu4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public l43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                n43 n43Var = (n43) obj2;
                Context context = n43Var.e;
                hi0 hi0Var = (hi0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    p43.a(n43Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", hi0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal)) {
                            n43Var.f().execute(new be2(n43Var, (byte) 22));
                        }
                    }
                }
                return vgcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                u43 u43Var = (u43) obj2;
                Context context2 = u43Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    p43.a(u43Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal2)) {
                            Executor executor = u43Var.g;
                            if (executor != null) {
                                executor.execute(new s43(u43Var, (byte) 0));
                            } else {
                                yv5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                return vgcVar;
            case 2:
                z43 z43Var = (z43) obj2;
                Context context3 = z43Var.e;
                xc8 xc8Var = (xc8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", p43.c(z43Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", xc8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return vgcVar;
            default:
                Throwable th = (Throwable) obj;
                ((oi5) obj3).c.removeCallbacks((syd) obj2);
                return vgcVar;
        }
    }
}
