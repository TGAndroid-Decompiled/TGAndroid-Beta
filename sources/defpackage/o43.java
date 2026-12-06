package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class o43 implements av4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public o43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        chc chcVar = chc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                q43 q43Var = (q43) obj2;
                Context context = q43Var.e;
                mi0 mi0Var = (mi0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!g53.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    s43.a(q43Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", mi0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!g53.a(cancellationSignal)) {
                            q43Var.f().execute(new ge2(q43Var, (byte) 22));
                        }
                    }
                }
                return chcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                x43 x43Var = (x43) obj2;
                Context context2 = x43Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!g53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    s43.a(x43Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!g53.a(cancellationSignal2)) {
                            Executor executor = x43Var.g;
                            if (executor != null) {
                                executor.execute(new v43(x43Var, (byte) 0));
                            } else {
                                dw5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                return chcVar;
            case 2:
                d53 d53Var = (d53) obj2;
                Context context3 = d53Var.e;
                ed8 ed8Var = (ed8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!g53.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", s43.c(d53Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", ed8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return chcVar;
            default:
                Throwable th = (Throwable) obj;
                ((ui5) obj3).c.removeCallbacks((xyd) obj2);
                return chcVar;
        }
    }
}
