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
public final class h33 implements t23 {
    public final CredentialManager a;

    public h33(Context context) {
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
    public final void onCreateCredential(Context context, k13 k13Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var) {
        context.getClass();
        kp9 kp9Var = (kp9) q23Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            kp9Var.B(new e13("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        g33 g33Var = new g33(kp9Var, (c23) k13Var, this);
        credentialManager.getClass();
        Bundle bundle = k13Var.a;
        j5 j5Var = k13Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", j5Var.b);
        String str = j5Var.c;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, k13Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, g33Var);
    }

    @Override
    public final void onGetCredential(Context context, xv4 xv4Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            q23Var.B(new uv4("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        g33 g33Var = new g33(q23Var, this);
        credentialManager.getClass();
        Bundle l = ks2.l("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        l.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", xv4Var.b);
        l.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(l);
        for (s23 s23Var : xv4Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(s23Var.a, s23Var.b, s23Var.c).setIsSystemProviderRequired(false).setAllowedProviders(s23Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, g33Var);
    }
}
