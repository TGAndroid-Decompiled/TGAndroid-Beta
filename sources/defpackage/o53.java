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
public final class o53 implements a53 {
    public final CredentialManager a;

    public o53(Context context) {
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
    public final void onCreateCredential(Context context, q33 q33Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var) {
        context.getClass();
        vx9 vx9Var = (vx9) w43Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            vx9Var.b(new k33("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        n53 n53Var = new n53(vx9Var, (i43) q33Var, this);
        credentialManager.getClass();
        Bundle bundle = q33Var.a;
        j5 j5Var = q33Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", j5Var.a);
        String str = j5Var.b;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, q33Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, n53Var);
    }

    @Override
    public final void onGetCredential(Context context, xz4 xz4Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            w43Var.b(new uz4("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        n53 n53Var = new n53(w43Var, this);
        credentialManager.getClass();
        Bundle j = xu2.j("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        j.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", xz4Var.b);
        j.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(j);
        for (z43 z43Var : xz4Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(z43Var.a, z43Var.b, z43Var.c).setIsSystemProviderRequired(false).setAllowedProviders(z43Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, n53Var);
    }
}
