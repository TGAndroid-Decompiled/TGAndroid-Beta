package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
public final class g53 implements sv4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public g53(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                i53 i53Var = (i53) obj2;
                Context context = i53Var.e;
                si0 si0Var = (si0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y53.a(cancellationSignal)) {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    k53.a(i53Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", si0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal)) {
                            i53Var.f().execute(new pe2(i53Var, (byte) 22));
                        }
                    }
                }
                return mjcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                p53 p53Var = (p53) obj2;
                Context context2 = p53Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    k53.a(p53Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal2)) {
                            Executor executor = p53Var.g;
                            if (executor != null) {
                                executor.execute(new n53(p53Var, (byte) 0));
                            } else {
                                dy5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                return mjcVar;
            case 2:
                v53 v53Var = (v53) obj2;
                Context context3 = v53Var.e;
                ff8 ff8Var = (ff8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y53.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", k53.c(v53Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", ff8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return mjcVar;
            default:
                Throwable th = (Throwable) obj;
                ((uk5) obj3).c.removeCallbacks((l1e) obj2);
                return mjcVar;
        }
    }
}
