package defpackage;

import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialResponse;
import android.credentials.Credential;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;
public final class g33 implements OutcomeReceiver {
    public final byte a = 0;
    public final p23 b;

    public g33(p23 p23Var, h33 h33Var) {
        this.b = p23Var;
    }

    public final void onError(Throwable th) {
        byte b = this.a;
        p23 p23Var = this.b;
        switch (b) {
            case 0:
                CreateCredentialException createCredentialException = (CreateCredentialException) th;
                createCredentialException.getClass();
                Log.i("CredManProvService", "CreateCredentialResponse error returned from framework");
                String type = createCredentialException.getType();
                type.getClass();
                ((dig) p23Var).f(jqh.a(createCredentialException.getMessage(), type));
                return;
            default:
                GetCredentialException getCredentialException = (GetCredentialException) th;
                getCredentialException.getClass();
                Log.i("CredManProvService", "GetCredentialResponse error returned from framework");
                String type2 = getCredentialException.getType();
                type2.getClass();
                p23Var.f(jqh.b(getCredentialException.getMessage(), type2));
                return;
        }
    }

    public final void onResult(Object obj) {
        byte b = this.a;
        p23 p23Var = this.b;
        switch (b) {
            case 0:
                CreateCredentialResponse createCredentialResponse = (CreateCredentialResponse) obj;
                createCredentialResponse.getClass();
                Log.i("CredManProvService", "Create Result returned from framework: ");
                Bundle data = createCredentialResponse.getData();
                data.getClass();
                ((dig) p23Var).onResult(hrh.a("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", data));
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
                p23Var.onResult(new ey4(nrh.a(type, data2)));
                return;
        }
    }

    public g33(dig digVar, b23 b23Var, h33 h33Var) {
        this.b = digVar;
    }
}
