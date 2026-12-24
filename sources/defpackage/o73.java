package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class o73 implements c15 {
    public final byte a;
    public final Object b;
    public final Object c;

    public o73(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                q73 q73Var = (q73) obj2;
                Context context = q73Var.e;
                ek0 ek0Var = (ek0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!f83.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    s73.a(q73Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", ek0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!f83.a(cancellationSignal)) {
                            q73Var.f().execute(new mg2(q73Var, (byte) 23));
                        }
                    }
                }
                return nucVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                x73 x73Var = (x73) obj2;
                Context context2 = x73Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!f83.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    s73.a(x73Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!f83.a(cancellationSignal2)) {
                            Executor executor = x73Var.g;
                            if (executor != null) {
                                executor.execute(new v73(x73Var, (byte) 0));
                            } else {
                                q46.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                return nucVar;
            case 2:
                c83 c83Var = (c83) obj2;
                Context context3 = c83Var.e;
                kn8 kn8Var = (kn8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!f83.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", s73.c(c83Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", kn8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return nucVar;
            default:
                Throwable th = (Throwable) obj;
                ((wq5) obj3).c.removeCallbacks((mee) obj2);
                return nucVar;
        }
    }
}
