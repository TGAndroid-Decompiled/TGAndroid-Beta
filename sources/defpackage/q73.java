package defpackage;

import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialResponse;
import android.credentials.Credential;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;
public final class q73 implements OutcomeReceiver {
    public final byte a = 1;
    public final a73 b;

    public q73(a73 a73Var, r73 r73Var) {
        this.b = a73Var;
    }

    public final void onError(Throwable th) {
        byte b = this.a;
        a73 a73Var = this.b;
        switch (b) {
            case 0:
                CreateCredentialException createCredentialException = (CreateCredentialException) th;
                createCredentialException.getClass();
                Log.i("CredManProvService", "CreateCredentialResponse error returned from framework");
                String type = createCredentialException.getType();
                type.getClass();
                ((kb5) a73Var).v(zlg.a(createCredentialException.getMessage(), type));
                return;
            default:
                GetCredentialException getCredentialException = (GetCredentialException) th;
                getCredentialException.getClass();
                Log.i("CredManProvService", "GetCredentialResponse error returned from framework");
                String type2 = getCredentialException.getType();
                type2.getClass();
                a73Var.v(zlg.b(getCredentialException.getMessage(), type2));
                return;
        }
    }

    public final void onResult(Object obj) {
        byte b = this.a;
        a73 a73Var = this.b;
        switch (b) {
            case 0:
                CreateCredentialResponse createCredentialResponse = (CreateCredentialResponse) obj;
                createCredentialResponse.getClass();
                Log.i("CredManProvService", "Create Result returned from framework: ");
                Bundle data = createCredentialResponse.getData();
                data.getClass();
                ((kb5) a73Var).onResult(qng.a("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", data));
                return;
            default:
                GetCredentialResponse getCredentialResponse = (GetCredentialResponse) obj;
                getCredentialResponse.getClass();
                Log.i("CredManProvService", "GetCredentialResponse returned from framework");
                Credential credential = getCredentialResponse.getCredential();
                credential.getClass();
                String type = credential.getType();
                type.getClass();
                Bundle data2 = credential.getData();
                data2.getClass();
                a73Var.onResult(new u45(oog.a(type, data2)));
                return;
        }
    }

    public q73(kb5 kb5Var, l63 l63Var, r73 r73Var) {
        this.b = kb5Var;
    }
}
