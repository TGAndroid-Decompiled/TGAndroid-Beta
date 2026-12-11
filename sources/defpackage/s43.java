package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class s43 implements dv4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public s43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                u43 u43Var = (u43) obj2;
                Context context = u43Var.e;
                si0 si0Var = (si0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k53.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    w43.a(u43Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", si0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k53.a(cancellationSignal)) {
                            u43Var.f().execute(new je2(u43Var, (byte) 22));
                        }
                    }
                }
                return mhcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                b53 b53Var = (b53) obj2;
                Context context2 = b53Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    w43.a(b53Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k53.a(cancellationSignal2)) {
                            Executor executor = b53Var.g;
                            if (executor != null) {
                                executor.execute(new z43(b53Var, (byte) 0));
                            } else {
                                fx5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                return mhcVar;
            case 2:
                h53 h53Var = (h53) obj2;
                Context context3 = h53Var.e;
                ae8 ae8Var = (ae8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k53.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", w43.c(h53Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", ae8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return mhcVar;
            default:
                Throwable th = (Throwable) obj;
                ((xj5) obj3).c.removeCallbacks((jzd) obj2);
                return mhcVar;
        }
    }
}
