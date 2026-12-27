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
public final class r73 implements d73 {
    public final CredentialManager a;

    public r73(Context context) {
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
    public final void onCreateCredential(Context context, t53 t53Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var) {
        context.getClass();
        kb5 kb5Var = (kb5) a73Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            kb5Var.v(new m53("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        q73 q73Var = new q73(kb5Var, (l63) t53Var, this);
        credentialManager.getClass();
        Bundle bundle = t53Var.a;
        r53 r53Var = t53Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", r53Var.b);
        String str = r53Var.c;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, t53Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, q73Var);
    }

    @Override
    public final void onGetCredential(Context context, t45 t45Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            a73Var.v(new q45("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        q73 q73Var = new q73(a73Var, this);
        credentialManager.getClass();
        Bundle m = sw2.m("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        m.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", t45Var.b);
        m.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(m);
        for (c73 c73Var : t45Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(c73Var.a, c73Var.b, c73Var.c).setIsSystemProviderRequired(false).setAllowedProviders(c73Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, q73Var);
    }
}
