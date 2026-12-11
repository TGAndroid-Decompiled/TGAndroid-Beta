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
public final class f53 implements q43 {
    public final CredentialManager a;

    public f53(Context context) {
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
    public final void onCreateCredential(Context context, h33 h33Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var) {
        context.getClass();
        no6 no6Var = (no6) n43Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            no6Var.D(new a33("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        e53 e53Var = new e53(no6Var, (z33) h33Var, this);
        credentialManager.getClass();
        Bundle bundle = h33Var.a;
        f33 f33Var = h33Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", f33Var.a);
        String str = f33Var.b;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, h33Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, e53Var);
    }

    @Override
    public final void onGetCredential(Context context, az4 az4Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            n43Var.D(new xy4("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        e53 e53Var = new e53(n43Var, this);
        credentialManager.getClass();
        Bundle k = ku2.k("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        k.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", az4Var.b);
        k.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(k);
        for (p43 p43Var : az4Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(p43Var.a, p43Var.b, p43Var.c).setIsSystemProviderRequired(false).setAllowedProviders(p43Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, e53Var);
    }
}
