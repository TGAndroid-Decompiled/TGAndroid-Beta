package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class k43 implements lu4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public k43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                m43 m43Var = (m43) obj2;
                Context context = m43Var.e;
                gi0 gi0Var = (gi0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    o43.a(m43Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", gi0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal)) {
                            m43Var.f().execute(new be2(m43Var, (byte) 22));
                        }
                    }
                }
                return ffcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                t43 t43Var = (t43) obj2;
                Context context2 = t43Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    o43.a(t43Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal2)) {
                            Executor executor = t43Var.g;
                            if (executor != null) {
                                executor.execute(new r43(t43Var, (byte) 0));
                            } else {
                                ov5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                return ffcVar;
            case 2:
                z43 z43Var = (z43) obj2;
                Context context3 = z43Var.e;
                ob8 ob8Var = (ob8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", o43.c(z43Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", ob8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return ffcVar;
            default:
                Throwable th = (Throwable) obj;
                ((ei5) obj3).c.removeCallbacks((cxd) obj2);
                return ffcVar;
        }
    }
}
