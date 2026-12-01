package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class r33 implements st4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public r33(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        lec lecVar = lec.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                t33 t33Var = (t33) obj2;
                Context context = t33Var.e;
                th0 th0Var = (th0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j43.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    v33.a(t33Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", th0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j43.a(cancellationSignal)) {
                            t33Var.f().execute(new od2(t33Var, (byte) 22));
                        }
                    }
                }
                return lecVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                a43 a43Var = (a43) obj2;
                Context context2 = a43Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j43.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    v33.a(a43Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j43.a(cancellationSignal2)) {
                            Executor executor = a43Var.g;
                            if (executor != null) {
                                executor.execute(new y33(a43Var, (byte) 0));
                            } else {
                                uu5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                return lecVar;
            case 2:
                g43 g43Var = (g43) obj2;
                Context context3 = g43Var.e;
                za8 za8Var = (za8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j43.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", v33.c(g43Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", za8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return lecVar;
            default:
                Throwable th = (Throwable) obj;
                ((kh5) obj3).c.removeCallbacks((ewd) obj2);
                return lecVar;
        }
    }
}
