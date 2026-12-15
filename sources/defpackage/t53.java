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
public final class t53 implements e53 {
    public final CredentialManager a;

    public t53(Context context) {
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
    public final void onCreateCredential(Context context, u33 u33Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var) {
        context.getClass();
        ckd ckdVar = (ckd) a53Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            ckdVar.M(new n33("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        s53 s53Var = new s53(ckdVar, (m43) u33Var, this);
        credentialManager.getClass();
        Bundle bundle = u33Var.a;
        s33 s33Var = u33Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", s33Var.a);
        String str = s33Var.b;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, u33Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, s53Var);
    }

    @Override
    public final void onGetCredential(Context context, rz4 rz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            a53Var.M(new oz4("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        s53 s53Var = new s53(a53Var, this);
        credentialManager.getClass();
        Bundle j = zu2.j("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        j.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", rz4Var.b);
        j.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(j);
        for (d53 d53Var : rz4Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(d53Var.a, d53Var.b, d53Var.c).setIsSystemProviderRequired(false).setAllowedProviders(d53Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, s53Var);
    }
}
