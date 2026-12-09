package defpackage;

import android.content.Context;
import android.credentials.CreateCredentialRequest;
import android.credentials.CredentialManager;
import android.credentials.CredentialOption;
import android.credentials.GetCredentialRequest;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.util.concurrent.Executor;
public final class h53 implements s43 {
    public final CredentialManager a;

    public h53(Context context) {
        context.getClass();
        this.a = (CredentialManager) context.getSystemService("credential");
    }

    @Override
    public final boolean isAvailableOnDevice() {
        if (Build.VERSION.SDK_INT >= 34 && this.a != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void onCreateCredential(Context context, j33 j33Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var) {
        context.getClass();
        a55 a55Var = (a55) p43Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            a55Var.F(new c33("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        g53 g53Var = new g53(a55Var, (b43) j33Var, this);
        credentialManager.getClass();
        Bundle bundle = j33Var.a;
        h33 h33Var = j33Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", h33Var.a);
        String str = h33Var.b;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, j33Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, g53Var);
    }

    @Override
    public final void onGetCredential(Context context, cz4 cz4Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            p43Var.F(new zy4("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        g53 g53Var = new g53(p43Var, this);
        credentialManager.getClass();
        Bundle k = lu2.k("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        k.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", cz4Var.b);
        k.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(k);
        for (r43 r43Var : cz4Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(r43Var.a, r43Var.b, r43Var.c).setIsSystemProviderRequired(false).setAllowedProviders(r43Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, g53Var);
    }
}
